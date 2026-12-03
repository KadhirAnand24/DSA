class Solution {
    public String multiply(String num1, String num2) {

        int len1 = num1.length();
        int len2 = num2.length();

        int[] rez = new int[len1 + len2];

        for (int i = len1 - 1; i >= 0; i--) {

            int carry = 0;
            int d1 = num1.charAt(i) - '0';

            for (int j = len2 - 1; j >= 0; j--) {

                int idx = i + j + 1;

                int d2 = num2.charAt(j) - '0';

                int sum = d1 * d2 + carry + rez[idx];

                rez[idx] = sum % 10;
                carry = sum / 10;
            }

            rez[i] += carry;
        }

        int i = 0;

        while (i < rez.length - 1 && rez[i] == 0) {
            i++;
        }

        StringBuilder sb = new StringBuilder();

        while (i < rez.length) {
            sb.append(rez[i++]);
        }

        return sb.toString();
    }
}