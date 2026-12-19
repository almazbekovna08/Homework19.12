public class Task3 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello beautiful world");
        int start = sb.indexOf("beautiful");
        int end = start + "beautiful ".length();
        sb.delete(start, end);

        System.out.println(sb.toString());
    }
}
