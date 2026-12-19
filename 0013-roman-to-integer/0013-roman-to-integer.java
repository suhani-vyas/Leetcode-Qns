class Solution {
    public int getValue(char c){
        switch (c){
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D' : return 500;
            case 'M' : return 1000;
        }
        return 0;
    }
    public int romanToInt(String s) {
    int ans=0;
    for(int i=0;i<s.length();i++){
    //we get value of the curretn character
    int curr= getValue(s.charAt(i));
    //now we check if there is a char after it
    if(s.length()>i+1){
    int next= getValue(s.charAt(i+1));
    if(next>curr){
    ans=ans-curr;
    } else{
    ans=ans+curr;
    }
    }  //if its last char just add it
     else{
      ans=ans+curr;
    } 
     }
        return ans;
    }
}