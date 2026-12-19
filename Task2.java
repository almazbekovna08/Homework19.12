public class Task2 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("I love programming");
        int index = sb.indexOf("programming");
        sb.insert(index, "Java ");

        System.out.println(sb.toString());
    }
}
