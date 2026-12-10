import java.util.ArrayList;

public class StackUsingArraylist 
{
    ArrayList<Integer> stack = new ArrayList<>();
    private int size;

    public StackUsingArraylist(int size)
    {
        this.size = size;
    }

    public void push(Integer value)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is full");
            return;
        }
        stack.addLast(value);
    }

    public Integer peek()
    {
        if(stack.size() == 0)
        {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack.getLast();
    }

    public Integer pop()
    {
        if(stack.size() == 0)
        {
            System.out.println("Stack is empty");
            return -1;
        }
        
        return stack.removeLast();
    }

    public void display()
    {
        if(stack.size() == 0)
        {
            System.out.println("Stack is empty");
            return;
        }
        /* for(int num : stack)
        {
            System.out.println(num);
        } */
       System.out.println(stack);
    }

    public boolean isEmpty()
    {
        if(stack.size() == 0)
        {
            return true;
        }
        return false;
    }

    public boolean isFull()
    {
        if(stack.size() == this.size)
        {
            return true;
        }
        return false;
    }
    
}
