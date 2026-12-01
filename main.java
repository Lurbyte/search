import java.io.File;                  
import java.io.FileNotFoundException; 
import java.util.Scanner;



  public static void main(String[] args) {
    String pattern = args[0];
    String file = args[1];

    File content = new File(file);


    try (Scanner myReader = new Scanner(content)) {
      while (myReader.hasNextLine()) {
        String data = myReader.nextLine();
        if(data.indexOf(pattern) != -1){
            System.out.println(data);
        }
        
      }
    } catch (FileNotFoundException e) {
      System.out.println("ERROR: Couldn't find " + file);
    }
  }





