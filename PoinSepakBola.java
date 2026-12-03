public class PoinSepakBola {
    public static void main(String[] args) {

        /*
         * Menang -> 3
         * Draw -> 1
         * Kalah -> 0
         */

        int score_INA = 4;
        int score_THA = 2;
        int selisih_goal_INA = 10;
        int selisih_goal_THA = 4;

        if (score_INA > score_THA) {
            System.out.println("Indonesia Menang Point + 3");
        } else if (score_INA < score_THA) {
            System.out.println("Indonesia Kalah Point 0");
        } else {
            System.out.println("Indonesia Draw Point +1");
            if (selisih_goal_INA > selisih_goal_THA) {
                System.out.println("INDONESIA KE BABAK FINAL");
            } else if (selisih_goal_INA < selisih_goal_THA) {
                System.out.println("THAILAND KE BABAK FINAL");
            }
        }

    }
}
