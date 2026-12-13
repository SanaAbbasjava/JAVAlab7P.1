/**
 * This class contains methods to process an integer array.
 *
 * @author Sana Abbas
 * @version 21.0.6
 * @since 12/12/2026
 * 
 * 
 */

//
//notes
//ArrayMethods
//- myArray: int [ ] (initialized to {7, 8, 8, 3, 4, 9, 8, 7})
//Lab 7 PART 1 - Methods
//+ count (): int (1pt)
//+ sum (): int (1pt)
//+ average (): double (1pt)
//+findMax (): int (3pts)
//+findIndexOfMax (): int (3pts)
//+print(int [ ] a): void //provided below
//

public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * this method counts how many numbers are stored 
     * inside the original array as it goes through
     * each number increasing the counter by 1 until
     * it reaches the end of the array
     * 
     * @return the total number of elements in the array
     * 
     */

    public int count()
    {

        int counter = 0;
        for (int number : myArray)
        {
            counter++;
        }

        return counter;
    }

    /**
     * this method adds all the numbers stored in the
     * original array going through each number adding
     * it to the total variable
     * @return the total sum of all the numbers in the array
     * 
     * 
     */

    public int sum()
    {

        int total = 0;
        for (int number : myArray)
        {
            total += number;
        }

        return total;
    }

    /**
     * this method uses sum() getting the total and
     * count() getting the number of elements as it divides
     * and double ensures decimal values can be used
     * 
     * @return the average of the values within the array
     */
    public double average()
    {

        return (double) sum() / count();
    }

    /**
     * this method serches for the largest number
     * in the array comparing each element within the 
     * array finding the max value
     * 
     * @return the largest number from the array
     * 
     */

    public int findMax()
    {

        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > max)
            {
                max = myArray[i];
            }
        }

        return max;
    }

    /**
     * this method serches through the original array
     * finding the index of the largest number and uses
     * this max value updating its index 
     * 
     * @return the index of the largest number in the array
     */

    public int findIndexOfMax()
    {

        int max = myArray[0];
        int indexOfMax = 0;

        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > max)
            {
                max = myArray[i];
                indexOfMax = i;
            }
        }

        return indexOfMax;
    }

    /**
     * this method prints the numbers in a specific format
     * adding curly brackets, commass, spaces, and the numbers
     * 
     * @param inArray the array that will be printed
     * 
     * 
     */

    public void print(int[] inArray)
    {
        System.out.print("{");


        for (int i = 0; i < inArray.length; i++)
        {
            System.out.print(inArray[i]);

            if (i < inArray.length - 1)
            {
                System.out.print(", ");
            }
        }

        System.out.println("}");
    }
}
