import java.util.Scanner;

class Palindrome {

    public boolean isPalindrome(int n) {

        int s = 0, num = 0;

        n = Math.abs(n);

        int k = n;

        while(n > 0)
        {
            num = n % 10;
            n = n / 10;
            s = s * 10 + num;
        }

        if(k == s)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Palindrome obj = new Palindrome();

        boolean ans = obj.isPalindrome(n);

        System.out.println(ans);
    }
}