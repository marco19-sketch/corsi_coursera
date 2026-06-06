
public class Part3 {
    public Boolean twoOccurences (String stringa, String stringb){
        if (stringb.indexOf(stringa) != - 1 && stringb.indexOf(stringa, stringb.indexOf(stringa) + 1) != - 1){
            return true;
        }
        return false;
    }
    
    public String lastPart(String stringa, String stringb){
        if (stringb.indexOf(stringa) != - 1){
            return stringb.substring(stringb.indexOf(stringa) + stringa.length());
        }
        return stringb;
    }
    
    public void testing(){
        String string1 = "by";
        String string2 = "A story by Abby Long";
        Boolean result1 = twoOccurences(string1, string2);
        System.out.println(result1);
        String string3 = "by";
        String string4 = "Story of Abby Long";
        Boolean result2 = twoOccurences(string3, string4);
        System.out.println(result2);
        
        String a = "ve";
        String b = "Arrivederci";
        String result3 = lastPart(a, b);
        System.out.println(result3);
        String c = "ve";
        String d = "Buongiorno";
        String result4 = lastPart(c, d);
        System.out.println(result4);
    }
}
