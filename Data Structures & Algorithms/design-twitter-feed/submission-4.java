

class Twitter {
    private static class Tweet {
        final int id;
        final long time;
        final Tweet prev;

        Tweet(int id, long time, Tweet prev) {
            this.id = id;
            this.time = time;
            this.prev = prev;
        }
    }

    private long timer;
    private final Map<Integer, Tweet> latestTweet;
    private final Map<Integer, Set<Integer>> following;

    public Twitter() {
        this.timer = 0L;
        this.latestTweet = new HashMap<>();
        this.following = new HashMap<>();
    }

    private void ensureUser(int userId) {
        following.computeIfAbsent(userId, k -> {
            Set<Integer> set = new HashSet<>();
            set.add(userId);
            return set;
        });
    }

    public void postTweet(int userId, int tweetId) {
        ensureUser(userId);
        Tweet head = latestTweet.get(userId);
        latestTweet.put(userId, new Tweet(tweetId, ++timer, head));
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>(10);
        Set<Integer> followees = following.get(userId);
        if (followees == null) {
            return feed;
        }

        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> Long.compare(b.time, a.time));
        for (int followeeId : followees) {
            Tweet head = latestTweet.get(followeeId);
            if (head != null) {
                maxHeap.offer(head);
            }
        }

        while (!maxHeap.isEmpty() && feed.size() < 10) {
            Tweet current = maxHeap.poll();
            feed.add(current.id);
            if (current.prev != null) {
                maxHeap.offer(current.prev);
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        ensureUser(followerId);
        ensureUser(followeeId);
        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        Set<Integer> followees = following.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}