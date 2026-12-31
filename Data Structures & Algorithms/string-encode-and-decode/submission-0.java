class Solution {
    // two pointer method


    public String encode(List<String> strs) {
        //let's build a string builder variable to hole our encoded string
        StringBuilder encodedString = new StringBuilder();
        for(String str:strs){
            encodedString.append(str.length()).append("#").append(str);
        }

        return encodedString.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedmessage = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#') j++ ;
            int length = Integer.valueOf(str.substring(i, j));
            i = j+1+length;
            decodedmessage.add(str.substring(j+1,i));

        }
        return decodedmessage;
    }
}
