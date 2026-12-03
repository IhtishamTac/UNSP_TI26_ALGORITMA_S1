public class SkakCatur {
    public static void main(String[] args) {
        String papan[][] = {
                { "*", "*", "*", "*", "*", "*", },
                { "*", "*", "R", "*", "*", "*", },
                { "*", "*", "*", "*", "B", "*", },
                { "*", "*", "*", "*", "*", "*", },
                { "*", "*", "*", "*", "*", "*", },
                { "*", "*", "*", "*", "*", "*", },
                { "*", "*", "*", "*", "*", "*", },
        };

        int barisR = -1, barisB = -1, kolomR = -1, kolomB = -1;

        for (int i = 0; i < papan.length; i++) {
            for (int j = 0; j < papan[i].length; j++) {
                if (papan[i][j].equals("R")) {
                    barisR = i;
                    kolomR = j;
                } else if (papan[i][j].equals("B")) {
                    barisB = i;
                    kolomB = j;
                }
            }
        }

        if (barisR >= 0 && barisB >= 0 && kolomR >= 0 && kolomB >= 0) {
            if (barisB == barisR || kolomB == kolomR) {
                System.out.println("POSISI RAJA: SKAK");
            } else {
                System.out.println("POSISI RAJA: AMAN");
            }
        }else{
            System.out.println("Bidak belum dipasang!");
        }

    }
}
