import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonStudents 
{
    public static void main(String[] args) 
    {
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("mahesh");
        batch1.add("mahesh");
        batch1.add("Mahesh");
        batch1.add("dinesh");
        batch1.add("ganesh");
        batch1.add("suresh");

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("mahesh");
        batch1.add("mahesh");
        batch2.add("dinesh");
        batch2.add("kohli");
        batch2.add("sachin");

        /* ArrayList<String> commonStudents = getCommonStudents(batch1, batch2);
        System.out.println("Common Students = "+commonStudents); */

        /* ArrayList<String> commonStudents1 = getCommonStudentsFast(batch1, batch2);
        System.out.println("Common Students = "+commonStudents1); */

        ArrayList<String> commonStudents1 = getCommonStudentsSuperFast(batch1, batch2);
        System.out.println("Common Students = "+commonStudents1);
    }

    public static ArrayList<String> getCommonStudents(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        for(String name : list1)
        {
            if(list2.contains(name))
            {
                commonStudents.add(name);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();

        HashSet<String> list1NameSet = new HashSet<>();
        for(String nameList1 : list1)
        {
            list1NameSet.add(nameList1.toLowerCase());
        }
        for(String nameList2: list2)
        {
            if(list1NameSet.contains(nameList2.toLowerCase()))
            {
                commonStudents.add(nameList2);
            }
        }
        System.out.println("List name set");
        System.out.println(list1NameSet);
        return commonStudents;
    }
    
    public static ArrayList<String> getCommonStudentsSuperFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();

        HashMap<String, Integer> list1NamesHashMap = new HashMap<>();
        
        for(String list1Name : list1)
        {
            list1NamesHashMap.put(list1Name.toLowerCase(), 1);
        }

        for(String list2Name : list2)
        {
            if(list1NamesHashMap.containsKey(list2Name))
            {
                commonStudents.add(list2Name);
            }
        }

        return commonStudents;
    }
}
