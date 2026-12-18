package hacakthontka.dec17.com;
public class firstNonRepeating 
{
    public static void main(String[] args)
    {
    	
        int[] arr = {10, 20, 10, 30, 40, 20, 50, 30};

        for (int i = 0; i < arr.length; i++) {
        	int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }


            if (count == 1) {
                System.out.println(arr[i]);
                break;
            }
        }
    }
}