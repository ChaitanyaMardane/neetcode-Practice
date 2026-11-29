class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        Set<ArrayList<Integer>>  ans = new HashSet<>();
        helper(0, arr, new ArrayList<>(), ans);

        List<List<Integer>> res = new ArrayList<>();
        for( ArrayList<Integer> s : ans ){
            System.out.println(s);
            res.add(new ArrayList<>(s));
        }
        return res;
        
        
    }
    public void helper(int i , int[] arr , ArrayList<Integer> set , Set<ArrayList<Integer>>  ans){
        if(i==arr.length){
            ArrayList<Integer> temp = new ArrayList<>(set);
            Collections.sort(temp);
            ans.add(new ArrayList<>(temp));
            return;
        }
        set.add(arr[i]);
        helper(i+1, arr , set, ans);
        set.removeLast();
        helper(i+1,arr,set, ans);
    }
}
