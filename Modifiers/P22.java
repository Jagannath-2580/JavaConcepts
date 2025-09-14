class P22 
{
	public static void main(String[] args) 
	{
		int [] a={5,10,15,20};
		int i=0,num=0;
		num=a[++i] - a[--i] + (i++) + (i++) - i-- + i++ + a[++i] - i++ - --i;
		System.out.println(i);
		System.out.println(num);
	}
}
