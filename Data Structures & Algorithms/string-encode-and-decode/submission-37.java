class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        
        for(String str:strs){
            sb.append("?");
            int len = str.length();
            sb.append(len);
            sb.append("#");
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        int i = 0, j=0;
        List<String> list = new ArrayList<>();

        while(i<str.length() && j<str.length()){
            if(str.charAt(i) == '?'){
                j = ++i;
                while(j<str.length() && str.charAt(j) != '#'){
                    j++;
                }
                
                String lenStr = str.substring(i, j);
                i = j+1;
                j = i+ Integer.parseInt(lenStr);
                list.add(str.substring(i,j));
                i = j;      // jump to the next '?'
            } else {
                i++;        // only advance by 1 if no header here
            }
        }

        return list;
    }
}