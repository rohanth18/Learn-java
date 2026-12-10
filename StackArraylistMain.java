public class StackArraylistMain 
{
    public static void main(String[] args) 
    {
        StackUsingArraylist stack = new StackUsingArraylist(5);
        stack.push(10);
        stack.push(20);  
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);   
        System.out.println();
        
        stack.display();

        System.out.println();

        System.out.println(stack.peek());

        System.out.println();

        System.out.println("Removed element : "+stack.pop());

        stack.display();
    }
    
}
