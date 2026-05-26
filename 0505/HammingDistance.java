public class HammingDistance {

    // 計算 Hamming Distance
    public static int calculate(String s1, String s2) {

        // 長度不同無法比較
        if (s1.length() != s2.length()) {
            throw new IllegalArgumentException(
                "Strings must have same length."
            );
        }

        int distance = 0;

        for (int i = 0; i < s1.length(); i++) {

            if (s1.charAt(i) != s2.charAt(i)) {
                distance++;
            }
        }

        return distance;
    }

    public static void main(String[] args) {

        String str1 = "1101101";
        String str2 = "1001001";

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);

        int result = calculate(str1, str2);

        System.out.println(
            "\nHamming Distance = " + result
        );

        System.out.println("\nTime Complexity:");
        System.out.println(
            "Hamming Distance = O(n)"
        );
    }
}