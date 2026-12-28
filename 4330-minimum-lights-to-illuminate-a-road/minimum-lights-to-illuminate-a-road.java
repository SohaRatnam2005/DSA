class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Record coverage intervals of existing bulbs using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Build a boolean array showing which positions are already visible
        boolean[] isVisible = new boolean[n];
        int activeLights = 0;
        for (int i = 0; i < n; i++) {
            activeLights += diff[i];
            if (activeLights > 0) {
                isVisible[i] = true;
            }
        }

        // 3. Greedily place new bulbs (each covers 3 spots: j-1, j, j+1)
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (isVisible[i]) {
                i++;
            } else {
                // Place a bulb at i + 1 to cover i, i + 1, and i + 2
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;

    }
}