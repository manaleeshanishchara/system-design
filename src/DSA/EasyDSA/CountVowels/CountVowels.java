package DSA.EasyDSA.CountVowels;

public class CountVowels {

    static int countVowels(String str) {
        // TODO: write logic

        int vovelCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vovelCount++;
            }
        }

        return vovelCount;
    }

    public static void main(String[] args) {
        String str = "Hello World";
        System.out.println("Vowels in \"" + str + "\" = " + countVowels(str));
    }
}
