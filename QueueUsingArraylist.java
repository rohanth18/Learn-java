import java.util.ArrayList;

public class QueueUsingArraylist 
{
    ArrayList<Integer> queue = new ArrayList<>();
    private int size;

    public QueueUsingArraylist(int size)
    {
        this.size = size;
    }

    public boolean isEmpty()
    {
        if(queue.size() == 0)
        {
            return true;
        }
        return false;
    }

    public boolean isFull()
    {
        if(queue.size() == this.size)
        {
            return true;
        }
        return false;
    }
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }
        queue.addLast(value);
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue.removeFirst();
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue.getFirst();
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println(queue);
    }   
    
}

