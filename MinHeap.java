import java.util.ArrayList;

public class MinHeap {
    private ArrayList<Integer> heap;

    public MinHeap(){
        heap = new ArrayList<>();

    }

    public void insert(int val){
        heap.add(val);
        heapifyUp(heap.size() - 1);

    }

    public int extractMin(){
        if(isEmpty()){
            throw new IllegalStateException("Heap is empty");

        }

        int min = heap.get(0);
        int lastElement = heap.remove(heap.size() - 1);

        if(!isEmpty()){
            heap.set(0, lastElement);
            heapifyDown(0);

        }

        return min;
    }

    public int findMin(){
        if(isEmpty()){
            throw new IllegalStateException("Heap is empty");

        }
        return heap.get(0);
    }

    public int size(){
        return heap.size();
    }

    public boolean isEmpty(){
        return heap.isEmpty();
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap.get(index) < heap.get(parentIndex)) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();
        while (index < size) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int smallest = index;

            if (leftChild < size && heap.get(leftChild) < heap.get(smallest)) {
                smallest = leftChild;
            }
            if (rightChild < size && heap.get(rightChild) < heap.get(smallest)) {
                smallest = rightChild;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }



}
