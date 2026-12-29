class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String> > resultMap = new HashMap<>();

        for( String str : strs ){
            int[] ascii = new int[26];
            for( char ch : str.toCharArray() ){
                ascii [ ch - 'a' ]++;
            }
            String key = Arrays.toString(ascii);
            //System.out.println(key);
            resultMap.putIfAbsent( key, new ArrayList<String>() );
            resultMap.get(key).add( str );
        }

        return new ArrayList( resultMap.values() );
    }
}
