// Consider the code given below.
// Assume that, before execution of the given code, the files "file1.txt" and
// "file2.txt" have the following text in them.
// Hello friends

import java.io.*;

public class qn7 {
    public static void main(String[] args) {
        try {
            var out = new FileOutputStream("file1.txt", true);       // Opens file1.txt in APPEND mode → new data is added at the END of the file (old data is kept)
            var dout = new DataOutputStream(out);
            dout.writeBytes(", Welcome to the party!");
            dout.close();


            // true → append
            // false → overwrite
                    //If no append flag is provided, FileOutputStream uses false by default, which means the file is opened in overwrite mode.


            var out2 = new FileOutputStream("file2.txt", false);     // Opens file2.txt in OVERWRITE mode → clears old content and writes from START (old data is deleted)
            var dout2 = new DataOutputStream(out2);
            dout2.writeBytes(", Welcome to the party!");
            dout2.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}

// Choose the correct option regarding the contents of file1.txt and file2.txt
// after the program finishes execution.


/* Output :-

    file1.txt:
        Hello friends, Welcome to the party!
    file2.txt:
        Welcome to the party!
*/