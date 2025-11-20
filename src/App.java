public class App {
    public static void main(String[] args) {
		System.out.println("Hello World");
		int[] array = {10, 33, 122, 25, 453, 29, 23, 50, 80, 100, 100};
		int i;
		
		
		int bank;
		for(int k = 1; k < array.length; k++){
		    i = 0;
    		while(array[i] < array[k] && i < k){
    		    i = i + 1;
    		    
    		}
    		
    		
    		bank = array[k];
    		for(int j = k - 1; j >= i; j = j - 1){
    		    array[j + 1] = array[j];
    		}
    		
    		array[i] = bank;
		}
		for(int j = 0; j < array.length; j++){
		    System.out.print(array[j] + " ");
		}
		
	}
}
