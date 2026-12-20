Given an integer x, return true if x is a palindrome, and false otherwise.
class Solution {
    public boolean isPalindrome(int x) {
        int temp=x;
        int result=0,rem;
        while(x>0)
        {
            rem=x%10;
            result=result*10+rem;
            x=x/10;
        }
        if(temp==result)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
