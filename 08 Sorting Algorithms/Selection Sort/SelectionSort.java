public class SelectionSort {
    public int[] selectionSort(int[] array){

        for (int i = 0; i < array.length; i++){

            int minIndex = i;
            for (int j = i; j < array.length; j++){

                // finds the smallest element
                if(array[j] < array[minIndex]){
                    minIndex = j;  
                }
            }
    
            // This part of the algorithm simply swaps the two elements in the array
            if(minIndex != i){
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
            
        }
        return array;
    }
}