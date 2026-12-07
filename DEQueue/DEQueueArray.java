package DEQueue;

public class DEQueueArray 
{
    //Step 1 : Declare variables -- blueprint
    int front;
    int rear;
    int size;
    int[] deque;//many things

    //Step 2 : Constructor
    public DEQueueArray(int size)
    {
        this.size = size;
        deque = new int[size];

        //initially queue is empty
        front = -1;
        rear = -1;
    }
    
    //Insert from front
    public void insertFront(int value)
    {
        //Step 1 : Check overflow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("DEque overflow");
            return;
        }

        //step 2 : empty Deque
        if(front == -1 )
        {
            front = rear = 0;
        }

        //Step 3 : Circular movement
        else if(front == 0)
        {
            front = size - 1;
        }

        //Step 4 : Move front backward
        else
        {
            front--;
        }

        //Step 5 : insert element
        deque[front] = value;
    }

    //insert from rear
    public void insertRear(int value)
    {
        //Step 1 : overflow check
        if((front == 0 && rear == size -1)  || (front == rear + 1))
        {
            System.out.println("Overflow");
            return ;
        }

        //step 2 : empty Deque
        if(front == -1 )
        {
            front = rear = 0;
        }

        //Step 3 : Circular movement
        else if(rear == size - 1)
        {
            rear = 0;
        }

        //Step 4 : move rear forward
        else
        {
            rear++;
        }

        //Step 5 : Insert element
        deque[rear] = value;

    }

    //delete from front
    public int deleteFront()
    {
        //Step 1 : underflow
        if(front == -1)
        {
            System.out.println("DEque underflow");
            return -1;
        }

        int value = deque[front];

        //Step 2 : single element
        if(front == rear)
        {
            front = rear - 1;
        }

        //Step 3 : circular movement
        else if(front == size - 1)
        {
            front = 0;
        }

        else
        {
            front++;
        }

        return value;
    }

    //delete from rear
    public int deleteRear()
    {
        //Step 1 : check underflow
        if(rear == -1)
        {
            System.out.println("Underflow");
            return -1;
        }

        int value = deque[rear];

        //Step 2 : single element
        if(front == rear)
        {
            front = rear = -1;
        }

        //Step 3:circular movement
        else if(rear == 0)
        {
            rear = size - 1;
        }

        //Step 4: move rear
        else
        {
            rear--;
        }
        return value;
    }

    //display
    public void display()
    {
        if(front == -1)//empty
        {
            System.out.println("DEque is empty");
            return;
        }
        System.out.println("DEque");

        int i = front;
        while (true) 
        {
            System.out.println(deque[i] + " ");
            if(i == rear)
            {
                break;
            }
            i = (i + 1) % size;
        }
        System.out.println();
    }
}
