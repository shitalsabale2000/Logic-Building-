class MethodStudyCalculation{
	int cost;
	void calculateTDSDeductions(){
		int tds;
		float sal;
		System.out.println("Your TDS is Deducted!");
		//System.out.println(tds);
		//System.out.println(sal);
	}
	
	void calculateSalaryDeductions(){
		System.out.println("Your Salary is Deducted!");
	}
	
	public static void main(String[] args){
		MethodStudyCalculation objCal = new MethodStudyCalculation();
		//objCal.calculateSalaryDeductions();
		objCal.calculateTDSDeductions();
	
	}
	
}