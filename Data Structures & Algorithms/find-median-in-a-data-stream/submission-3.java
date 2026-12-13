
class MedianFinder {
    private final PriorityQueue<Integer> maxHeap; // lower half
    private final PriorityQueue<Integer> minHeap; // upper half

    public MedianFinder() {
        this.maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        this.minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        maxHeap.offer(num);
        minHeap.offer(maxHeap.poll());

        if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return (double) maxHeap.peek();
        }
        return ((long) maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}