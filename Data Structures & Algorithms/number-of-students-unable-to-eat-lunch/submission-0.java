class Solution {
    // students   ->  [1,1,1,0,0,1]
    // sandwiches ->  [1,0,0,0,1,1]
    public int countStudents(int[] students, int[] sandwiches) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 0);
        map.put(0, 0);
        // Fill in the map with 1's and 0's count of students.
        for (int student : students)
            map.put(student, map.get(student) + 1);

        for(int sandwich : sandwiches) {
            if(map.get(sandwich) == 0) 
                break;
            map.put(sandwich, map.get(sandwich) - 1);
        }
        return map.get(1) + map.get(0);
    }
}