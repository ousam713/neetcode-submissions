class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append('?');
            sb.append(s.length());
            sb.append('#');
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        int i=0, j=0;

        while(i<str.length() && j<str.length()){
            if(str.charAt(i) == '?'){
                i=++j;
                while(j<str.length() && str.charAt(j) != '#') j++;
                
                int len = Integer.parseInt(str.substring(i,j));
                
                i=j+1;
                j = i + len;

                list.add(str.substring(i,j));
                i=j;
            }else{
                i++;
            }
            
        }
        return list;
    }
}