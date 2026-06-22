import java.util.Arrays;

public class movezeroes {
   public static void main() {
       int[] arr={1,3,0,4,0,0,7,8,0};
       int j=0;
       for(int i=0;i<arr.length;i++){
           if(arr[i]!=0){
               int temp=arr[i];

               arr[i]=arr[j];
               arr[j]=temp;
               j++;
           }
       }
       System.out.println(Arrays.toString(arr));
    }
}
