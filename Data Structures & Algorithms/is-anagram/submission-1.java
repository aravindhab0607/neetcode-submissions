class Solution {
    public boolean isAnagram(String s, String t) {
        if( s.length() != t.length() ){
            return false;
        }
        HashMap<Character, Integer> filter = new HashMap<>();
        for( int i = 0; i < s.length(); i++ ){
            Character currChar = s.charAt(i);
            filter.merge(currChar, 1, Integer::sum);
        }
        for( int i = 0; i < t.length(); i++ ){
            Character currChar = t.charAt(i);
            if( ! filter.containsKey( currChar ) ){
                return false;
            }else if( filter.get( currChar ) == 1 ){
                filter.remove( currChar );
            }else {
                Integer currCount = filter.get( currChar );
                filter.put( currChar, (currCount - 1 ) );
            }
        }
        
        return filter.isEmpty() ? true : false;

    }
}
