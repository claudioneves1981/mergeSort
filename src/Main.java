import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(38,27,43,3,9,82,10);
        System.out.println(mergeSort(numbers));

    }

    public static List<Integer> merge(List<Integer> left, List<Integer> right){

        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while(i < left.size() && j < right.size()){
            if(left.get(i) < right.get(j)) {
                result.add(left.get(i));
                i++;
            }else{
                result.add(right.get(j));
                j++;
            }
        }

        result.addAll(left.subList(i,left.size()));
        result.addAll(right.subList(j, right.size()));

        return result;

    }

    public static List<Integer> mergeSort(List<Integer> arr){

        if(arr.size() <= 1){
            return arr;
        }

        int mid = arr.size() / 2;

        List<Integer> leftHalf = mergeSort(arr.subList(0,mid));
        List<Integer> rightHalf = mergeSort(arr.subList(mid,arr.size()));

        return merge(leftHalf, rightHalf);

    }
}