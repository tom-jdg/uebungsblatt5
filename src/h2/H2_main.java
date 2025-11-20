package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 54456;
        int[] a = new int[9];

        String[] s = String.valueOf(n).split("");
        int digits = s.length;

        int leftDigits = Math.min(9, digits);

        int pos = 8; // Array-Index

        for (int i = leftDigits - 1; i >= 0; i--) {
            a[pos] = Integer.parseInt(s[i]);
            pos--;
        }
    }
}
