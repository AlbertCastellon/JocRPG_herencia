public class Elf extends Personatge {

  public Elf(String name, int age, double str, double dex, double con, double inte, double wis,
      double luck) {
    super(name, age, str, (dex + 2), con, (inte + 2), wis, luck);
  }

  @Override
  public void regenerateMp() {
    super.setMp(super.getMp() + super.getWis() * 3);
    if (super.getMp() > super.getInte() * 30) {
      super.setMp(super.getInte() * 30);
    }
  }

  public void racialSkill() {

  }
}
