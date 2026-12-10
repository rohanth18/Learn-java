import java.util.HashMap;

public class Anagram 
{
    public static boolean isAnagram(String str1, String str2)
    {
        boolean result = true;
        HashMap<Character, Integer> str1Map = new HashMap<>();

        for(int i = 0; i < str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count++;
                str1Map.put(ch, count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        for(int i = 0; i < str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(!str1Map.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
        }
        if(result == true)
        {
            for(Character ch : str1Map.keySet())
            {
                Integer count = str1Map.get(ch);
                if(count != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        return result;
    }
    public static void main(String[] args) 
    {
        String s1 = "listen";
        String s2 = "silent";
        boolean anagram = isAnagram(s1,s2);
        System.out.println(anagram);

        
    }
    
}
