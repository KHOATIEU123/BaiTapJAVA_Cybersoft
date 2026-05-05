public class Two_Sum_II {
    public static void main(String[] args) {
        int [] result = two_sum(new int[]{2,7,11,15},9);
        System.out.println(result[0] + ", " + result[1]);

    }
    public static int[] two_sum(int[]sum, int t){
        int L = 0;
        int R = sum.length -1;

    while (L < R){

        int S = sum[L] + sum[R];
        if (S == t){
            return new int[] {L +1 , R +1};
        } else if (S < t) {
            L = L+1;
            
        }else {
            R = R -1;
        }
    }
    return new int[]{-1,-1};

    }

}


