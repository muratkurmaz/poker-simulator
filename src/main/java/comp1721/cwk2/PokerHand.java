package comp1721.cwk2;

// Implement PokerHand class here

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
/**
 * Representation of a poker hand.
 *
 * @author Murat Kurmaz
 */
public class PokerHand{
    private ArrayList<Card> hand;
    /**
     * size variable final static
     */
    public final static int FULL_SIZE = 5;

    /**
     * Constructor
     *
     * @author Murat Kurmaz
     */
    public PokerHand() {
        hand = new ArrayList<>();
    }

    /**
     * Constructor
     *
     * @author Murat Kurmaz
     * @param cards cards to create hand
     */
    public PokerHand(String cards) {
        hand = new ArrayList<>();
        for(String card: cards.split(" ")){
            Card c = new Card(card);
            if (contains(c)){
                throw new CardException("");
            }
            hand.add(new Card(card));
        }
        if (hand.size() > FULL_SIZE){
            throw new CardException("");
        }
    }
    /**
     * Add card
     *
     * @author Murat Kurmaz
     * @param c card
     */
    public void add(Card c){
        if (contains(c)){
            throw new CardException("");
        }
        hand.add(c);
        if (hand.size() > FULL_SIZE){
            throw new CardException("");
        }
    }
    /**
     * Contains method
     *
     * @author Murat Kurmaz
     * @return boolean
     * @param c card
     */
    public boolean contains(Card c){
        for(Card card: hand){
            if(card.getRank() == c.getRank() && card.getSuit() == c.getSuit()){
                return true;
            }
        }
        return false;
    }
    /**
     * ToString method
     *
     * @author Murat Kurmaz
     * @return String
     */
    @Override
    public String toString() {
        return hand.stream().map(Object::toString)
                .collect(Collectors.joining(" "));
    }
    /**
     * Returns size
     *
     * @author Murat Kurmaz
     * @return int
     */
    public int size(){
        return hand.size();
    }

    /**
     * Discard method
     *
     * @author Murat Kurmaz
     */
    public void discard(){
        if (size() == 0){
            throw new CardException("Empty hand");
        }
        hand = new ArrayList<>();
    }
    /**
     * DiscardTo method
     *
     * @author Murat Kurmaz
     * @param deck deck to discard
     */
    public void discardTo(Deck deck){
        if (size() == 0){
            throw new CardException("Empty hand");
        }
        deck.cards.addAll(hand);
        this.discard();
    }

    /**
     * sort method
     *
     * @author Murat Kurmaz
     */
    private void sort(){
        Collections.sort(hand);
    }

    /**
     * Checks if hand pair
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isPair(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        if (isTwoPairs() || isThreeOfAKind() || isFourOfAKind()){
            return false;
        }
        int numberOfSameCard = 0;
        for(int i = 0; i < hand.size()-1; i++){
            for (int j = i + 1; j < hand.size(); j++){
                if (hand.get(i).getRank().getSymbol() == hand.get(j).getRank().getSymbol()){
                    numberOfSameCard++;
                }
            }
        }
        return numberOfSameCard == 1;
    }
    /**
     * Checks if hand two pair
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isTwoPairs(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        if(isThreeOfAKind() || isFourOfAKind() || isFullHouse()){
            return false;
        }
        int numberOfPair = 0;
        for(int i = 0; i < hand.size()-1; i++){
            for (int j = i + 1; j < hand.size(); j++){
                if (hand.get(i).getRank().getSymbol() == hand.get(j).getRank().getSymbol()){
                    if(numberOfPair == 0){
                        numberOfPair++;
                        i++;
                    }else{
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Checks if hand three of a kind
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isThreeOfAKind(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        if (isFourOfAKind()){
            return false;
        }
        if(isFullHouse()){
            return false;
        }
        for(int i = 0; i < 3; i++){
            if (hand.get(i).getRank().getSymbol() == hand.get(i+1).getRank().getSymbol()
                    && hand.get(i+1).getRank().getSymbol() == hand.get(i+2).getRank().getSymbol()){
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if hand four of a kind
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isFourOfAKind(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        for(int i = 0; i < 2; i++) {
            if (hand.get(i).getRank().getSymbol() == hand.get(i + 1).getRank().getSymbol()
                    && hand.get(i + 1).getRank().getSymbol() == hand.get(i + 2).getRank().getSymbol()
                    && hand.get(i + 2).getRank().getSymbol() == hand.get(i + 3).getRank().getSymbol()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if hand full house
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isFullHouse(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        if (hand.get(0).getRank().getSymbol() == hand.get(1).getRank().getSymbol()
                && hand.get(1).getRank().getSymbol() == hand.get(2).getRank().getSymbol()
                && hand.get(3).getRank().getSymbol() == hand.get(4).getRank().getSymbol()){
            return true;
        }else
            return hand.get(0).getRank().getSymbol() == hand.get(1).getRank().getSymbol()
                && hand.get(2).getRank().getSymbol() == hand.get(3).getRank().getSymbol()
                && hand.get(3).getRank().getSymbol() == hand.get(4).getRank().getSymbol();

    }

    /**
     * Checks if hand flush
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isFlush(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        for(int i = 0; i < hand.size() - 1; i++) {
            if (hand.get(i).getSuit().getSymbol() != hand.get(i+1).getSuit().getSymbol()){
                return false;
            }
        }
        return true;
    }


    /**
     * Checks if hand straight
     *
     * @author Murat Kurmaz
     * @return boolean
     */
    public boolean isStraight(){
        sort();
        if (hand.size() < 5){
            return false;
        }
        if (isPair() || isTwoPairs() || isFourOfAKind() || isThreeOfAKind() || isFullHouse()){
            return false;
        }

        if (hand.get(0).getRank().getSymbol() == 'A'
                && hand.get(1).getRank().getSymbol() == 'T'
                && hand.get(2).getRank().getSymbol() == 'J'
                && hand.get(3).getRank().getSymbol() == 'Q'
                && hand.get(4).getRank().getSymbol() == 'K'){
            return true;
        }
        if (hand.get(0).getRank().getSymbol() == 'A'){
            int flag = 1;
            for(int i = 1; i < hand.size(); i++) {
                if (Character.getNumericValue(hand.get(i).getRank().getSymbol()) == 1 + i){
                    flag++;
                }
            }
            return flag == 5;
        }else {
            int flag = 1;
            int firstNumber = Character.getNumericValue(hand.get(0).getRank().getSymbol());
            for(int i = 1; i < hand.size(); i++) {
                if (Character.getNumericValue(hand.get(i).getRank().getSymbol()) == firstNumber + i){
                    flag++;
                }
            }

            return flag == 5;
        }
    }
}
