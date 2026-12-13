class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs) {
            sb.append(s.length())
              .append('?')
              .append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int q = str.indexOf('?', i);                   // end of the length
            int len = Integer.parseInt(str.substring(i, q)); // no '!' to skip
            int start = q + 1;
            int end = start + len;

            list.add(str.substring(start, end));
            i = end;                                       // next length
        }

        return list;
    }
}