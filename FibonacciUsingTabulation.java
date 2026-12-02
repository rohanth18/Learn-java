public class FibonacciUsingTabulation 
{
    public static int getFibonacciUsingTabulation(int n)
    {
        if(n == 0)
        {
            return 0;
        }
        if(n == 1)
        {
            return 1;
        }
        int[] array = new int[n+1];
        array[0] = 0;
        array[1] = 1;
        for(int i = 2; i <= n; i++)
        {
            array[i] = array[i - 1] + array[i - 2];
        }
        return array[n];
    }
    public static void main(String[] args) 
    {
        int fib = getFibonacciUsingTabulation(6);
        System.out.println(fib);
        
    }
    
}
