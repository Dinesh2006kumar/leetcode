class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> ans = new HashSet<>();
        for(int num:nums1){
            ans.add(num);
        }
        for(int num:nums2){
            ans.add(num);
        }
        for(int num:nums3){
            ans.add(num);
        }

        ArrayList<Integer> arr = new ArrayList<>();
        for(int num:ans){
            if(isContains(num,nums1,nums2,nums3)){
                arr.add(num);
            }
        }
        return arr;
    }

    public boolean isContains(int value,int[] nums1, int[] nums2, int[] nums3){
        boolean n1=false;
        boolean n2 = false;
        boolean n3 = false;
        for(int num:nums1){
            if(num==value){
                n1=true;
                break;
            }
        }
        for(int num:nums2){
            if(num==value){
                n2=true;
                break;
            }
        }
        for(int num:nums3){
            if(num==value){
                n3=true;
                break;
            }
        }

        return (n1&&n2)||(n2&&n3)||(n3&&n1);
    }
}