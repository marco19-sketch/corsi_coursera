import edu.duke.URLResource;
public class Part4 {
    public void findLink(){
        URLResource ur = new URLResource("https://www.dukelearntoprogram.com/course2/data/manylinks.html");
        for (String word : ur.words()){
            //System.out.println(word);
            if (word.toLowerCase().indexOf("youtube") != - 1){
                System.out.println(word);
                //System.out.println(word.indexOf("\""));
                int a = word.indexOf("\"");
                //System.out.println(word.lastIndexOf("\""));
                int b = word.lastIndexOf("\"");// starts from the end backward
                System.out.println(word.substring(a, b + 1));
            }
        }
    }
}
