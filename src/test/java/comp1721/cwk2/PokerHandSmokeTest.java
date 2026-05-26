package comp1721.cwk2;

/**
 * Lightweight smoke tests for the poker-hand classification methods.
 *
 * <p>This intentionally avoids external testing libraries so the repository can
 * be built with only the JDK.</p>
 */
public final class PokerHandSmokeTest {
  private PokerHandSmokeTest() {}

  public static void main(String[] args) {
    require(new PokerHand("AC AD 4H 7S 9D").isPair(), "pair detection failed");
    require(new PokerHand("AC AD 4H 4S 9D").isTwoPairs(), "two-pair detection failed");
    require(new PokerHand("AC AD AH 7S 9D").isThreeOfAKind(), "three-of-a-kind detection failed");
    require(new PokerHand("AC AD AH AS 9D").isFourOfAKind(), "four-of-a-kind detection failed");
    require(new PokerHand("AC AD AH 7S 7D").isFullHouse(), "full-house detection failed");
    require(new PokerHand("AC 4C 7C TC KC").isFlush(), "flush detection failed");
    require(new PokerHand("AC 2D 3H 4S 5C").isStraight(), "straight detection failed");

    System.out.println("All smoke tests passed.");
  }

  private static void require(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}
