package com.pedrohk;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    @Test
    void testExample1() {
        Solution sol = new Solution();
        int[] nums = {1, 1, 1, 2, 2, 3};
        int expectedK = 5;
        int[] expectedNums = {1, 1, 2, 2, 3};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testExample2() {
        Solution sol = new Solution();
        int[] nums = {0, 0, 1, 1, 1, 1, 2, 3, 3};
        int expectedK = 7;
        int[] expectedNums = {0, 0, 1, 1, 2, 3, 3};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testEmptyArray() {
        Solution sol = new Solution();
        int[] nums = {};
        int expectedK = 0;
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
    }

    @Test
    void testSingleElementArray() {
        Solution sol = new Solution();
        int[] nums = {1};
        int expectedK = 1;
        int[] expectedNums = {1};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testTwoElementArray() {
        Solution sol = new Solution();
        int[] nums = {1, 1};
        int expectedK = 2;
        int[] expectedNums = {1, 1};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testNoDuplicates() {
        Solution sol = new Solution();
        int[] nums = {1, 2, 3, 4, 5};
        int expectedK = 5;
        int[] expectedNums = {1, 2, 3, 4, 5};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testAllSameElements() {
        Solution sol = new Solution();
        int[] nums = {7, 7, 7, 7, 7, 7};
        int expectedK = 2;
        int[] expectedNums = {7, 7};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void testMixedDuplicates() {
        Solution sol = new Solution();
        int[] nums = {1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5};
        int expectedK = 9;
        int[] expectedNums = {1, 1, 2, 2, 3, 3, 4, 4, 5};
        int actualK = sol.removeDuplicates(nums);
        assertEquals(expectedK, actualK);
        for (int i = 0; i < expectedK; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }
}
