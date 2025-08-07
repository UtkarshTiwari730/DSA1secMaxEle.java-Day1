public class DSA2SecMAxEle {
    public static void main(String[] args) {
        int arr[]={1,3,13,9,2,8,15};
        int max1=arr[0];
        int max2=arr[0];

        for(int i=1;i<arr.length;i++){
            if(max1<arr[i]){
                max2=max1;
                max1=arr[i];
            }
        if(max2<arr[i] && max1!=arr[i]){
            max2=arr[i];
        }

        }
        System.out.println(max2);
    }
    
}
