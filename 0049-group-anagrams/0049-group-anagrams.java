class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // encode every string
        // put them in a map: code, list<string>
        // turn these map values in to res list
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for(String str: strs){
            // 1. encode it into a string
            int[] arr = new int[26];
            for(char c: str.toCharArray()){
                arr[c - 'a']++;
            }
            // 1.2 turn arr into a string code
            StringBuilder code = new StringBuilder();
            for(int i = 0; i < arr.length; i++){
                if(arr[i] != 0){
                    code.append((char)(i + 'a')).append(arr[i]);
                }
            }
            // 2. check if the code in the map, if it is, add to the list; otherwise, create key value pair;
            if(map.containsKey(code.toString())){
                map.get(code.toString()).add(str);
            } else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(code.toString(), list);
            }
        }
        // return res from values;
        for(List<String> value: map.values()){
            res.add(value);
        }
        return res;

    }
}