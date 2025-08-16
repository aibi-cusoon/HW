import java.util.Random;

public class Aibike_Usenbaeva_HW_4 {
    public static int bossHealth = 700;
    public static int bossDamage = 50;
    public static String bossDefence;
    public static int[] heroesHealth = {280, 270, 250, 300};
    public static int[] heroesDamage = {20, 15, 10, 0};
    public static String[] heroesAttackType = {"Physical", "Magical", "Kinetic", "Medic"};
    public static int roundNumber;


    public static void main(String[] args) {
        printStatistics();
        while (!isGameOver()) {
            playRound();
        }

    }

    public static boolean isGameOver() {
        if (bossHealth <= 0) {
            System.out.println("Heroes won!!!");
            return true;
        }
        boolean allHeroesDead = true;
        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0) {
                allHeroesDead = false;
                break;
            }
        }
        if (allHeroesDead) {
            System.out.println("Boss won!!!");
            return true;
        }
        return false;

    }

    public static void playRound() {
        roundNumber++;
        chooseBossDefence();
        bossAttack();
        heroesAttack();
        medicsChoice();
        printStatistics();
    }

    public static void chooseBossDefence() {
        Random random = new Random();
        do {
            int randomIndex = random.nextInt(heroesAttackType.length);
            bossDefence = heroesAttackType[randomIndex];
        } while (bossDefence.equals("Medic"));

    }


    public static void medicsChoice() {
        if (heroesHealth[3] > 0) {
            int minHP = Integer.MAX_VALUE;
            int targetIndex = -1;

            for (int i = 0; i < heroesHealth.length; i++) {
                if (i != 3 && heroesHealth[i] > 0 && heroesHealth[i] < 100) {
                    if (heroesHealth[i] < minHP) {
                        minHP = heroesHealth[i];
                        targetIndex = i;
                    }
                }
            }

            if (targetIndex != -1) {
                Random random = new Random();
                int heal = random.nextInt(30)+30;
                heroesHealth[targetIndex] += heal;
                if (heroesHealth[targetIndex] > 100) {
                    heroesHealth[targetIndex] = 100;

                }
                System.out.println("Medical Heal: " + heroesAttackType[targetIndex] + " for " + heal + " HP.");

            }


        }

    }

    public static void heroesAttack() {
        for (int i = 0; i < heroesDamage.length; i++) {
            if (heroesHealth[i] > 0 && bossHealth > 0) {
                int damage = heroesDamage[i];
                if (bossDefence == heroesAttackType[i]) {
                    Random random = new Random();
                    int coef = random.nextInt(9) + 2;
                    damage *= coef;
                    System.out.println("Critical damage: " + damage);
                }
                bossHealth = bossHealth - damage;
                if (bossHealth < 0) {
                    bossHealth = 0;
                }
            }
        }
    }

    public static void bossAttack() {
        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0) {
                heroesHealth[i] = heroesHealth[i] - bossDamage;
                if (heroesHealth[i] < 0) {
                    heroesHealth[i] = 0;
                }
            }
        }

    }

    public static void printStatistics() {
        System.out.println("ROUND" + roundNumber + "---------------------");

        System.out.println("Boss health: " + bossHealth + " damage: " + bossDamage
                + " defence: " + (bossDefence == null ? "No defence" : bossDefence));
        for (int i = 0; i < heroesAttackType.length; i++) {
            System.out.println(heroesAttackType[i]
                    + " health: " + heroesHealth[i]
                    + " damage: " + heroesDamage[i]);
        }
    }
}
