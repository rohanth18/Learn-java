
import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStacks
{
    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public void enqueue(Integer value)
    {
        addStack.push(value);
    }

    public Integer dequeue()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        if(removeStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }

        return removeStack.pop();
    }

    public Integer peek()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        if(removeStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }

        return removeStack.peek();
    }

    public void display()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");

        for(Integer value : removeStack)
        {
            System.out.print(value + " ");
        }

        Integer[] arr = addStack.toArray(new Integer[0]);

        for(int i = arr.length - 1; i >= 0; i--)
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}
