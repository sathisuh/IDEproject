import java.util.*;

public class BrokenKey {

    public static void main(String[] args) {
        String input = "abxcdyef";
        char[] broken = {'x','y'};

        String[] result = keyboard(input, broken);
        System.out.println(Arrays.toString(result));
    }

    public static String[] keyboard(String input, char[] broken) {

        List<Character> brokenSet = new ArrayList<>();
        for (char c : broken) {
            brokenSet.add(c);
        }

        List<String> result = new ArrayList<>();
        int start = 0;
        int maxLen = 0;

        for (int end = 0; end < input.length(); end++) {
            char curr = input.charAt(end);

            if (brokenSet.contains(curr)) {
                start = end + 1;
//                System.out.println(start);
                continue;
            }

            int len = end - start + 1;
            System.out.println(len);

            if (len > maxLen) {
                maxLen = len;
                result.clear();
                result.add(input.substring(start, end + 1));
            } else if (len == maxLen && maxLen > 0) {
                result.add(input.substring(start, end + 1));
            }
        }

        if (maxLen == 0)
            return new String[0];

        return result.toArray(new String[0]);
    }
}
