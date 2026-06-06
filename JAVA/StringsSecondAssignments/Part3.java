import edu.duke.*;

public class Part3 {
    public int findStopCodon(String dna, int startIndex, String stopCodon){
        int currIndex = dna.indexOf(stopCodon, startIndex + 3);
        while (currIndex != -1){
            if ((currIndex - startIndex) % 3 == 0){
                return currIndex;
            } else {
                currIndex = dna.indexOf(stopCodon, currIndex + 1);   
                }
            }
        //System.out.println("dna length = " + dna.length());
        return dna.length();
        }
    
    public String findGene(String dna){
        int startIndex = dna.indexOf("ATG");
        if (startIndex == -1){
            return "";
        }
        int stopTAA = findStopCodon(dna, startIndex, "TAA");
        int stopTAG = findStopCodon(dna, startIndex, "TAG");
        int stopTGA = findStopCodon(dna, startIndex, "TGA");
        int stopCodonIndex = Math.min(stopTAA , Math.min(stopTAG, stopTGA));
        //System.out.println("Stop codon = " + stopCodonIndex);
        if (stopCodonIndex == (dna.length())){
            return "";
        }
        return dna.substring(startIndex, stopCodonIndex + 3);
    }
    
    public StorageResource findAllGenes(String dna){
        StorageResource sr = new StorageResource();
        while (true){
            String gene = findGene(dna);
            if (gene.isEmpty()){
                break;
            }
            sr.add(gene);
            int start = dna.indexOf(gene);
            int stop = start + gene.length();
            dna = dna.substring(stop);
            }
        return sr;
    }
    
    /*public void printAllGenes(String dna){
        while (true){
            String gene = findGene(dna);
            //System.out.println(dna);
            if (gene.isEmpty()){
                break;
            }
            System.out.println("Gene = " + gene);
            //dna = dna.substring(startIndex + gene.length());
            int start = dna.indexOf(gene);
            //System.out.println("start = " + start);
            int stop = start + gene.length();
            //System.out.println("stop = " + stop);
            dna = dna.substring(stop);
        }
    }*/
    
    public void printAllGenes(String dna){
        StorageResource sr = findAllGenes(dna);
        for (String gene : sr.data()){
            System.out.println("Gene = " + gene);
        }
    }
    
    public int countGenes(String dna){
        int count = 0;
        StorageResource sr = findAllGenes(dna);
        for (String gene : sr.data()){
            count++;
        }
        return count;
    }
    
    public void testCountGenes(){
        String dna =  "GATGCCCCTAAGAACCTCTCGGTCGACGCAAGCGATTACACTCCTGTCACATCATAATCGTTTGCTATTCAGGGGTTGACCAACACCGGATAGCTTTTCACTTGAAGTATTATGCACGACAGGGTGCGTGTACCAACTAAACCTGTTTTAACTTACCTCAGACTAGTTGGAAGTGTGGCTAGATCTTAGCTTTCGTCACTAGAGGGCCCACGCTTAGTTTTTATGATCCATTGATCTCCTAGACGCTGCAAGATTTGCAACCAGGCAGACTTAGCGGTAGGTCCTAGTGCAGCGGGACTTTTTTTCTATAGTCGTTGAGAGGAGGAGTCGTCAGACCAGATACCTTTGATGTCCTGATTGGAAGGACCGTTGGCCCCCGACCCTTAGACAGTGTACTCAGTTCTATAAACGAGCTATTAGATATGAGATCCGTAGATTGAAAAGGGTGACGGAATTCGCCCGGACGCAAAAGACGGACAGCTAGGTATCCTGAGCACGGTTGCGCGTCCGAATCAAGCTCCTCTTTACAGGCCCCGGTTTCTGTTGGTCGTAGAGCGCAGAACGGATTGGGGGGATGTACGACAATATCTCTTAGTCACCTTTGGGTCACGGTCTGCTACCTTACAGGAATTCAGACCGTCCTTTAATTTCCCTTGCATATATGTTGCGTTTCTTCGACCTTCTAACCGCACCCTTAGGACGAAGACAGATACGTTCTTACCCATACTCCACCGTTGGCAGCGGGATCGCATGTCCCACGTGAAACATTGCTAAACCCTCAGGCCTCTGAGCGACAAAAGCTTTAAAGGGAAATTCGCGCCCATAACTTGGTCCGAATACGGGTTCTAGCATCGTTCGTCTGAGTTTGTTCTATATAAAACGGGCGCAATGTCTGCTTTGATCAACCTCCAATACCTCGTATGATTGTGCACCCGCCGGTGACCACTCAATGATGTGGGGTCCCCGTTGCAACTACGAGGATTTATTGAGACCGACCTAC";
        int count = countGenes(dna);
        System.out.println("Count = " + count);
    }
    
