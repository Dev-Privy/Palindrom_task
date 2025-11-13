//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);


    System.out.print("Enter a word: ");
    String word = scanner.nextLine();

    String cleanWord = word.toLowerCase();

    String reversedWord = new StringBuilder(cleanWord).reverse().toString();

    if (cleanWord.equals(reversedWord)) {
        System.out.println("The word \"" + word + "\" is a palindrome!");
    } else {
        System.out.println("The word \"" + word + "\" is NOT a palindrome.");
    }

    scanner.close();
}

