// Qn.3(c) - Corrected version of the broken teller program
// File saved as: TellerApp.java  (file name now matches the public class name)
//
// Errors found in the original program:
//
// 1. File name mismatch (compile-time error)
//    The file was saved as "tellerapp.java" but it declares "public class TellerApp".
//    A public class must be saved in a file with exactly the same name (case-sensitive):
//    error: class TellerApp is public, should be declared in a file named TellerApp.java
//    Fix: save the file as TellerApp.java.
//
// 2. main() is not static (runtime / launch error)
//    "public void main(String[] args)" is not the standard JVM entry point. The JVM calls
//    main() before any object exists, so it must be static. On classic JDKs (8-20) the
//    launcher fails with:
//    Error: Main method is not static in class TellerApp, please define the main method as:
//       public static void main(String[] args)
//    Fix: declare it as public static void main(String[] args).
//
// 3. Assigning a value to a final variable (compile-time error)
//    VAT_RATE is declared final and initialised to 0.18, so "VAT_RATE = 0.20;" is illegal:
//    error: cannot assign a value to final variable VAT_RATE
//    Fix: remove the reassignment (a constant must keep its value). If a different rate is
//    needed, store it in a separate, non-final variable.

public class TellerApp {

    public static void main(String[] args) {
        final double VAT_RATE = 0.18;          // constant: assigned once only
        System.out.println("Configured VAT: " + VAT_RATE);
    }
}
