class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result=new ArrayList<>();
        backtrack(result,n,0,0,"");
        return result;      
    }

    private void backtrack(List<String> result,int n,int open,int close,String s)
    {
        if(open<n){
            backtrack(result,n,open+1,close,s+"(");
        }
        if(close<open){
            backtrack(result,n,open,close+1,s+")");
        }

        if(s.length()==2*n){
            result.add(s);
            return;
        }
    }

}