    public void testFindAllGenes(){
        String dna = "GATGCCCCTAAGAACCTCTCGGTCGACGCAAGCGATTACACTCCTGTCACATCATAATCGTTTGCTATTCAGGGGTTGACCAACACCGGATAGCTTTTCACTTGAAGTATTATGCACGACAGGGTGCGTGTACCAACTAAACCTGTTTTAACTTACCTCAGACTAGTTGGAAGTGTGGCTAGATCTTAGCTTTCGTCACTAGAGGGCCCACGCTTAGTTTTTATGATCCATTGATCTCCTAGACGCTGCAAGATTTGCAACCAGGCAGACTTAGCGGTAGGTCCTAGTGCAGCGGGACTTTTTTTCTATAGTCGTTGAGAGGAGGAGTCGTCAGACCAGATACCTTTGATGTCCTGATTGGAAGGACCGTTGGCCCCCGACCCTTAGACAGTGTACTCAGTTCTATAAACGAGCTATTAGATATGAGATCCGTAGATTGAAAAGGGTGACGGAATTCGCCCGGACGCAAAAGACGGACAGCTAGGTATCCTGAGCACGGTTGCGCGTCCGAATCAAGCTCCTCTTTACAGGCCCCGGTTTCTGTTGGTCGTAGAGCGCAGAACGGATTGGGGGGATGTACGACAATATCTCTTAGTCACCTTTGGGTCACGGTCTGCTACCTTACAGGAATTCAGACCGTCCTTTAATTTCCCTTGCATATATGTTGCGTTTCTTCGACCTTCTAACCGCACCCTTAGGACGAAGACAGATACGTTCTTACCCATACTCCACCGTTGGCAGCGGGATCGCATGTCCCACGTGAAACATTGCTAAACCCTCAGGCCTCTGAGCGACAAAAGCTTTAAAGGGAAATTCGCGCCCATAACTTGGTCCGAATACGGGTTCTAGCATCGTTCGTCTGAGTTTGTTCTATATAAAACGGGCGCAATGTCTGCTTTGATCAACCTCCAATACCTCGTATGATTGTGCACCCGCCGGTGACCACTCAATGATGTGGGGTCCCCGTTGCAACTACGAGGATTTATTGAGACCGACCTAC";
        StorageResource res = findAllGenes(dna);
        System.out.println(res);
    }
    
