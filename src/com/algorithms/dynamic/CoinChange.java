package com.algorithms.dynamic;

import java.util.Arrays;

/**
 * Implementation of Coin Change problem using dynamic programming.
 * 
 * Find the minimum number of coins needed to make a given amount.
 * 
 * Time Complexity: O(n * amount) where n is number of coin denominations
 * Space Complexity: O(amount)
 * 
 * Applications:
 * - Making change in vending machines
 * - Currency exchange systems
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class CoinChange {
    
    /**
     * Finds minimum number of coins needed to make the amount.
     * 
     * @param coins array of coin denominations
     * @param amount target amount
     * @return minimum number of coins, or -1 if impossible
     */
    public static int minCoins(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        
        return dp[amount] > amount ? -1 : dp[amount];
    }
    
    /**
     * Counts number of ways to make the amount.
     * 
     * @param coins array of coin denominations
     * @param amount target amount
     * @return number of ways to make the amount
     */
    public static int countWays(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        
        return dp[amount];
    }
}
