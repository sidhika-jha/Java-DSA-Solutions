package DSA;

public class binarysearch {
    public static void main(String[] args) {
        int nums[] = {3,5,7,9,11};
        int target = 9;
        
        int result = binary(nums, target);

        if (result!= 1)
        System.out.println("element id foun at index:" +result);
        else
            System.out.println("elemrnt id not found");
    }

    public static int binary(int nums[], int target) {
        int left = 0;
        int right = nums.length-1;
        
        while (left<=right){
            int mid =(left+right)/2;
            
            if (nums[mid] == target)
                return mid;
            else if (nums[mid]< target) {
                left = mid +1;
            }
            else
                right = mid -1;
        }
        return -1;
    }
}
