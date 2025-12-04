import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class AdventTemplate {
    public static void main(String[] args) {


        // get a list of Strings from the data file we created
        ArrayList<String> fileData = getFileData("src/data");
        int count=0;
        int dialPos =50;
        // go through the list line by line
        for (int i = 0; i < fileData.size(); i++) {
            String current = fileData.get(i);
            System.out.println("Processing line: " + current);



            if(current.substring(0,1).equals("L")){
                dialPos-=Integer.parseInt(current.substring(1));
                if (dialPos<0){
                    dialPos=100-Math.abs(dialPos);
                }


            }
            else if(current.substring(0,1).equals("R")){
                dialPos+=Integer.parseInt(current.substring(1));
                if (dialPos>100){
                    dialPos=dialPos%100;
                }
            }
            if(dialPos==0){
                count++;
            }

            System.out.println(dialPos);
        }
        System.out.println(count);
    }


    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            return fileData;
        }
        catch (FileNotFoundException e) {
            return fileData;
        }
    }
}
