public class StringAnalyzer {

    public static void analyze(String sentence) {
        // Reverse the sentence using StringBuilder
        StringBuilder sb = new StringBuilder(sentence);
        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + sb.reverse().toString());

        // Compare: String, StringBuilder, StringBuffer
        String s1 = "HDFCLife";
        String s2 = "hdfclife";

        System.out.println("String Comparison: HDFCLife equals hdfclife → " + s1.equals(s2));
        System.out.println("String Comparison: HDFCLife compareTo HDFClife → " + s1.compareTo("HDFCLife"));

        // Demonstrating charAt(), substring(), indexOf()
        System.out.println("charAt(1): " + s1.charAt(1));                 // 'D'
        System.out.println("substring(1,3): " + s1.substring(1, 3));      // 'DF'
        System.out.println("indexOf('F'): " + s1.indexOf('F'));           // 2

        // Mutability Demonstration
        StringBuilder sb1 = new StringBuilder("HDFC");
        StringBuffer sb2 = new StringBuffer("HDFC");

        sb1.append(" Life");
        sb2.append(" Life");

        System.out.println("StringBuilder after append: " + sb1); // Mutable
        System.out.println("StringBuffer after append: " + sb2);  // Mutable

//        // Print explanation as comment
//        System.out.println("\nNote:");
//        System.out.println("→ String is immutable. Operations like concat, replace create new strings.");
//        System.out.println("→ StringBuilder and StringBuffer are mutable (change original object).");
//        System.out.println("→ StringBuffer is thread-safe, StringBuilder is faster (not thread-safe).");
    }
}
