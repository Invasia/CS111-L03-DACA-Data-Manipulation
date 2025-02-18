// STUDENT NAME: JANELLE YAMBAO
// DATE: 02-11-2025

public class Main 
{
  public static void main(String[] args) 
	{

		/***** DECLARATION SECTION *****/
		int currentYear, currentMonth, currentDay, currentY, currentM, currentA;
		int currentJDN;

		int birthDay, birthMonth, birthYear, birthY, birthM, birthA;
		int birthdayJDN;

		int jdnDifference;
		int appAge;
		// lines 10-17 were given

		/***** INITIALIZATION SECTION *****/
		currentYear = 2020;
		currentMonth = 2;
		currentDay = 2;

		birthYear = 1918;
		birthMonth = 8;
		birthDay = 26;
		// I referenced lines 20-22 that were already given to write out lines 24-26 on my own

		/***** INPUT SECTION *****/
		// N/A (no input for this lab)
		
		/***** CALCULATION & PROCESSING SECTION *****/
		currentA = (14 - currentMonth ) / 12;
		currentY = currentYear + 4800 - currentA;
		currentM = currentMonth + 12 * currentA - 3;

		currentJDN = currentDay + (153 * currentM + 2) / 5 + 365 * currentY + (currentY / 4) - (currentY / 100) + (currentY / 400) - 32045;

		// lines 33-37 were given

		birthA = (14 - birthMonth ) / 12;
		birthY = birthYear + 4800 - birthA;
		birthM = birthMonth + 12 * birthA - 3;

		birthdayJDN = birthDay + (153 * birthM + 2) / 5 + 365 * birthY + (birthY / 4) - (birthY / 100) + (birthY / 400) - 32045;
		
		jdnDifference = currentJDN - birthdayJDN;
		appAge = jdnDifference / 365; 

		// Told by Nadia: Divide jdnDifference by number of days in a year (365) to solve for appAge
		// Told by ChatGPT: Subtract 1 if birthday hasn't happened yet this year, bc initially my code was "appAge = currentYear - birthYear - 1;"

		/***** OUTPUT SECTION *****/
		System.out.println("Julian Day Number for today's date, 2/2/2020, is " + currentJDN);
		System.out.println();
		System.out.println("Julian Day Number for birthday, 8/26/1918, is " + birthdayJDN);
		System.out.println();
		System.out.println("The difference in days is " + jdnDifference + ", which makes you approximately " + appAge + " years old!");
		 
		 

  }
}