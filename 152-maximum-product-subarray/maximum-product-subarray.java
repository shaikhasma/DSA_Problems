/*
Appraoch 1 : brute force all subarrays & maintain product
TC - 0(N^2)
SC - 0(1)
*/
class Solution {
    public int maxProduct(int[] arr) {
        int prefix = 1;
        int suffix = 1;
        int maxProduct = Integer.MIN_VALUE;

        for( int index = 0; index < arr.length; index++){

            if(prefix == 0){
                prefix =1;
            }

            if(suffix == 0){
                suffix = 1;
            }

            prefix *= arr[index];
            suffix *= arr[arr.length - 1 - index];
            maxProduct = Math.max(maxProduct, Math.max(prefix, suffix));
        }
        return maxProduct;
    }
}