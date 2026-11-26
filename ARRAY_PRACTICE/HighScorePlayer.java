
public class HighScorePlayer {

    static int highScorePlayer(int[] player1, int[] player2, int[] player3) {

        // Check whether any array is null
        if (player1 == null || player2 == null || player3 == null) {
            return -1;
        }

        // Check whether all arrays have the same length
        if (player1.length != player2.length ||
            player2.length != player3.length) {
            return -1;
        }

        int sumOfScoreOfPlayer1 = 0;
        int sumOfScoreOfPlayer2 = 0;
        int sumOfScoreOfPlayer3 = 0;

        // Calculate the total score of all three players
        for (int i = 0; i < player1.length; i++) {

            sumOfScoreOfPlayer1 += player1[i];
            sumOfScoreOfPlayer2 += player2[i];
            sumOfScoreOfPlayer3 += player3[i];
        }

        // Find which player has the highest total
        if (sumOfScoreOfPlayer1 >= sumOfScoreOfPlayer2 &&
            sumOfScoreOfPlayer1 >= sumOfScoreOfPlayer3) {

            return 1;
        } else if (sumOfScoreOfPlayer2 >= sumOfScoreOfPlayer1 &&
                   sumOfScoreOfPlayer2 >= sumOfScoreOfPlayer3) {

            return 2;
        } else {
            return 3;
        }
    }

    public static void main(String[] args) {

        int[] player1 = {30, 45, 20};
        int[] player2 = {50, 10, 40};
        int[] player3 = {25, 35, 30};

        System.out.println(highScorePlayer(player1, player2, player3));
    }
}
