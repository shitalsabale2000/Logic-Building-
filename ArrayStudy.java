class ArrayStudy{
	/*
Array declaration:-
int[] a;
int []a;
int a[];
declaration & instantiation & initialization :-
approach 1:- int a[]={10,20,30,40};
approach 2:- int[] a=new int[100];
a[0]=10;
a[1]=20;
a[2]=30;
a[4]=40;
	int []arrayElements;
	int[] arrayElements;
	int arrayElements [];
	*/
	public static void main(String[] args){
	float[] salArray = {20.2f,50.3f,62.8f,63.57f}; //literal assignment
	//System.out.println(salArray[3]);
	int[] calArray = new int[5]; //new key word
	salArray[3]=57.63f;
	System.out.println(salArray[3]);
	//System.out.println(salArray.length);
	//System.out.println(calArray.length);
	for(int i =0; i<salArray.length;i++){
		System.out.println(salArray[i]);
	}
	
	for(float elements : salArray){
			System.out.println(elements);

	}
	}
}