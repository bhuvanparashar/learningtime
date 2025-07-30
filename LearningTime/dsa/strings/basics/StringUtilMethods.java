package exploring.stringTest;

    public class StringUtilMethods {
        public static void main(String[] args) {
            String original = "  Hello, Java 17!  ";
            String name = "JohnDoe123";
            String email = "john.doe@example.com";
            String csv = "apple,banana,orange";
            String multiLine = "Line1\nLine2\nLine3";
            String emoji = "🔥";

            // Basic methods
            System.out.println("Length: " + original.length());                      // 19
            System.out.println("CharAt(2): " + original.charAt(2));                 // 'H'
            System.out.println("Substring(2, 7): " + original.substring(2, 7));     // "Hello"
            System.out.println("Contains 'Java': " + original.contains("Java"));    // true
            System.out.println("Equals: " + "test".equals("test"));                 // true
            System.out.println("EqualsIgnoreCase: " + "Test".equalsIgnoreCase("test")); // true
            System.out.println("IndexOf 'Java': " + original.indexOf("Java"));      // 9
            System.out.println("LastIndexOf '.': " + email.lastIndexOf("."));       // 20
            System.out.println("Replace: " + original.replace("Java", "World"));    // "  Hello, World 17!  "
            System.out.println("ReplaceAll (remove digits): " + name.replaceAll("\\d", "")); // "JohnDoe"
            System.out.println("ToUpperCase: " + name.toUpperCase());               // "JOHNDOE123"
            System.out.println("ToLowerCase: " + name.toLowerCase());               // "johndoe123"
            System.out.println("Trim: '" + original.trim() + "'");                  // "Hello, Java 17!"

            // Newer methods (Java 11+)
            System.out.println("IsEmpty: " + "".isEmpty());                         // true
            System.out.println("IsBlank: " + "   ".isBlank());                      // true
            System.out.println("Split: " + java.util.Arrays.toString(csv.split(","))); // ["apple", "banana", "orange"]
            System.out.println("Join: " + String.join(" | ", "One", "Two", "Three")); // "One | Two | Three"
            System.out.println("Repeat: " + "*".repeat(5));                         // "*****"
            System.out.println("Strip: '" + original.strip() + "'");                // "Hello, Java 17!"
            System.out.println("StripLeading: '" + original.stripLeading() + "'");  // "Hello, Java 17!  "
            System.out.println("StripTrailing: '" + original.stripTrailing() + "'"); // "  Hello, Java 17!"
            System.out.println("CompareTo 'abc' vs 'bcd': " + "abc".compareTo("bcd")); // Negative number
            System.out.println("CompareToIgnoreCase: " + "Java".compareToIgnoreCase("java")); // 0
            System.out.println("ToCharArray: " + java.util.Arrays.toString(name.toCharArray())); // [J, o, h, n, D, o, e, 1, 2, 3]
            System.out.println("Intern: " + new String("hello").intern());         // "hello" (from pool)
            System.out.println("Lines():");
            multiLine.lines().forEach(System.out::println);                        // Line1\nLine2\nLine3
            System.out.println("CodePointAt(0) of '🔥': " + emoji.codePointAt(0)); // 128293
            System.out.println("Transform: " +
                    "test".transform(s -> "Hello " + s.toUpperCase()));                // "Hello TEST"
            System.out.println("Indent:\n" + "Indented".indent(4));                // "    Indented"
        }
}
