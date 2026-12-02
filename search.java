import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public static void main(String[] args) {
  String option = args[0];
  String pattern = args[0];
  String file = args[1];
  boolean ignoreCase = false;

  if (args[0].equals("-i")) {
    option = args[0];
    pattern = args[1];
    file = args[2];
    ignoreCase = true;
  }

  File content = new File(file);

  try (Scanner myReader = new Scanner(content)) {
    while (myReader.hasNextLine()) {
      String data = myReader.nextLine();
      boolean match = false;

      if (ignoreCase) {
        String t1 = pattern.toLowerCase();
        String t2 = data.toLowerCase();

        if (t2.indexOf(t1) > -1) {
          match = true;
        }
      }

      else if (data.indexOf(pattern) > -1) {
        match = true;
      }

      if (match) {
        System.out.println(data);
      }

    }
  } catch (FileNotFoundException e) {
    System.out.println("ERROR: Couldn't find " + file);
  }
}
