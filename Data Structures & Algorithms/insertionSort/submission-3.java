// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        List<List<Pair>> result = new ArrayList<>();
        
        if (pairs.size() > 0) {
            for (int i = 1; i < pairs.size(); i++) {
                result.add(new ArrayList<>(pairs));
                sortSinglePair(pairs, i);
            }
            
            result.add(new ArrayList<>(pairs));
        }
        return result;
    }

    private void sortSinglePair(List<Pair> pairs, int index) {

        for (int i = index - 1; i >= 0; i--) {
            // if current elm is less than prev elm, switch them
            if (pairs.get(i + 1).key < pairs.get(i).key) {
                Pair temp = pairs.get(i);
                pairs.set(i, pairs.get(i + 1));
                pairs.set(i + 1, temp);
            } else {
                return;
            }
        }
    }
}

// ISSUE: because pairs had changed, whenever I added pairs and then continued to alter it, it altered the arrays that were in my result array, making them all copies of eachother.
