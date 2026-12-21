public class MinHeap {

    public static class Edge {
        int source;
        int destination;
        int weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private Edge[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        heap = new Edge[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void insert(Edge edge) {

        if (size == capacity) {
            throw new IllegalStateException("Heap is full.");
        }

        int i = size;
        heap[size++] = edge;

        while (i > 0 && heap[i].weight < heap[(i - 1) / 2].weight) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    public Edge extractMin() {

        if (isEmpty()) {
            return null;
        }

        Edge min = heap[0];
        heap[0] = heap[--size];
        heap[size] = null;

        heapifyDown(0);

        return min;
    }

    private void heapifyDown(int i) {

        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < size && heap[left].weight < heap[smallest].weight) {
            smallest = left;
        }

        if (right < size && heap[right].weight < heap[smallest].weight) {
            smallest = right;
        }

        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    private void swap(int i, int j) {
        Edge temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}