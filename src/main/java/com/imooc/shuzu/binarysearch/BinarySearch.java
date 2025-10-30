package com.imooc.shuzu.binarysearch;

public class BinarySearch {
    public int search(int[] nums, int target) {
        if(target < nums[0] || target > nums[nums.length - 1]){
            return -1;
        }
        if(target == nums[0]){
            return 0;
        }
        if(target == nums[nums.length - 1]){
            return nums.length - 1;
        }
        int left = 0;
        int right = nums.length - 1;
        //退出条件，left>right
        while( left <= right ){
            int mid = left + (right - left)/2;
            if( nums[mid] == target ){
                return mid;
            }else if( nums[mid] < target ){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return -1;
    }

    //给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。
    //如果目标值不存在于数组中，返回它将会被按顺序插入的位置。数组中无重复元素。
    public int searchInsert(int[] nums, int target) {
        //1.先进行二分查找，判断目标值在数组中的索引位置
        //2.如果目标值不在数组中，返回退出循环时的left值或者right值
        if(target < nums[0]){
            return 0;
        }
        if(target > nums[nums.length - 1]){
            return nums.length;
        }
        int left = 0;
        int right = nums.length - 1;
        int temp = 0;
        while( left <= right ){
            int mid = left + (right - left)/2;
            if( nums[mid] == target ){
                return mid;
            }else if( nums[mid] < target ){
                left = mid + 1;
                temp = left;
            }else{
                right = mid - 1;
                temp = right + 1;
            }
        }
        return temp;
    }

    //给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
    //如果数组中不存在目标值 target，返回 [-1, -1]。
    public int[] searchRange(int[] nums, int target) {

        return new int[]{-1, -1};
    }

    //给你一个非负整数 x ，计算并返回 x 的 算术平方根 。
    //由于返回类型是整数，结果只保留 整数部分 ，小数部分 将被舍去 。
    //注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。
    public int mySqrt(int x) {
        return 0;
    }
}
