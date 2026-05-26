package comp1721.cwk2;

// Implement Deck class here

import java.util.ArrayList;
import java.util.Collections;
/**
 * Representation of a deck.
 *
 * @author Murat Kurmaz
 */
public class Deck{
    ArrayList<Card> cards = new ArrayList<>();
    /**
     * Constructor for deck
     *
     */
    public Deck() {
        for (Card.Suit s: Card.Suit.values()){
            for (Card.Rank r: Card.Rank.values()){
                cards.add(new Card(r,s));
            }
        }
    }

    /**
     * returns size
     *
     * @author Murat Kurmaz
     * @return int
     */
    public int size(){
        return cards.size();
    }

    /**
     * Method for add card
     *
     * @author Murat Kurmaz
     * @param c Card to add
     */
    public void add(Card c){
        cards.add(c);
    }

    /**
     * checks is empty
     * @return boolean
     */
    public boolean isEmpty(){
        return cards.isEmpty();
    }

    /**
     * Contains method
     *
     * @author Murat Kurmaz
     * @param c card to check contains
     * @return boolean
     */
    public boolean contains(Card c){
        for(Card card: cards){
            if(card.getRank() == c.getRank() && card.getSuit() == c.getSuit()){
                return true;
            }
        }
        return false;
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
        cards = new ArrayList<>();
    }

    /**
     * Deal method
     *
     * @author Murat Kurmaz
     * @return Card
     */
    public Card deal(){
        if (size() == 0){
            throw new CardException("Empty hand");
        }
        Card c = cards.get(0);
        cards.remove(0);
        return c;
    }

    /**
     * Shuffle method
     *
     * @author Murat Kurmaz
     */
    public void shuffle(){
        Collections.shuffle(cards);
    }
}