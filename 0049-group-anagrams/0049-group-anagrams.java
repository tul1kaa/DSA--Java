class Solution {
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
}