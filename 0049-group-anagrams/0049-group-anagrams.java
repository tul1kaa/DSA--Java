/*class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList<>();
        boolean[] visited = new boolean[strs.length];

        for (int i = 0; i < strs.length; i++) {

            if (visited[i] == false) {

                int[] arr1 = new int[26];
                boolean ana = true;

                ArrayList<String> group = new ArrayList<>();

                // Calculate frequency of strs[i]
                for (int j = 0; j < strs[i].length(); j++) {
                    arr1[strs[i].charAt(j) - 'a']++;
                }

                group.add(strs[i]);
                visited[i] = true;

                // Compare with remaining strings
                for (int k = i + 1; k < strs.length; k++) {

                    if (visited[k] == false) {

                        ana = true;

                        if (strs[i].length() != strs[k].length()) {
                            continue;
                        }

                        int[] arr2 = arr1.clone();

                        for (int j = 0; j < strs[k].length(); j++) {
                            arr2[strs[k].charAt(j) - 'a']--;
                        }

                        for (int l = 0; l < 26; l++) {
                            if (arr2[l] != 0) {
                                ana = false;
                                break;
                            }
                        }

                        if (ana) {
                            group.add(strs[k]);
                            visited[k] = true;
                        }
                    }
                }

                result.add(group);
            }
        }

        return result;
    }
}*/

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> hm = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            int[] arr = new int[26];

            // Calculate character frequencies
            for (int j = 0; j < strs[i].length(); j++) {
                arr[strs[i].charAt(j) - 'a']++;
            }

            // Convert frequency array into a String key
            StringBuilder sb = new StringBuilder();

            for (int p = 0; p < arr.length; p++) {
                sb.append(arr[p]);
                sb.append("#");
            }

            String freq = sb.toString();

            // Group anagrams using the frequency key
            if (hm.containsKey(freq)) {
                hm.get(freq).add(strs[i]);
            } 
            else {
                ArrayList<String> group = new ArrayList<>();
                group.add(strs[i]);
                hm.put(freq, group);
            }
        }

        return new ArrayList<>(hm.values());
    }
}