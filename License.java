package conditional_statement;

public class License {
	
	void check(int age){
	if(age>75) {
		System.out.println("not eligible for license");
	}
	else if(age>=18) {
		System.out.println("eligible for the license");
	}
	else {
		System.out.println("not eligible wait "+(18-age) +" year for license");
	}

}
}