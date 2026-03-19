public class Orc extends Personatge {

  public Orc(String name, int age, double str, double dex, double con, double inte, double wis,
      double luck) {
    super(name, age, (str + 3), dex, (con + 1), inte, wis, luck);
  }

  @Override
  public void equipWeapon(int index) {
    if (super.getWeaponList().get(index).isMagic()) {
      System.out.println("Els orcs no pot equipar armes màgiques.");
    } else {
      super.equipWeapon(index);
      System.out.println("Arma equipada correctament.");
    }

  }

  @Override
  public double attack() {
    double damage = 0;
    damage = super.getStr() * (1 + super.getWeapon().getPower()) / 100;
    return damage * 1.1;
  }

  public void racialSkill() {

  }
}
