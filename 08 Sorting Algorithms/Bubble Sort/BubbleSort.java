public class BubbleSort{
    public int[] bubbleSort(int[] array){

        for (int i = 0; i < array.length; i++){

            // we keep this flag just incase the array is already sorted we can exit early
            boolean swapped = false;

            // one less element each time since the inner loop takes care of moving one element at a time to the end
            for (int j = 0; j < array.length - i - 1; j++){

                if(array[j] > array[j + 1]){
                    // This part of the algorithm simply swaps the two elements in the array
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            
            if(!swapped){
                break;
            }
        }
        return array;
    }
}