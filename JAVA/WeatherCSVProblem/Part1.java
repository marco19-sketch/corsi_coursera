import edu.duke.*;
import org.apache.commons.csv.*;
import java.io.*;

public class Part1 {
    public CSVRecord coldestHourInFile(CSVParser parser){
        CSVRecord coldestSoFar = null;
        for (CSVRecord currentRow : parser){
            if (coldestSoFar == null){
                coldestSoFar = currentRow;
            }
            else {
                double currentTemp = Double.parseDouble(currentRow.get("TemperatureF"));
                double coldestTemp = Double.parseDouble(coldestSoFar.get("TemperatureF"));
                if (currentTemp == -9999){
                    continue;
                }
                if (currentTemp < coldestTemp){
                    coldestSoFar = currentRow;
                }
            }
        }
        return coldestSoFar;
    }
    public void testColdestHourInFile(){
        FileResource fr = new FileResource("./nc_weather/2015/weather-2015-01-01.csv");
        CSVRecord smallest = coldestHourInFile(fr.getCSVParser());
        System.out.println("Coldes temperature was "+ smallest.get("TemperatureF") +
                            " at " + smallest.get("TimeEST"));
    }
    
    public String fileWithColdestTemperature(){
        CSVRecord coldestSoFar = null;
        File coldestFile = null;
        DirectoryResource dr = new DirectoryResource();
        
        // Find the file with the coldest temperature
        for (File f : dr.selectedFiles()){
            FileResource fr = new FileResource(f);
            CSVRecord currentColdest = coldestHourInFile(fr.getCSVParser());
            if (coldestSoFar == null){
                coldestSoFar = currentColdest;
                coldestFile = f;
            }
            else {
                double currentTemp = Double.parseDouble(currentColdest.get("TemperatureF"));
                double coldestTemp = Double.parseDouble(coldestSoFar.get("TemperatureF"));
                if (currentTemp < coldestTemp){
                    coldestSoFar = currentColdest;
                    coldestFile = f;
                }
            }
        }
        
        //Get all the data from the coldest file
        StringBuilder result = new StringBuilder();
        result.append(String.format("Coldest day was in file %s\n", coldestFile.getName()));
        result.append(String.format("Coldest temperature on that day was %s\n", coldestSoFar.get("TemperatureF")));
        result.append("All the temperature in the coldest day were: \n");
        
        // Read the coldest file again to get all records
        FileResource coldestFR = new FileResource(coldestFile);
        for (CSVRecord row : coldestFR.getCSVParser()){
            String date = row.get("DateUTC");
            String temp = row.get("TemperatureF");
            result.append(String.format("%s %s\n", date, temp));
        }
        
        return result.toString();
    }
    public void testFileWithColdestTemperature(){
        String coldestDay = fileWithColdestTemperature();
        System.out.println(coldestDay);
    }
}
