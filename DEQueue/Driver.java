package DEQueue;

public class Driver 
{
    public static void main(String[] args) 
    {
        DEQueueArray dq = new DEQueueArray(5);

        System.out.println("Insert At Rear");

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        System.out.println();

        System.out.println("Insert front");
        dq.insertFront(5);
        dq.insertFront(2);

        dq.display();

        System.out.println();

        System.out.println("Delete front : "+dq.deleteFront());

        System.out.println();

        System.out.println("Delete rear : "+dq.deleteRear());

        dq.display();

        System.out.println();

        System.out.println("Insert rear");
        dq.insertRear(40);
        dq.display();

        System.out.println();

        System.out.println("Insert front");

        dq.insertFront(1);
        dq.display();
        
    }
    
}
