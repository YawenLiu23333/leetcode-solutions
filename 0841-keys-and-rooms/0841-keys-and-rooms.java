class Solution {
    Set<Integer> unlocked = new HashSet<>();
    
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        dfs(0, rooms);
        return unlocked.size() == rooms.size();
    }

    public void dfs(int i,List<List<Integer>> rooms){
    // exhaust all rooms the keys found in room i can unlock
        unlocked.add(i);

        for(int j: rooms.get(i)){
            if(!unlocked.contains(j)){
                dfs(j, rooms);
            }
        }
    }
}