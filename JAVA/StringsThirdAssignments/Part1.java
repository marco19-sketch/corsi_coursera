import edu.duke.*;

public class Part1 {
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
    
    public void printAllGenes(String dna){
        while (true){
            String gene = findGene(dna);
            //System.out.println(dna);
            if (gene.isEmpty()){
                break;
            }
            System.out.println(gene);
            //dna = dna.substring(startIndex + gene.length());
            int start = dna.indexOf(gene);
            System.out.println("start = " + start);
            int stop = start + gene.length();
            System.out.println("stop = " + stop);
            dna = dna.substring(stop);
        }
    }
    
        public StorageResource getAllGenes(String dna){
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
    
    public double cgRatio(String dna){
        int cIndex = 0;
        int gIndex = 0;
        int gCount = 0;
        int cCount = 0;
        while (cIndex < dna.length()){
            cIndex = dna.indexOf("C", cIndex);
            //System.out.println("cIndex = "+ cIndex);
                if (cIndex != - 1){
                    cCount++;
                    cIndex++;
                } else {
                    break;
            }
        }
        while (gIndex < dna.length()){
            gIndex = dna.indexOf("G", gIndex);
            //System.out.println("gIndex after call: "+gIndex);
                if (gIndex != - 1){
                    gCount++;
                    //System.out.println("gCount in if block: "+ gCount);
                    gIndex++;
                } else {
                    break;
            }
        }
        // Trying just one while loop
        /*while (gIndex < dna.length() || cIndex < dna.length()){
            gIndex = dna.indexOf("G", gIndex);
            cIndex = dna.indexOf("C", cIndex);
            //System.out.println("gIndex after call: "+gIndex);
                if (gIndex != - 1){
                    gCount++;
                    System.out.println("gCount in if block: "+ gCount);
                    gIndex++;
                    System.out.println("gIndex in if block: "+ gIndex);
                }
                if (cIndex != - 1){
                    cCount++;
                    System.out.println("cCount in if block: "+ cCount);
                    cIndex++;
                    System.out.println("cIndex in if block: "+ cIndex);
                }
                if (cIndex == - 1 && gIndex == - 1){
                    break;
                }
            }*/
        
        //System.out.println("cCount: "+ cCount +" gCount: "+ gCount +" dna length "+ dna.length());
        return ((double)cCount + gCount) / dna.length();
    }
    
    public int countCTG(String dna){
        int startIndex = 0;
        int count = 0;
        while (true){
            startIndex = dna.indexOf("CTG", startIndex);
            if (startIndex != -1){
                count++;
                startIndex += 3;
            } else {
                break;
            }
        }
        return count;
    }
    
    public void processGene(StorageResource sr){
        int count = 0;
        int countCGratio = 0;
        int longestGeneLength = 0;
        String longestGene = "";
        for (String str : sr.data()){
            System.out.println("Gene: " + str);
            if (str.length() > longestGeneLength){
                longestGeneLength = str.length();
                longestGene = str;
            }
            if (str.length() > 9){
                System.out.println(str);
                count++;
                if (cgRatio(str) > 0.35){
                    countCGratio++;
                    System.out.println("String with CG ratio > 0.35: " + str);
                    System.out.println("CG ratio = "+ cgRatio(str));
                }
            }
        }
        System.out.println("count line > 9 = " + count);
        System.out.println("Longest gene = "+ longestGene + "\n");
        System.out.println("CG ratio > 0.35 count = " + countCGratio);
        System.out.println("Longest gene length = " + longestGeneLength);
    }
    
    public int countGenes(String dna){
        int count = 0;
        StorageResource sr = getAllGenes(dna);
        for (String gene : sr.data()){
            count++;
        }
        return count;
    }
    
    public void testCountGenes(){
        FileResource fr = new FileResource("dnaTestFile.txt");
        String dna = fr.asString();
        int count = countGenes(dna);
        System.out.println(count);
    }
    
    public void testProcessGene(){
        /*FileResource fr3 = new FileResource("dna-1.txt");
        String dna1 = fr3.asString();
        StorageResource sr = getAllGenes(dna1);
        processGene(sr);
        
        FileResource fr4 = new FileResource("dna-2.txt");
        String dna2 = fr4.asString();
        StorageResource sr2 = getAllGenes(dna2);
        processGene(sr2);
        
        FileResource fr5 = new FileResource("dna-3.txt");
        String dna3 = fr5.asString();
        StorageResource sr3 = getAllGenes(dna3);
        processGene(sr3);
        
        String dna4 = "CACCCTTAGGCAGTGTATACTCTTCCATAAACGAGCTATTAGTTATGAGGTCCGTAGATTGAAAAGGGTGACGGAATTCGGCCGAACGGGAAAGACGGACATCTAGGTATCCTGAGCACGGTTGC";
        StorageResource sr4 = getAllGenes(dna4);
        processGene(sr4);
        
        FileResource fr = new FileResource("LongDnaString.txt");
        String dna5 = fr.asString();
        StorageResource sr5 = getAllGenes(dna5);
        processGene(sr5);
        
        FileResource fr2 = new FileResource("brca1line.fa");
        String dna6 = fr2.asString().toUpperCase();
        System.out.println("file brca1line.fa = " + dna6);
        StorageResource sr6 = getAllGenes(dna6);
        processGene(sr6); 
        */
        FileResource fr6 = new FileResource("dnaTestFile-2.txt");
        String dna7 = fr6.asString().toUpperCase();
        StorageResource sr6 = getAllGenes(dna7);
        processGene(sr6);
        
        FileResource fr7 = new FileResource("dnaTestFile-3.txt");
        String dna8 = fr7.asString().toUpperCase();
        StorageResource sr7 = getAllGenes(dna8);
        processGene(sr7);
        
        FileResource fr8 = new FileResource("dnaTestFile-5.txt");
        String dna9 = fr8.asString();
        StorageResource sr8 = getAllGenes(dna9);
        processGene(sr8);
    }
    
    public void testCountCTG(){
        String dna = "AATAATTGATGCGTTAAATGACCTAGATGGCTTAACTGATAGATGGCCTAACTGATGTAA";
        int res = countCTG(dna);
        System.out.println(res);
        
        FileResource fr = new FileResource("dnaTestFile-4.txt");
        String dna2 = fr.asString();
        int res2 = countCTG(dna2);
        System.out.println(res2);
    }
    
    public void testCgRatio(){
        String dna = "ATGCCGTGAC";
        Double res = cgRatio(dna);
        System.out.printf("C-G ratio = " +"%.2f", res);
        
        String dna2 = "AATAATTGATGCGTTAAATGACCTAGATGGCTTAACTGATAGATGGCCTAACTGATGTAA";
        Double res2 = cgRatio(dna2);
        System.out.printf("\nC-G ratio = " + "%.2f", res2);
    }
    
    public void testPrintAllGenes(){
        //                    V--v--S--V--v--S--
        //String dna = "AATAATTGATGCGTTAAATGACCTAGATGGCTTAACTGATAGATGGCCTAACTGATGTAA";
        //printAllGenes(dna);
        //             -V--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--v--S-!#--v--v--v--v--v--v--v--v--v--v#V--v--v--v--v--v--v--v--v--v--v--v--S-!
        //String dna2 = "GATGCCCCTAAGAACCTCTCGGTCGACGCAAGCGATTACACTCCTGTCACATCATAATCGTTTGCTATTCAGGGGTTGACCAACACCGGATAGCTTTTCACTTGAAGTATTATGCACGACAGGGTGCGTGTACCAACTAAACCTGTTTTAACTTACCTCAGACTAGTTGGAAGTGTGGCTAGATCTTAGCTTTCGTCACTAGAGGGCCCACGCTTAGTTTTTATGATCCATTGATCTCCTAGACGCTGCAAGATTTGCAACCAGGCAGACTTAGCGGTAGGTCCTAGTGCAGCGGGACTTTTTTTCTATAGTCGTTGAGAGGAGGAGTCGTCAGACCAGATACCTTTGATGTCCTGATTGGAAGGACCGTTGGCCCCCGACCCTTAGACAGTGTACTCAGTTCTATAAACGAGCTATTAGATATGAGATCCGTAGATTGAAAAGGGTGACGGAATTCGCCCGGACGCAAAAGACGGACAGCTAGGTATCCTGAGCACGGTTGCGCGTCCGAATCAAGCTCCTCTTTACAGGCCCCGGTTTCTGTTGGTCGTAGAGCGCAGAACGGATTGGGGGGATGTACGACAATATCTCTTAGTCACCTTTGGGTCACGGTCTGCTACCTTACAGGAATTCAGACCGTCCTTTAATTTCCCTTGCATATATGTTGCGTTTCTTCGACCTTCTAACCGCACCCTTAGGACGAAGACAGATACGTTCTTACCCATACTCCACCGTTGGCAGCGGGATCGCATGTCCCACGTGAAACATTGCTAAACCCTCAGGCCTCTGAGCGACAAAAGCTTTAAAGGGAAATTCGCGCCCATAACTTGGTCCGAATACGGGTTCTAGCATCGTTCGTCTGAGTTTGTTCTATATAAAACGGGCGCAATGTCTGCTTTGATCAACCTCCAATACCTCGTATGATTGTGCACCCGCCGGTGACCACTCAATGATGTGGGGTCCCCGTTGCAACTACGAGGATTTATTGAGACCGACCTAC";
        //printAllGenes(dna2);
        
        FileResource fr = new FileResource("brca1line.fa");
        String dna3 = fr.asString();
        System.out.println("\n**********brca1line : " + dna3);
        printAllGenes(dna3.toUpperCase());
        
        FileResource fr2 = new FileResource("dnaTestFile.txt");
        String dna4 = fr2.asString();
        printAllGenes("test question" + dna4);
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
    }
    
    public void testGetAllGenes(){
        String dna = "GATGCCCCTAAGAACCTCTCGGTCGACGCAAGCGATTACACTCCTGTCACATCATAATCGTTTGCTATTCAGGGGTTGACCAACACCGGATAGCTTTTCACTTGAAGTATTATGCACGACAGGGTGCGTGTACCAACTAAACCTGTTTTAACTTACCTCAGACTAGTTGGAAGTGTGGCTAGATCTTAGCTTTCGTCACTAGAGGGCCCACGCTTAGTTTTTATGATCCATTGATCTCCTAGACGCTGCAAGATTTGCAACCAGGCAGACTTAGCGGTAGGTCCTAGTGCAGCGGGACTTTTTTTCTATAGTCGTTGAGAGGAGGAGTCGTCAGACCAGATACCTTTGATGTCCTGATTGGAAGGACCGTTGGCCCCCGACCCTTAGACAGTGTACTCAGTTCTATAAACGAGCTATTAGATATGAGATCCGTAGATTGAAAAGGGTGACGGAATTCGCCCGGACGCAAAAGACGGACAGCTAGGTATCCTGAGCACGGTTGCGCGTCCGAATCAAGCTCCTCTTTACAGGCCCCGGTTTCTGTTGGTCGTAGAGCGCAGAACGGATTGGGGGGATGTACGACAATATCTCTTAGTCACCTTTGGGTCACGGTCTGCTACCTTACAGGAATTCAGACCGTCCTTTAATTTCCCTTGCATATATGTTGCGTTTCTTCGACCTTCTAACCGCACCCTTAGGACGAAGACAGATACGTTCTTACCCATACTCCACCGTTGGCAGCGGGATCGCATGTCCCACGTGAAACATTGCTAAACCCTCAGGCCTCTGAGCGACAAAAGCTTTAAAGGGAAATTCGCGCCCATAACTTGGTCCGAATACGGGTTCTAGCATCGTTCGTCTGAGTTTGTTCTATATAAAACGGGCGCAATGTCTGCTTTGATCAACCTCCAATACCTCGTATGATTGTGCACCCGCCGGTGACCACTCAATGATGTGGGGTCCCCGTTGCAACTACGAGGATTTATTGAGACCGACCTAC";
        StorageResource sr = getAllGenes(dna);
        System.out.println("Storage = " + sr);
        int count = 0;
        for (String gene : sr.data()){
            count++;
        }
        System.out.println(count);
    }
}

