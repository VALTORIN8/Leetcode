class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map banaya: Sorted word (key) -> Original anagrams ki list (value)
        HashMap<String, List<String>> map = new HashMap<>();
        
        for (String s : strs) {
            // 1. String ko char array mein toda aur sort kiya
            char[] arr = s.toCharArray();
            Arrays.sort(arr); 
            
            // 2. Sorted array se wapas ek String banayi (yeh hamari key hogi)
            String key = new String(arr);
            
            // 3. Check kiya: Agar yeh key pehle se map mein nahi hai...
            if (!map.containsKey(key)) {
                // ...toh is key ke liye ek nayi empty list create karke map mein daal di
                map.put(key, new ArrayList<>());
            }
            
            // 4. Us key ki list nikali aur usme original word 's' add kar diya
            map.get(key).add(s);
        }
        
        // Map ki saari values (lists) ko extract karke return kar diya
        return new ArrayList<>(map.values());
    }
}
