/*
 * Question: Coin Change (Dynamic Programming)
 * Given coin denominations and a target amount, find the minimum
 * number of coins needed to make that amount. Each coin can be used
 * any number of times. Return -1 if the amount cannot be made.
 *
 * Sample Input: coins = [1, 2, 5], amount = 11
 * Sample Output: 3
 * Explanation: 11 = 5 + 5 + 1
 */
import java.util.Arrays;

public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // larger than any possible answer
        dp[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x) {
                    dp[x] = Math.min(dp[x], dp[x - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println(coinChange(coins, amount));
    }
}
