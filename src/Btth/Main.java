package Btth;

public class Main {
    public static void main(String[] args) {

        Warrior warrior = new Warrior("Yasuo", 500, 50, 20);
        Mage mage = new Mage("Veigar", 300, 40, 200);

        GameCharacter goblin = new GameCharacter("Goblin", 100, 10) {
            @Override
            public void attack(GameCharacter target) {
                System.out.println("Goblin cắn trộm " + target.getName());
                target.takeDamage(10);
            }
        };

        warrior.attack(goblin);
        mage.useUltimate(warrior);
        goblin.attack(mage);

        System.out.println("\nTổng nhân vật: " + GameCharacter.getCount());
    }
}