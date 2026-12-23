public class FixedArr
{
    public static void main(String args[])
    {
        int[] arr={332,46,77,97,65,44,3,6,432};
        int large=arr[0];
        for(int i=0;i<arr.length;i++){
            if(large<arr[i])
                large=arr[i];
        }
        System.out.println(large);
    }
}