class Solution {
    public boolean divisorGame(int n) {
        for(int i=1; i<n; i++){
            if(n%i==0 && n%2==0){
              n=  n-i;
              return true;
            }
            
        }
        return false;
        
    }
}
