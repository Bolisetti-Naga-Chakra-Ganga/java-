public class StringBufferAndBuilder {
    public static void main(String[] args) {
        StringBuilder sb= new StringBuilder("First");

        // to add anything to string
        sb.append(45);
        sb.append(", Now this is the");
        // to convertbto string
        sb.toString();
        // when we print the string Builder it will be automatically converted into String
        System.out.println(sb);
    }
}
