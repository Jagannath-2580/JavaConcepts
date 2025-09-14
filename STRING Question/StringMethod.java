package stringPrograms;
public class StringMethod 
{
	public static void main(String[] args) 
	{
		String s1="Java";
		System.out.println(s1.length());
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		String s2="Software Developer";
		System.out.println(s2.startsWith("Soft"));
		System.out.println(s2.endsWith("per"));
		System.out.println(s2.contains("Dev"));
		System.out.println(s2.concat(" in google"));
		System.out.println(s2.charAt(5));
		System.out.println(s2.indexOf('e'));
		System.out.println(s2.indexOf('z'));
		String s3="java";
		String s4="Java";
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
		System.out.println(s2.lastIndexOf('e'));
		System.out.println(s2.indexOf('e',11));
		System.out.println(s2.substring(4));
		System.out.println(s2.substring(0,4));
		System.out.println(s4.toCharArray());
		String s5="  Banglore  is  nice  city  ";
		System.out.println(s5.trim());
		System.out.println(s4.replace('J','B'));
		System.out.println(s5.split(""));
		String s6[]=s5.split("");
		System.out.println(s6);
	}
}
