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

    public static void printDuplicatesInArrayUsingBoolean(int[] array)
    {
        boolean[] isDuplicate = new boolean[array.length + 1];
        for(int i = 0; i < array.length; i++)
        {
            if(isDuplicate[array[i]] == false)
            {
                isDuplicate[array[i]] = true;
            }
            else
            {
                System.out.println(array[i]);
            }
        }
    }
    public static void main(String[] args) 
    {
        int[] array = {1,0,5,5,5};
        //printDuplicatesInArray(array);

        printDuplicatesInArrayUsingBoolean(array);
        
    }
    
}
