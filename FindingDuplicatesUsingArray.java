public class FindingDuplicatesUsingArray 
{
    public static void printDuplicatesInArray(int[] array)
    {
        int[] statusArray = new int[array.length + 1];
        for(int i = 0; i < array.length; i++)
        {
            statusArray[array[i]]++;
        }

        for(int i = 0; i < statusArray.length; i++)
        {
            if(statusArray[i] > 1)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) 
    {
        int[] array = {1,0,2,5,5};
        printDuplicatesInArray(array);
        
    }
    
}
