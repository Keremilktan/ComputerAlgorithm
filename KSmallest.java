import java.util.ArrayList;
import java.util.List;

public class KSmallest {

    public static List<Integer> findKSmallest(int[] arr, int k){
        MinHeap minHeap = new MinHeap();
        List<Integer> kSmallestElements = new ArrayList<>();

        for(int num : arr){
            minHeap.insert(num);
        }

        for(int i = 0; i < k && !minHeap.isEmpty(); i++){
            kSmallestElements.add(minHeap.extractMin());
        }
        return kSmallestElements;
    }

}
