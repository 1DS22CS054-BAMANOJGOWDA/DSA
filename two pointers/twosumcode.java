
public class twosumcode {
    public int[] twosum(int[] nums, int target){
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            int sum = nums[left] + nums[right];
            if(sum == target){
                return new int[]{left+1,right+1};
            }else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        return new int[]{-1,-1};
    }
}

/*
Time complexity: O(n)
Space complexity: O(1)
Pattern Card — Save This!

🃏 Two Pointer Pattern
Trigger: Sorted array + find a pair + O(1) space requirement
Idea: Start from both ends, move pointers based on comparison with target
Key variants: Two Sum II, Valid Palindrome, Container With Most Water, 3Sum




Binary Search  -   One target value, eliminate half the array each step
Two Pointers  -  Two positions moving toward each other based on a condition
 */
