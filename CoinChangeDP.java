import java.util.*;

public class CoinChangeDP {

    /** Returns minimum coins to make amount using coins. -1 if impossible. */
    static int minCoins(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);   // sentinel = impossible
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int c : coins) {
                // TODO 1 completed
                if (c <= i && dp[i - c] != amount + 1) {
                    dp[i] = Math.min(dp[i], dp[i - c] + 1);
                }
            }
        }

        return (dp[amount] == amount + 1) ? -1 : dp[amount];
    }

    /** Returns list of coins used to make amount optimally, or empty if impossible. */
    static List<Integer> coinsUsed(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        int[] choice = new int[amount + 1];

        Arrays.fill(dp, amount + 1);
        Arrays.fill(choice, -1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int c : coins) {
                if (c <= i && dp[i - c] + 1 < dp[i]) {
                    dp[i] = dp[i - c] + 1;
                    choice[i] = c;
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        if (dp[amount] == amount + 1) {
            return result;
        }

        // TODO 2 completed: back-trace using choice[]
        while (amount > 0) {
            int coin = choice[amount];
            result.add(coin);
            amount -= coin;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5, 10, 20};
        int amount = 43;

        int minCoinCount = minCoins(coins, amount);
        List<Integer> usedCoins = coinsUsed(coins, amount);

        System.out.println("Coin Change using Dynamic Programming");
        System.out.println("-------------------------------------");
        System.out.println("Coins: " + Arrays.toString(coins));
        System.out.println("Amount: ₹" + amount);

        System.out.println("\nMinimum Coin Count: " + minCoinCount);
        System.out.println("Coins Used: " + usedCoins);

        System.out.println("\nDP Table from 0 to 43:");
        for (int i = 0; i <= amount; i++) {
            System.out.println("dp[" + i + "] = " + minCoins(coins, i));
        }

        System.out.println("\nTime Complexity:");
        System.out.println("O(n × k), where n = amount and k = number of denominations");

        System.out.println("\nSpace Complexity:");
        System.out.println("O(n)");

        System.out.println("\nOperation Count for amount = 10000, k = 5:");
        System.out.println("10000 × 5 = 50000 operations");
    }
}