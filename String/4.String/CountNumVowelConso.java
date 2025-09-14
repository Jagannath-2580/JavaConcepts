/*	Count Number of Vowels and Consonents present in String?*/
class CountNumVowelConso
{
	public static void main(String[] args) 
	{
		String s = "My favorite language is Telugu";

		int countVowel = 0;
		int countConsonants = 0;

		for(int i=0; i<s.length(); i++)
		{
			char c = s.charAt(i);

			if(c=='a'|| c=='e' || c=='i' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c='U')
			{
				countVowel++;
			}
			else
			{
				if(c!=' ')
					countConsonants++;
			}
		}
		System.out.println("Number of Vowels : " + countVowel);
		System.out.println("Number of Consonants : " + countConsonants);

		
	}
}