    public void testPrintAllGenes(){
        //                    V--v--S--V--v--S--
        //String dna = "AATAATTGATGCGTTAAATGACCTAGATGGCTTAACTGATAGATGGCCTAACTGATGTAA";
        //printAllGenes(dna);
        //             -V--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--S-!#--v--v--v--v--v--v--v--v--v--v#V--v--v--v--v--v--v--v--v--v--v--v--S-!
        String dna2 = "GATGCCCCTAAGAACCTCTCGGTCGACGCAAGCGATTACACTCCTGTCACATCATAATCGTTTGCTATTCAGGGGTTGACCAACACCGGATAGCTTTTCACTTGAAGTATTATGCACGACAGGGTGCGTGTACCAACTAAACCTGTTTTAACTTACCTCAGACTAGTTGGAAGTGTGGCTAGATCTTAGCTTTCGTCACTAGAGGGCCCACGCTTAGTTTTTATGATCCATTGATCTCCTAGACGCTGCAAGATTTGCAACCAGGCAGACTTAGCGGTAGGTCCTAGTGCAGCGGGACTTTTTTTCTATAGTCGTTGAGAGGAGGAGTCGTCAGACCAGATACCTTTGATGTCCTGATTGGAAGGACCGTTGGCCCCCGACCCTTAGACAGTGTACTCAGTTCTATAAACGAGCTATTAGATATGAGATCCGTAGATTGAAAAGGGTGACGGAATTCGCCCGGACGCAAAAGACGGACAGCTAGGTATCCTGAGCACGGTTGCGCGTCCGAATCAAGCTCCTCTTTACAGGCCCCGGTTTCTGTTGGTCGTAGAGCGCAGAACGGATTGGGGGGATGTACGACAATATCTCTTAGTCACCTTTGGGTCACGGTCTGCTACCTTACAGGAATTCAGACCGTCCTTTAATTTCCCTTGCATATATGTTGCGTTTCTTCGACCTTCTAACCGCACCCTTAGGACGAAGACAGATACGTTCTTACCCATACTCCACCGTTGGCAGCGGGATCGCATGTCCCACGTGAAACATTGCTAAACCCTCAGGCCTCTGAGCGACAAAAGCTTTAAAGGGAAATTCGCGCCCATAACTTGGTCCGAATACGGGTTCTAGCATCGTTCGTCTGAGTTTGTTCTATATAAAACGGGCGCAATGTCTGCTTTGATCAACCTCCAATACCTCGTATGATTGTGCACCCGCCGGTGACCACTCAATGATGTGGGGTCCCCGTTGCAACTACGAGGATTTATTGAGACCGACCTAC";
        printAllGenes(dna2);
    }
    public void testFindStopCodon(){
        //          V--V--
        String a = "ATGTAAAGC";
        int stop1 = findStopCodon(a, 0, "TAA");
        System.out.println(stop1);
                //  V-----V
        String b = "ATGCCGTGAC";
        int stop2 = findStopCodon(b, 0, "TGA");
        System.out.println(stop2);
        //          V--v--v--V
        String c = "ATGCCTAGATAGCG";
        int stop3 = findStopCodon(c, 0, "TAG");
        System.out.println(stop3);
        //          V--v--v--v--v-
        String d = "ATGCCTAGAAAGCG";
        int stop4 = findStopCodon(d, 0, "TAG");
        System.out.println(stop4);
        //          V--v--v--v--v--v--v--v--V--v--
        String e = "ATGGCGCCGTTAGCTTACGTAGCATAAACTG";
        int stop5 = findStopCodon(e, 0, "TAA");
        System.out.println(stop5);
    }
    
    public void testFindGene(){
        //             V--v--v--v--v--v--v--v--V--v--
        String dnaA = "ATGGCGCCGTTAGCTTACGTAGCATAAACTG";
        String resA = findGene(dnaA);
        System.out.println(dnaA);
        System.out.println("Valid TAA = " +resA);
         //            v--v--v--v--v--v--v--v--V--v--
        String dnaB = "TTGGCGCCGTTAGCTTACGTAGCATAAACTG";
        String resB = findGene(dnaB);
        System.out.println(dnaB);
        System.out.println("Missing ATG = " + resB);
         //            V--v--v--V--v--v--v--v--v--v--
        String dnaC = "ATGGCGCCGTGAGCTTACGTAGCATAAACTG";
        String resC = findGene(dnaC);
        System.out.println(dnaC);
        System.out.println("TGA & TAA = " + resC);
         //            V--v--v--V--v--v--v--v--v--v--
        String dnaD = "ATGGCGCCGTAGGCTTACGTAGCATAAACTG";
        String resD = findGene(dnaD);
        System.out.println(dnaD);
        System.out.println("TAG & TAA = " + resD);
         //            V--v--v--v--v--v--v--v--v--v--
        String dnaE = "ATGGCGCCGTGGGCTTACGTAGCATTAACTG";
        String resE = findGene(dnaE);
        System.out.println(dnaE);
        System.out.println("No valid stop = " + resE);
         //            V--v--v--v--v--v--v--v--v--v--
        String dnaQ1 ="AATGCTAACTAGCTGACTAAT";
        String resQ1 = findGene(dnaQ1);
        System.out.println(dnaQ1);
        System.out.println("Question 1 = " + resQ1);
    }
}

