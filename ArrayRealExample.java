class ArrayRealExample{
	public static void main(String[] args){
		double []heights = {5.11,5.3,6,5.2,6.5,5.5,4.2,3.8,6.8};
		int countOfStudents = heights.length;
		//System.out.println(countOfStudents);
		double sum = 0;
		for(int i=0;i<countOfStudents;i++){
			sum = sum + heights[i];
		}
		double avg = (sum/countOfStudents);
		System.out.println(avg);
	}


}