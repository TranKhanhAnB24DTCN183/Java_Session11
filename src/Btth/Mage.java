package Btth;

public class Mage extends GameCharacter implements ISkill {

    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Pháp sư] " + name + " tấn công " + target.getName());

        if (mana >= 5) {
            target.takeDamage(attackPower);
            mana -= 5;
            System.out.println("Mana còn: " + mana);
        } else {
            int damage = attackPower / 2;
            target.takeDamage(damage);
            System.out.println("Hết mana! Gây " + damage + " sát thương.");
        }
    }

    @Override
    public void useUltimate(GameCharacter target) {
        if (mana >= 50) {
            System.out.println(name + " dùng chiêu 'Hỏa cầu'!");

            mana -= 50;
            int damage = attackPower * 3;
            target.takeDamage(damage);

            System.out.println("Mana còn: " + mana);
        } else {
            System.out.println("Không đủ mana!");
        }
    }
}