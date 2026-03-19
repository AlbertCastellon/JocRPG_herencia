public class Dwarf extends Personatge {

  public Dwarf(String name, int age, double str, double dex, double con, double inte, double wis,
      double luck) {
    super(name, age, str, (dex - 1), (con + 4), inte, wis, luck);
  }

  @Override
  public void regenerateHp() {
    super.setHp(super.getHp() + super.getCon() * 4);
    if (super.getHp() > super.getCon() * 50) {
      super.setHp(super.getCon() * 50);
    }
  }

  public void racialSkill() {

  }
}
