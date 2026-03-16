public class solution{
    public boolean isHappy(int n){
        while (n!=1 && n!= 4){
            int sum = 0;
            while (n>0){
                int digit = n%10;
                sum += digit*digit;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }
    public static void main(String[] args)
{
    Solution obj = new Solution();
    int n = 19;
    if(obj.isHappy(n)){
        System.out.println(n+"is a Happy Number");
    }
    else{
        System.out.println(n + "is not a happy number");
    }
}
}