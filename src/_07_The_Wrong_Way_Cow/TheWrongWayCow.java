/*
 * https://www.codewars.com/kata/the-wrong-way-cow
 * 
 * Task
 * Given a field of cows find which one is the Wrong-Way Cow and return her
 * position.
 * 
 * Notes:
 * 
 * There are always at least 3 cows in a herd
 * There is only 1 Wrong-Way Cow!
 * Fields are rectangular
 * The cow position is zero-based [col,row] of her head (i.e. the letter c)
 * Examples
 * Ex1
 * 
 * cow.cow.cow.cow.cow
 * cow.cow.cow.cow.cow
 * cow.woc.cow.cow.cow
 * cow.cow.cow.cow.cow
 * Answer: [6,2]
 * 
 * Ex2
 * 
 * c..........
 * o...c......
 * w...o.c....
 * ....w.o....
 * ......w.cow
 * Answer: [8,4]
 * 
 * Notes
 * The test cases will NOT test any situations where there are "imaginary" cows,
 * so your solution does not need to worry about such things!
 * 
 * To explain - Yes, I recognize that there are certain configurations where an
 * "imaginary" cow may appear that in fact is just made of three other "real" cows.
 * 
 * In the following field you can see there are 4 real cows (3 are facing south and
 * 1 is facing north). There are also 2 imaginary cows (facing east and west).
 * 
 * ...w...
 * ..cow..
 * .woco..
 * .ow.c..
 * .c.....
*/

package _07_The_Wrong_Way_Cow;

public class TheWrongWayCow {

    public static int[] findWrongWayCow(final char[][] field) {
        // Fill in the code to return the [col, row] coordinate position of the
        // head (letter 'c') of the wrong way cow!
        int [][] dirs = { {1,0} , {-1,0}, {0,1}, {0, -1}};
        int[] counts = new int[4];
        int [][] positions = new int [4][];
        
        for (int row = 0; row < field.length; row++) {
        	for(int col = 0; col < field[row].length; col++) { 
        		if(field[row][col] !='c') continue;
        		
        		for(int i = 0; i < 4; i++) {
        			int r1 = row + dirs[i][1], c1 = col + dirs[i][0];
        			int r2 = row + 2 * dirs[i][1], c2 = col + 2 * dirs[i][0];
        			
        			if(r2 >= 0 && r2 < field.length && r1 >= 0 && r1 < field.length && c1 >= 0 && c1 < field[r1].length && c2 >= 0 && c2 < field[r2].length&& field[r1][c1] == 'o' && field[r2][c2] == 'w'){ {
        				counts[i]++; 
        				positions[i] = new int[] {col, row};
        			}
        				
        			}
        		}
        	}
        }
        //for(int i = 0; i < counts.length; i++) {
        	//System.out.println(counts[i]);
        //}
        
        for(int i = 0; i <4; i++) {
        	if(counts[i]==1) {
        		return positions[i];
        	}
        }
        return null;
    }
}
