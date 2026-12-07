import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

/**
 * @author Carter Jorgensen
 * Date: 12 / 07 / 2026
 * Purpose: A new main class to handle code for lab 12
 */
public class Main {
    public static void main(String[] args) {
        //How I'll read user input
        Scanner input = new Scanner(System.in);

        while (true) {
            //Prompts user for new input
            System.out.println("Please Select One of the following; 1) Run Test Routine, 2) Quit ");
            int inputNum = input.nextInt(); //Stores input

            //Checks if the user wants to run the test (all the magic gonna happen here)
            if (inputNum == 1) {
                int n = 1000; // The amount of numbers to be generated

                //BST and TreeMap objects coming right up (plus an arraylist)
                BinaryTree<Integer> myBST = new BinaryTree<>();
                TreeMap<Integer,Integer> myTreeMap = new TreeMap<>();
                ArrayList<Integer> myArrayList = new ArrayList<>(n); //Not sure why we need this, might just be a typo but i'll keep it in

                //Insertion time
                for (int i = 1; i <= n; i++) {
                    Integer randNum = ((int) (Math.random() *  100) + 1); //generates a random number to be inserted

                    //Inserting the values
                    myBST.insertNode(randNum);
                    myTreeMap.put(i, randNum);
                    myArrayList.add(randNum);
                }

                //Searching time
                System.out.print("Type a value from 1 to 100 to find: ");
                int numToFind = input.nextInt();

                //Checks to make sure a valid integer is being searched for
                if (numToFind >= 1 && numToFind <= 100) {
                    //Create timing objects for BST======================================
                    long BSTStartTime = System.nanoTime();

                    //Finding the value
                    myBST.findNode(numToFind);

                    long BSTEndTime = System.nanoTime();
                    long BSTTotalTime = (BSTEndTime - BSTStartTime) / 1000000; //measures in milliseconds
                    //===================================================================


                    //Create timing objects for Tree Map=================================
                    long TreeMapStartTime = System.nanoTime();

                    //Finding the value
                    myTreeMap.get(numToFind);

                    long TreeMapEndTime = System.nanoTime();
                    long TreeMapTotalTime = (TreeMapEndTime - TreeMapStartTime) / 1000000; //measures in milliseconds
                    //===================================================================

                    //Print out the total Times
                    System.out.println("Total Time for BST with " + n + " nodes: " + BSTTotalTime);

                    System.out.println("Total Time for TreeMap with " + n + " nodes: " + TreeMapTotalTime);

                }
                else { //Notifies user of error
                    System.out.println("ERROR: Invalid Number");
                }

            }
            else if (inputNum == 2) { //Checks if the user wants to quit the program
                System.out.println("Goodbye");
                break; //Breaks the loop
            }
            else { //The user entered an invalid number/string
                System.out.println("ERROR: Please enter a valid choice (i.e 1 or 2)");
            }
        }

    }

}
