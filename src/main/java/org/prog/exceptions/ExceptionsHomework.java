//TODO: write a method which ca cause NullPointerException
// TODO: write try-catc-finally to catch NPE
// TODO: on exception -> print "EXCEPTION CAUGHT!"
// TODO: always print "DONE TRY-CATCH-FINALLY"
public class ExceptionsHomework {
}




    public static void main(String[] args) {
        try {
            causeNPE();
        } catch (NullPointerException e) {
            System.out.println("NPE");
        } finally {
            System.out.println("TRY-CATCH-FINALLY");
        }
    }

    public static void causeNPE() {
        String str = null;
        str.length();
    }


