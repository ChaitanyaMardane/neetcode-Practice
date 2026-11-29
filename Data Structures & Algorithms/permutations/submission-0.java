class Solution {
    public List<List<Integer>> permute(int[] arr) {
        int n = arr.length;
        boolean[] vis = new boolean[n];
        List<List<Integer>> ans = new ArrayList<>();
        // for( int i = 0 ; i < n ;i++){
            helper(arr,vis , new ArrayList<>(),ans);
        // }
        return ans;
    }

    public void helper( int[] arr , boolean[] vis , ArrayList<Integer> ls , List<List<Integer>> ans){
      if(ls.size()== arr.length){
        ans.add(new ArrayList<>(ls));
        return;
      }
        for( int i = 0 ; i < arr.length; i++){
            if(!vis[i]){
                vis[i]=true;
                ls.add(arr[i]);
                helper(arr,vis ,ls ,ans);
                ls.removeLast();
                vis[i]= false;
            }
        }
        
    }
    
}
