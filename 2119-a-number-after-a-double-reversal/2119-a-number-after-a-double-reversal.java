class Solution {
    public static int reverse(int n)
    {
        int rev = 0;
        while(n!=0)
        {
            int digit = n % 10;
            rev = rev*10 + digit;
            n = n / 10;
        }
        return rev;
    }
    public boolean isSameAfterReversals(int num) 
    {
        int n = reverse(num);
        int finall = reverse(n);

        return finall == num;
    }
}