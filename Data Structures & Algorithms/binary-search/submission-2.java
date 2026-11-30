class Solution {
    private int solve(int head, int tail, int[] nums, int target){
        if(head > tail) return -1;
        int mid = head+(tail - head)/2;

        if(nums[mid] == target) return mid;
        else if(target < nums[mid]){
            return solve( head, mid-1, nums, target);
        }else if(target > nums[mid]){
            return solve(mid+1, tail, nums, target);
        }

        return -1;
    }
    public int search(int[] nums, int target) {
        int head = 0;
        int tail = nums.length-1;
        return solve(head, tail, nums, target);
    }
}
