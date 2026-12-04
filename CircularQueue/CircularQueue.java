package CircularQueue;

// Circular queue using array
// Approach: 
// 1. One array location is always left empty -- sacrifice
// Bcoz to avoid ambuity of empty or full
// 2. Front points to the empty location before the first element
// 3. Rear points to the last inserted element
// Empty condn: Rear == Front
// Full condn: (Rear + 1) % size == Front Bcoz onelocation is always empty
// an array of size can store only n - 1 elements
// Enque Time Com : O(1)
// Deque Time Com : O(1)
// Space com : O(n)
public class CircularQueue 
{
    int size;
    int front;
    int rear;
    int[] queue;

    //Constructor - creates a circular queue
    //Initially front = 0, rear = 0
    //Queue is empty bcoz front == rear
    public CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    //Check if the queue is full
    //Queue becomes full when next posn of rear becomes front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    //Check if empty
    //Queue becomes empty when front == rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    //Insert element -- enqueue
    //Steps
    //1.Check if queue is full
    //2.Move rear one step
    //3.Insert element 
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    //Remove element -- Dequeue
    //Steps
    //1. Check isEmpty()
    //2. Move front one step
    //3. Return removed element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        front = (front + 1) % size;
        return queue[front];
    }

    //return front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[(front + 1) % size];
    }
    
    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        int i = (front + 1) % size;

        do
        {
            System.out.print(queue[i]+" ");

            i = (i + 1) % size;
        }while(i != (rear + 1) % size);

        System.out.println();
    }
}
