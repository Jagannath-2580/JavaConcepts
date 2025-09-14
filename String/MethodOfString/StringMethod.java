class StringMethod
{
	public static void main(String[] args) 
	{
		
		String str = "My name is rocky sahu!";
		String str1 = ". I am from vsk.";
		String str2 = "";
		String str3 = " ";

		System.out.println(str);

		System.out.println(str.length());
		System.out.println(str.charAt(1));
		System.out.println(str.concat(str1));
		System.out.println(str.contains("My"));//true
		System.out.println(str.contains("yM"));//false
		System.out.println(str.startsWith("M"));//true
		System.out.println(str.startsWith("name"));//false
		System.out.println(str.endsWith("hu"));//false
		System.out.println(str.endsWith("hu!"));//true
		System.out.println(str.indexOf("M"));//0
		System.out.println(str.indexOf("y"));//1
		System.out.println(str.indexOf("i"));//8
		System.out.println(str.indexOf(" "));//2
		System.out.println(str.indexOf("name"));//3
		System.out.println(str.lastIndexOf('u'));//20
		System.out.println(str.lastIndexOf("sahu"));//17
		System.out.println(str.isEmpty());//false
		System.out.println(str2.isEmpty());//true
		System.out.println(str3.isEmpty());//false
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		
	}
}