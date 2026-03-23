package proj3;
import java.io.*;
/*
 * Nathan Costa
 * 
 * 5/2/25
 * 
 * Project 3
 * 
 * A simple encoding and decoding program utilizing file IO.
 */
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		Scanner cipherKey = null;
		PrintWriter fileOutput = null;
		
		String userInput;
		String encryptionKeyFile;
		String cryptedFile;
		int userChoice;
		
		System.out.println("Welcome to the Encryption Program.");
		do {
			// The menu the user can choose from.
			System.out.println("Make Selection:");
			System.out.println("1 - Encode/Encrypt Message");
			System.out.println("2 - Decode/Decrypt Message");
			System.out.println("3 - Exit Program");
			
			userChoice = scan.nextInt();
			scan.nextLine();
			
			// To Encode/Encrypt a message.
			if (userChoice == 1) {
				// This is to open the cipher key
				System.out.println("What is the name of the file containing the encryption key?");
				encryptionKeyFile = scan.nextLine();
				cipherKey = openFile(encryptionKeyFile);
				// Here we open the file we want to store the message
				System.out.println("What is the name of the file you would like to store your encrypted message "
						+ "in?");
				cryptedFile = scan.nextLine();
				fileOutput = writeToFile(cryptedFile);
				// And here we actually encode it.
				System.out.println("Enter the message you would like to encrypt:");
				userInput = scan.nextLine();
				fileOutput.println(encodeMessage(userInput, cipherKey));
				
				cipherKey.close();
				fileOutput.close();
			}
			// To Decode/Decrypt a message.
			else if (userChoice == 2) {
				// Opens the encryption key file
				System.out.println("What is the name of the file containing the encryption key?");
				encryptionKeyFile = scan.nextLine();
				cipherKey = openFile(encryptionKeyFile);
				// Then opens the file to store the decoded message in
				System.out.println("What is the name of the file you would like to store your decrypted message "
						+ "in?");
				cryptedFile = scan.nextLine();
				fileOutput = writeToFile(cryptedFile);
				// Actually decodes the message
				System.out.println("Enter the message you would like to decrypt:");
				userInput = scan.nextLine();
				fileOutput.println(decodeMessage(userInput, cipherKey));
				
				cipherKey.close();
				fileOutput.close();
			}
			// Closes the entire program.
			else if (userChoice == 3) {
				System.out.println("Program Finished.");
			}
			// Makes sure that the user enters a valid choice.
			else {
				System.out.println("Invalid Choice. Please select again.");
			}
		} while (userChoice != 3);
	}
	/*
	 * Method opens the text file containing the cipher key. Will read to ensure that the file contains two lines,
	 * the first line with the regular alphabet, the second with the encoded alphabet. Then ensures that both 
	 * lines contain the appropriate amount of letters and can be actually used. 
	 * 
	 * @param fileName : the name of the file that the user wants to open
	 */
	public static Scanner openFile(String fileName) {
		try {
			BufferedReader fileInput = new BufferedReader(new FileReader(fileName));
			
			// This is to ensure that the cipher exists within the text file
			String line1 = fileInput.readLine();
			String line2 = fileInput.readLine(); 
			
			fileInput.close();
			
			if (line1.length() != 52 || line2.length() != 52) { // Ensures both lines have appropriate number of characters
				throw new Exception();
			}
			return new Scanner(new FileInputStream(fileName));
		}
		catch (FileNotFoundException e) {
			System.out.println("Cipher Key \"" + fileName + "\" could not be found/opened.");
			System.exit(0);
		}
		catch (IOException e) {
			System.out.println("Error reading file.");
		}
		catch (Exception e){
			System.out.println("Cipher does not contain appropriate number of characters.");
			System.exit(0);
		}
		return null;
	}
	/*
	 * Opens the file that the user wants to store either the encoded or decoded message in.
	 * 
	 * @param fileName : the name of the file that the user wants to open
	 */
	public static PrintWriter writeToFile(String fileName) {
		PrintWriter fileInput = null;
		
		try {
			fileInput = new PrintWriter(new FileOutputStream(fileName, true));
			return fileInput;
			
		} catch (FileNotFoundException e) {
			System.out.println("File \"" + fileName + "\" could not be found/opened.");
			System.exit(0);
		}
		return fileInput;
	}
	/*
	 * Method encodes whatever message the user passes in, iterating through each character and finding its 
	 * location within the natural alphabet, using that position to find its encoded counterpart and assigning 
	 * that character to a string, which is then returned. 
	 * 
	 * @param userInput : A string value that the user has passed in for the method to iterate through and decode.
	 * @param cipher : the text file that contains both the uncoded alphabet and encoded alphabet
	 */
	public static String encodeMessage(String userInput, Scanner cipher) {
		String encryption = "";
		String uncoded = cipher.nextLine();
		String encoded = cipher.nextLine();
		
		for (int i = 0; i < userInput.length(); i++) {
			char character = userInput.charAt(i);
			int index = uncoded.indexOf(character);
			
			if (index != -1) {
				encryption += encoded.charAt(index);
			} else {
				encryption += character;
			}
		}
		return encryption;
	}
	/*
	 * Method is to decode whatever message the user passes in. Iterates through each character within the input
	 * and finds its corresponding, uncoded character and adds it to a sting value, which is then returned.
	 * 
	 * @param userInput : A string value that the user has passed in for the method to iterate through and decode.
	 * @param cipher : the text file that contains both the uncoded alphabet and encoded alphabet. 
	 */
	public static String decodeMessage(String userInput, Scanner cipher) {
		String decryption = "";
		String uncoded = cipher.nextLine();
		String encoded = cipher.nextLine();
		
		for (int i = 0; i < userInput.length(); i++) {
			char character = userInput.charAt(i);
			int index = encoded.indexOf(character);
			
			if (index != -1) {
				decryption += uncoded.charAt(index);
			} else {
				decryption += character;
			}
		}
		return decryption;
	}
}