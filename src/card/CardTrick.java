/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;
import java.util.Random;
import java.util.Scanner;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 * @modifier John Michael Lagumbay - Student# 991821016
 */
public class CardTrick {
    
    public static void main(String[] args)
    {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);
        
        Card[] magicHand = new Card[7];
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();
            //c.setValue(insert call to random number generator here)
            c.setValue(rand.nextInt(13) + 1);
            //c.setSuit(Card.SUITS[insert call to random number between 0-3 here])
            c.setSuit(Card.SUITS[rand.nextInt(4)]);
            magicHand[i] = c; 
            System.out.print(magicHand[i].getSuit() + " " + magicHand[i].getValue());
            System.out.println();
        }
        System.out.println();
        
        //insert code to ask the user for Card value and suit, create their card
        /*Card userCard = new Card();
        System.out.print("Enter Card Value from 1 - 13:  ");
        int userValue = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter Card Suit 0 - 3 (0=Hearts, 1=Diamonds, 2=Spades, 3=Clubs):  ");
        int userSuitIndex = scanner.nextInt();
        
        userCard.setValue(userValue);
        userCard.setSuit(Card.SUITS[userSuitIndex]);
        
        System.out.print(userCard.getSuit() + " " + userCard.getValue()); //print userCard
        System.out.println();*/

        // add one luckcard hard code 2,clubs
        Card luckyCard = new Card();
        int userValue = 2;
        int userSuitIndex = 3;
        
        luckyCard.setValue(userValue);
        luckyCard.setSuit(Card.SUITS[userSuitIndex]);
        System.out.print(luckyCard.getSuit() + " " + luckyCard.getValue());

        // and search magicHand here
        boolean isSameCard = false;
        for (int i = 0; i < 7; i++) {
            if (magicHand[i].getValue() == luckyCard.getValue() && 
                magicHand[i].getSuit().equalsIgnoreCase(luckyCard.getSuit())) {
                isSameCard = true;
                break;
            }
        }

        //Then report the result here
        if (isSameCard) {
            System.out.println("\nCongratulations! Your card is in the magic hand!");
        } else {
            System.out.println("\nSorry, your card is not in the magic hand.");
        }
        
        scanner.close();
        
        
    }
    
}
