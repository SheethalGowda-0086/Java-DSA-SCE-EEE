package com.advanced.DSA.algos.backtracking;

import java.util.ArrayList;
import java.util.List;

class Solution {
    private void solve(int[] nums, List<Integer> output, int index, List<List<Integer>> ans) {
        // base case -> moment index is == length or out of loop
        if (index >= nums.length) {
            ans.add(new ArrayList<>(output)); //
            return;
        }
        // Exclude case -> skip the current index and move one step
        solve(nums, output, index+1, ans);
        // include case -> take the current and move one step
        output.add(nums[index]);
        solve(nums, output, index+1, ans);
        // remove the last answer to store the next answer.
        output.remove(output.size()-1); // backtracking
    }
    public List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index = 0;
        solve(nums, output, index, ans);
        return ans;
    }

    public static void main(String[] args) {
        Solution n = new Solution();
        int[] nums = {1,2,3};
        List<List<Integer>> result = n.subsets(nums);
        for (List<Integer>subset : result) {
            System.out.print(subset + ", ");
        }
    }
}
