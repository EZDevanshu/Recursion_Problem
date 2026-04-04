class PalindromeByRec{

	static int approve(int num){
		// that return numbers of digit in number
		return (int)(Math.log10(num)) + 1;
	}

	static int ans = 0;
	static int check(int num){
		if (num == 0){
			return ans; 
		} 

		ans = ans * 10 + num % 10;
        return check(num / 10);
	}

	public static void main(String[] args) {
		int num = 11222211;

		if((approve(num) % 2 == 0) && (check(num) == num)){
			System.out.println("true");
		}
		else{
			System.out.println("false");
		}
	}
}