import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

class L2024112775_3_Test {

    @Test
    void testExample1() {
        int[] nums = {1, 2, 3};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertValidDivisibleSubset(nums, result, 2);
    }

    @Test
    void testCompleteChain() {
        int[] nums = {1, 2, 4, 8};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertEquals(List.of(1, 2, 4, 8), result);
    }

    @Test
    void testUnsortedInput() {
        int[] nums = {8, 1, 4, 2};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertEquals(List.of(1, 2, 4, 8), result);
    }

    @Test
    void testSingleElementBoundary() {
        int[] nums = {7};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertEquals(List.of(7), result);
    }

    @Test
    void testNoDivisiblePair() {
        int[] nums = {2, 3, 5, 7};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertValidDivisibleSubset(nums, result, 1);
    }

    @Test
    void testLargeValues() {
        int[] nums = {1000000000, 500000000, 250000000};
        List<Integer> result = new Solution3().largestDivisibleSubset(nums);

        assertEquals(List.of(250000000, 500000000, 1000000000), result);
    }

    private void assertValidDivisibleSubset(
            int[] nums,
            List<Integer> result,
            int expectedSize) {

        assertEquals(expectedSize, result.size());
        assertEquals(result.size(), new HashSet<>(result).size());

        Set<Integer> allowed = new HashSet<>();
        for (int value : nums) {
            allowed.add(value);
        }
        assertTrue(allowed.containsAll(result));

        for (int i = 0; i < result.size(); i++) {
            for (int j = i + 1; j < result.size(); j++) {
                int a = result.get(i);
                int b = result.get(j);
                assertTrue(
                        a % b == 0 || b % a == 0,
                        "Elements " + a + " and " + b + " are not divisible");
            }
        }
    }
}
