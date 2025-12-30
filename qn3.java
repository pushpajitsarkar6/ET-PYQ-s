
// Consider the following Java code that uses chained exceptions.

class FileProcessingException extends Exception {
    public FileProcessingException(String message) {
        super(message);  //Step : 8              // “Send this message("Error processing file") to the parent Exception class so it can store it and show it later - e.getCause().getMessage()”
    }
}

class InvalidFileFormatException extends Exception {
    public InvalidFileFormatException(String message) {
        super(message);  //Step : 4              // “Send this message("File format not supported") to the parent Exception class so it can store it and show it later - e.getMessage()”
    }
}



public class qn3 {
    public static void main(String[] args) {
        try {
            processFile();  //Step : 1
        } catch (FileProcessingException e) {  //Step : 11
            System.out.println(e.getMessage());  //Step : 12                     - OutPut => Error processing file (Step : 7-> 8-> 12)
            System.out.println(e.getCause().getMessage());  //Step : 13          - OutPut => File format not supported (Step : 3-> 4-> 5-> 6-> 9-> 13)
        }
    }

    public static void processFile() throws FileProcessingException {
        try {
            validateFile();  //Step : 2
        } catch (InvalidFileFormatException e) {  //Step : 6
            FileProcessingException fpe = new FileProcessingException("Error processing file");   //Step : 7
            fpe.initCause(e);  //Step : 9           // fpe.initCause(e); is setting the InvalidFileFormatException object (e) as the cause of the FileProcessingException (fpe).
            throw fpe; //Step : 10
        }
    }

    public static void validateFile() throws InvalidFileFormatException {
        throw new InvalidFileFormatException("File format not supported");  //Step : 3  //Step : 5
    }
}