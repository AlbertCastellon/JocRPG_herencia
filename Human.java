public class Human extends Personatge {

  public Human(String name, int age, double str, double dex, double con, double inte, double wis,
      double luck) {
    super(name, age, (str + 1), (dex + 1), (con + 1), (inte + 1), (wis + 1), (luck + 1));
  }

  public void racialSkill() {

  }
}
