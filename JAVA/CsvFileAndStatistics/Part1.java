import edu.duke.*;
import org.apache.commons.csv.*;

public class Part1 {
        
    public String countryInfo(CSVParser parser, String country){
        for (CSVRecord row : parser){
            if (row.get("Country").equals(country)){
                String exports = row.get("Exports");
                String value = row.get("Value (dollars)");
                return String.format("%s:, %s:, %s", country, exports, value);
            }   
        }
        return "NOT FOUND";
    }
    public void testCountryInfo(){
        FileResource fr = new FileResource("exports_small.csv");
        CSVParser parser = fr.getCSVParser();
        String res = countryInfo(parser, "Germany");
        System.out.println(res);
        
        FileResource fr2 = new FileResource("exportdata.csv");
        CSVParser parser2 = fr2.getCSVParser();
        String res2 = countryInfo(parser2, "Nauru");
        System.out.println(res2);
    }
    
    public void listExportersTwoProducts(CSVParser parser, String exportItem1, String exportItem2){
        for (CSVRecord row : parser){
            //int item1Index = row.get("Exports").indexOf(exportItem1);
            //int item2Index = row.get("Exports").indexOf(exportItem2);
            //if (item1Index != - 1 && item2Index != -1){
            if (row.get("Exports").contains(exportItem1) && row.get("Exports").contains(exportItem2)){
                System.out.println(row.get("Country"));
            }
        }
    }
    public void testListExportersTwoProducts(){
        /*FileResource fr = new FileResource("exports_small.csv");
        CSVParser parser = fr.getCSVParser();
        listExportersTwoProducts( parser,"coffee", "tea");
        
        FileResource fr2 = new FileResource("exports_small.csv");
        CSVParser parser2 = fr2.getCSVParser();
        listExportersTwoProducts( parser2,"gold", "diamond");
        */
        FileResource fr3 = new FileResource("exportdata.csv");
        CSVParser parser3 = fr3.getCSVParser();
        listExportersTwoProducts( parser3,"fish", "nuts");
    }
    
    public int numberOfExporters(CSVParser parser, String exportItem){
        int count = 0;
        for (CSVRecord row : parser){
            int indexOfItem = row.get("Exports").indexOf(exportItem);
            if (indexOfItem != - 1){
                count++;
            }
        }
        return count;
    }
    public void testNumberOfExporters(){
        FileResource fr = new FileResource("exports_small.csv");
        CSVParser parser = fr.getCSVParser();
        int res = numberOfExporters(parser, "coffee");
        System.out.println(res);
        
        FileResource fr2 = new FileResource("exportdata.csv");
        CSVParser parser2 = fr2.getCSVParser();
        int res2 = numberOfExporters(parser2, "gold");
        System.out.println(res2);
    }
    
    public void bigExporters(CSVParser parser, String amount){
        for (CSVRecord row : parser){
            if (row.get("Value (dollars)").length() > amount.length()){
                System.out.println(row.get("Country") + " " + row.get("Value (dollars)"));
            }
        }
    }
    public void testBigExporters(){
        FileResource fr = new FileResource("exportdata.csv");
        CSVParser parser = fr.getCSVParser();
        bigExporters(parser, "$999,999,999,999");
    }
}
