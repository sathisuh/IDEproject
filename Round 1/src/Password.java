import java.util.Scanner;

public class Password {

    private static int calculateScore(String pwd) {
        int score = 0;

        int len = pwd.length();
        score += Math.min(len, 20);

        if (len >= 12) score += 15;
        if (len >= 16) score += 15;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : pwd.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        if (hasUpper) score += 10;
        if (hasLower) score += 10;
        if (hasDigit) score += 10;
        if (hasSpecial) score += 20;

        return Math.min(score, 100);
    }

    private static String strengthLevel(int score) {
        if (score <= 20) return "Very Weak";
        else if (score <= 40) return "Weak";
        else if (score <= 60) return "Fair";
        else if (score <= 75) return "Good";
        else if (score <= 90) return "Strong";
        else return "Very Strong";
    }

    private static String feedback(String pwd) {
        StringBuilder fb = new StringBuilder();

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : pwd.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        if (pwd.length() < 12)
            fb.append("Increase length to at least 12 characters. ");

        if (!hasUpper)
            fb.append("Add uppercase letters. ");

        if (!hasLower)
            fb.append("Add lowercase letters. ");

        if (!hasDigit)
            fb.append("Add digits. ");

        if (!hasSpecial)
            fb.append("Add special characters. ");

        if (fb.length() == 0)
            fb.append("Excellent password!");

        return fb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        int score = calculateScore(password);
        String level = strengthLevel(score);
        String feedback = feedback(password);

        System.out.println("Score : " + score + "/100");
        System.out.println("Strength : " + level);
        System.out.println("Feedback : " + feedback);
    }
}

