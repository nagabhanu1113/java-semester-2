class specnumber{
public static void main(String[] args){
	int number = 459;
	int original = number;
	int sum = 0;
	while (number > 0){
		int digit = number % 10;
		sum = sum + digit;
		number = number / 10;
	}
	if (sum % 2 == 0){
		System.out.println(original + " is a special number");
	}
	else{
		System.out.println(original + "is not a special number");
	}
}
}




		
		
	
	