package DSA;

public class linearsearch {
    public static void main(String[] args) {
        int nums[] = {2, 4, 6, 8, 10};
        int target = 10;

        int result1 = linears(nums, target);
        int result2 = binary(nums, target);

        if (result2 != -1)
            System.out.println("Element is found at:" + result1);
        else
            System.out.println("element not found");

    }

    public static int linears(int[] nums, int target) {
        int steps = 0;
        for (int i = 0; i < nums.length; i++) {
            steps++;
            if (nums[i] == target) {
                System.out.println("steps taken by linear:" + steps);
                return i;
            }
        }
            System.out.println("steps taken by linear:" + steps);
            return -1;

        }


        public static int binary ( int[] nums, int target){
            int steps = 0;
            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {
                int mid = (left + right) / 2;

                if (nums[mid] == target) {
                    System.out.println("steps taken by binary:" + steps);
                    return mid;
                } else if (nums[mid] < target) {
                    left = mid + 1;
                } else
                    right = mid - 1;
            }

            return -1;

        }
    }

