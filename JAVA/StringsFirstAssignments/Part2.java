public class Part2 {
    public String findSimpleGene(String dna, String startCodon, String stopCodon) {
        int startIndex = dna.toUpperCase().indexOf(startCodon);
        if (startIndex == - 1) {
            return "";
        }
        int stopIndex = dna.toUpperCase().indexOf(stopCodon);
        if (stopIndex == -1) {
            return "";
        }
        if ((stopIndex - (startIndex + 3)) % 3 != 0){
            return "";
        }
        return dna.substring(startIndex, stopIndex + 3);
    }
    
    public void testSimpleGene (){
        //String dna1 = "AGCTTTTCATTCTGACTGCAACGGGCAATTGTCTCTGTTGGATTAAAAAAAGAGTGTCTGATAGCAGC";
        String dna1 = "gatgctattaat";
        String startCodon = "ATG";
        String stopCodon = "TAA";
        String result = findSimpleGene(dna1, startCodon, stopCodon);
        System.out.println(dna1);
        System.out.println(result);
        String dna2 = "ATGGCCATGGCCCCCAGAACTGAGATCAATAGTACCGTATAACGGGTGA";
        String result2 = findSimpleGene(dna2, startCodon, stopCodon);
        System.out.println(dna2);
        System.out.println(result2);
        String dna3 = "CGTACGTAGCTAGCTAGCTACGTACGTACGTAGCTAGCTGATCGATCGAT";
        String result3 = findSimpleGene(dna3, startCodon, stopCodon);
        System.out.println(dna3);
        System.out.println(result3);
        String dna4 = "ATGTCTCTGTGTGGATTA";
        String result4 = findSimpleGene(dna4, startCodon, stopCodon);
        System.out.println(dna4);
        System.out.println(result4);
        String dna5 = "ATGTCCTCTGTGTGGATTA";
        String result5 = findSimpleGene(dna5, startCodon, stopCodon);
        System.out.println(dna5);
        System.out.println(result5);
    }
}


