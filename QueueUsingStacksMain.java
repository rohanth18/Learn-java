public class QueueUsingStacksMain 
{
    public static void main(String[] args) 
    {
        QueueUsingStacks queue = new QueueUsingStacks();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println(queue.peek());

        System.out.println(queue.dequeue());

        queue.display();

        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        System.out.println(queue.dequeue());

        queue.display();

        System.out.println(queue.peek());


        
    }
    
}
