class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        // i want to use HashMap
        Map<Character,Integer> map1 = new HashMap<>();
        // i am challenging myself to use a normal loop
        for( int i=0;i<s.length();i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
        }
        for( int i=0;i<t.length();i++){
            map1.put(t.charAt(i),map1.getOrDefault(t.charAt(i),0)-1);
        }
        //check all values in 
        for(int val : map1.values()){
            if(val != 0){
                return false;
            }
        }

     return true;
    }
    

}
