import java.util.ArrayList;
import java.util.List;

public class HeapSort {

    public static List<Integer> heapSort(int[] arr){
        MinHeap minHeap = new MinHeap();
        List<Integer> sortedList = new ArrayList<>();

        for(int num : arr){
            minHeap.insert(num);
        }

        while(!minHeap.isEmpty()){
            sortedList.add(minHeap.extractMin());
        }

        return sortedList;
    }

}

