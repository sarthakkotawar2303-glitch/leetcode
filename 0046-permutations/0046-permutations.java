class Solution {

    List<List<Integer>> result = new ArrayList<>();
    Boolean[] visited;

    public void permute(int[] nums, ArrayList<Integer> arr) {

        if (arr.size() == nums.length) {
             result.add(new ArrayList(arr));
        }

        for (int i = 0; i < nums.length; i++) {

            if(visited[i]) continue;

            visited[i] = true;
            arr.add(nums[i]);


            permute(nums,arr);

            arr.remove(arr.size() - 1);
            visited[i] = false;
        }

    }

    public List<List<Integer>> permute(int[] nums) {

        visited = new Boolean[nums.length];

        Arrays.fill(visited, false);

        permute(nums, new ArrayList<>());

        return result;
    }
}