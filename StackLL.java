class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        next = null;
    }
}

public class StackLL
{
    Node top;

    StackLL()
    {
        top = null;//no node is created
    }

    //push
    void push(int value)
    {
        Node newNode = new Node(value);//create   a node that should be inserted

        newNode.next = top;
        
        top = newNode;//head is now pointing to newNode head -> 40 -> 30 -> 20 -> 10 -> null

        System.out.println(value+" pushed");
    }

    //pop
    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data;//stores value before deleting

        top = top.next;//this deletes first value

        return value; //temporarily we had stored value in value variable which was deletes 
    }

    //peek(top element)
    int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;//30 is here because 40 was deleted
    }

    //peek(at position)
    //posn starts from 1
    int peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid postion");
            return -1;
        }

        Node temp = top;
        int count = 1;

        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }

        if(temp == null)
        {
            System.out.println("Psoition does not exist");
            return -1;
        }
        return temp.data;
    }

    //isEmpty()
    boolean isEmpty()
    {
        return top == null;
    }

    //display()
    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack alii enu illa");
            return;
        }

        System.out.println("Top");
        
        Node temp = top;

        while(temp != null)
        {
            System.out.println(temp.data);
            System.out.println("------");
            temp = temp.next;
        }
    }
}
