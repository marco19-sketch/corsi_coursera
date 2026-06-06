
public class Part1 {
    public String findSimpleGene(String dna) {
        int startIndex = dna.indexOf("ATG");
        System.out.println(startIndex);
        if (startIndex == - 1) {
            return "";
        }
        int stopIndex = dna.indexOf("TAA");
         System.out.println(stopIndex);
        if (stopIndex == -1) {
            return "";
        }
        if ((stopIndex - (startIndex + 3)) % 3 != 0){
            
           
            return "";
        }
        return dna.substring(startIndex, stopIndex + 3);
    }
    
    public void testSimpleGene (){
        /*String dna1 = "AGCTTTTCATTCTGACTGCAACGGGCAATTGTCTCTGTTGGATTAAAAAAAGAGTGTCTGATAGCAGC";
        String result = findSimpleGene(dna1);
        System.out.println(dna1);
        System.out.println(result);
        String dna2 = "ATGGCCATGGCCCCCAGAACTGAGATCAATAGTACCGTATAACGGGTGA";
        String result2 = findSimpleGene(dna2);
        System.out.println(dna2);
        System.out.println(result2);
        String dna3 = "CGTACGTAGCTAGCTAGCTACGTACGTACGTAGCTAGCTGATCGATCGAT";
        String result3 = findSimpleGene(dna3);
        System.out.println(dna3);
        System.out.println(result3);
        String dna4 = "ATGTCTCTGTGTGGATTA";
        String result4 = findSimpleGene(dna4);
        System.out.println(dna4);
        System.out.println(result4);
        String dna5 = "ATGTCCTCTGTGTGGATTA";
        String result5 = findSimpleGene(dna5);
        System.out.println(dna5);
        System.out.println(result5);*/
        
        String dnaQ1 = "AAATGCCCTAACTAGATTAAGAAACC";
        String resultQ1 = findSimpleGene(dnaQ1);
        System.out.println(dnaQ1);
        System.out.println("Q1 = " + resultQ1);
    }
}
