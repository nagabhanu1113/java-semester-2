class palindrome{
public static void main(String[] args){
	int number = 121;
	int original = number;
	int reversed = 0;
	while (number > 0){
		int digit = number % 10;
		reversed = reversed * 10 + digit;
		number = number / 10;
	}
	System.out.println(reversed);

if (reversed == original){
	System.out.println("It is a palindrome");
}
else{
	System.out.println("It is not a palindrome");
}

}
}

				
		
		
