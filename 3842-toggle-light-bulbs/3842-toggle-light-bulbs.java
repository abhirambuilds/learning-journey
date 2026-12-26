class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101]; // Bulbs are numbered 1 to 100; all start OFF (0)

        for (int bulb : bulbs) {
            state[bulb] ^= 1; // Flip between 0 (OFF) and 1 (ON)
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (state[i] == 1) {
                result.add(i); // Already ascending order
            }
        }

        return result;
    }
}