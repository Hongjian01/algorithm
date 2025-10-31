package com.imooc.shuzu.removelement;

public class RemoveElement {

    //给你一个数组 nums 和一个值 val，你需要 原地 移除所有数值等于 val 的元素。元素的顺序可能发生改变。
    // 然后返回 nums 中与 val 不同的元素的数量。
    //暴力算法:leetcode不能通过
    public int removeElement(int[] nums, int val) {
        int length = nums.length;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == val) {
                for (int j = i + 1; j < nums.length; j++) {
                    //i后面的所有数组元素往前移一位
                    nums[j-1] = nums[j];
                }
                i--;
                length--;
            }
        }
        return length;
    }

    //双指针法
    //快指针负责"侦察"：检查每个元素是否需要保留
    //慢指针负责"建设"：只在需要保留的元素位置进行赋值操作
    //最终慢指针的位置就是新数组的长度
    int removeElementWithTwoPointers(int[] nums, int val) {
        int slowPointer = 0;
        for (int fastPointer = 0; fastPointer < nums.length; fastPointer++) {
            //快指针负责遍历数组，检查每个元素是否需要保留（是否是有效元素）
            if (nums[fastPointer] != val) {
                //将有效元素赋值给慢指针所指向位置，并将慢指针指向下一个位置
                nums[slowPointer] = nums[fastPointer];
                slowPointer++;
            }
        }
        return slowPointer;
    }

    //给你一个 非严格递增排列 的数组 nums ，请你 原地 删除重复出现的元素，使每个元素 只出现一次 ，
    // 返回删除后数组的新长度。元素的 相对顺序 应该保持 一致 。然后返回 nums 中唯一元素的个数。
    public int removeDuplicates(int[] nums) {

    }
}
