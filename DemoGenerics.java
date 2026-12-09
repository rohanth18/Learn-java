import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class DemoGenerics {
    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(10);
        
        mystack.push(5);
        mystack.push(6);
        Integer a = mystack.peek();
        System.out.println(mystack.peek());

        StackGenerics<String> myStackStr = new StackGenerics<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek());

        Box<Integer> myBox = new Box<>(10);
        myBox.set(10);
        System.out.println(myBox.get());

        Pair<String, Integer> myPair = new Pair<>("algo", 365);
        System.out.println(myPair.toString());

        HashMap<String, Integer> myHashMap = new HashMap<>();
        myHashMap.put("Algo", 365);

        ArrayList<Integer> myList = new ArrayList<>();
        myList.add(10);

        ArrayList<String> myNameList = new ArrayList<>();
        myNameList.add("algo");
        myNameList.add("algo");
        myNameList.add("algo");
        myNameList.add("algo");
        myNameList.add("algo");
        myNameList.add("algo");

        System.out.println(myNameList.size());
        

        


        

    }
}
