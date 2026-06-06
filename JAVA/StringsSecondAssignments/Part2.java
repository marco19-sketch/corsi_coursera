
public class Part2 {
    public int howMany(String stringa, String stringb){
        int currIndex = 0;
        int count = 0;
        if (stringa.isEmpty() || stringb.isEmpty()){
            return count;
        }
        System.out.println("string b length = " + stringb.length());
        while (currIndex < stringb.length()){
            currIndex = stringb.indexOf(stringa, currIndex);
            if (currIndex != -1){
                count = count + 1;
            } else {
                break;
            }
            currIndex = currIndex + stringa.length();
        }
        return count;
    }
    
    public void testHowMany(){
        String str1 = "lo";
        String str2 = "Hellohellololoaaaa";
        int res1 = howMany(str1, str2);
        System.out.println("res 1 = " + res1);
        
        String str3 = "gig";
        String str4 = "Hellohellololoaaaa";
        int res2 = howMany(str3, str4);
        System.out.println("res 2 = " + res2); 
        
        String str5 = "aaa";
        String str6 = "Hellohellololoaaaa";
        int res3 = howMany(str5, str6);
        System.out.println("res 3 = " + res3); 
        
        String str7 = "";
        String str8 = "Hellohellololoaaaa";
        int res4 = howMany(str7, str8);
        System.out.println("res 4 = " + res4); 
        
        String str9 = "lo";
        String str10 = "";
        int res5 = howMany(str9, str10);
        System.out.println("res 5 = " + res5);
        
        String str11 = "lo";
        String str12 = "lolololololololo";
        int res6 = howMany(str11, str12);
        System.out.println("res 6 = " + res6);
    }
}
