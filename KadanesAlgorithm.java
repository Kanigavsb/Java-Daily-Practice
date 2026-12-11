public class KadanesAlgorithm {
    public static void main(String args[]){
        int[] arr={-2,3,4,6,-3,1};
        int currsum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            currsum+=arr[i];
            if(currsum>max){
                max=currsum;
            }
            if(currsum<0){
                currsum=0;
            }
        }
        System.out.println(max);
    }
    
}
