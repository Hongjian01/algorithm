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
        if(nums == null || nums.length == 0){
            return new int[]{-1,-1};
        }
        int rightBorder = getRightBorder(nums, target);
        int leftBorder = getLeftBorder(nums, target);
        //case1:target小于左侧 或 大于右侧
        if(rightBorder == -1 || leftBorder == -1){
            return new int[]{-1, -1};
        }
        //case2:target不在数组内部
        int result = rightBorder - leftBorder;
        if(result < 0){
            return new int[]{-1, -1};
        }
        //case3:target在数组内部
        return new int[]{leftBorder, rightBorder};
    }
    //获取target右边界,返回的值恰好是右边界
    //case2:target不在数组内部 ,eg:nums={1,3,5} target=4 ==>rightBorder=1
    int getRightBorder(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int rightBorder = -1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if( nums[mid] <= target ){
                //只要 数组元素<=target，就让left=mid+1
                rightBorder = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return rightBorder;
    }
    //获取target左边界，返回的值恰好是左边界
    //case2:target不在数组内部 ,eg:nums={1,3,5} target=4 ==>leftBorder=2
    int getLeftBorder(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int leftBorder = -1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if( nums[mid] >= target ){
                leftBorder = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return leftBorder;
    }


    //给你一个非负整数 x ，计算并返回 x 的 算术平方根 。
    //由于返回类型是整数，结果只保留 整数部分 ，小数部分 将被舍去 。
    //注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。
    //使用 二分查找 实现x的算术平方根功能
    public int mySqrt(int x) {
        //0 和 1 特殊处理，防止mid==0造成除数为0异常
        if(x == 0){
            return 0;
        }
        if(x == 1){
            return 1;
        }
        int left = 0, right = x;
        int result = 0;
        while(left <= right){
            int mid = left + (right - left)/2;
            if( mid <= x/mid){ //mid * mid == x可能会发生溢出风险，改为 mid = x/mid
                result = mid;
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return result; //也可以直接返回right
    }

    //给你一个正整数 num 。如果 num 是一个完全平方数，则返回 true ，否则返回 false 。
    //完全平方数 是一个可以写成某个整数的平方的整数。换句话说，它可以写成某个整数和自身的乘积。
    //不能使用任何内置的库函数，如  sqrt 。
    public boolean isPerfectSquare(int num) {
        if(num == 0){
            return true;
        }
        if(num == 1){
            return true;
        }
        int left = 0, right = num;
        boolean result = false;
        while(left <= right){
            int mid = left + (right - left)/2;
            long square = (long)mid * mid;
            if( square == num){
                return true;
            }else if( square > num){ //使用mid > num/mid不使用mid*mid防止溢出
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return result;
    }
}
