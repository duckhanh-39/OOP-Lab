package hust.soict.it1.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) {
        String filename = "BÀI GIẢNG VĂN HÓA KINH DOANH VÀ TINH THẦN KHỞI NGHIỆP.pdf";
        byte[] inputBytes = {0};
        long startTime, endTime;

        try{
            inputBytes = Files.readAllBytes(Paths.get(filename));
        }
        catch(IOException e){
            e.printStackTrace();
        }

        startTime = System.currentTimeMillis();
        String outputString = "";
        for (byte b : inputBytes){
            outputString += (char) b;
        }
        endTime = System.currentTimeMillis();
        System.out.println("Processing time with + operator: " + (endTime - startTime) + " ms");
    }
}
