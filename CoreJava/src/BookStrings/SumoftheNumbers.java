package BookStrings;

public class SumoftheNumbers {
public static void main(String[] args) {
	String str="pradeep420macha520";
	char ch[]=str.toCharArray();
	int sum=0;
	for(int i=0;i<ch.length;i++)
	{
		String num="";
		while(i<ch.length&&ch[i]>='0'&&ch[i]<='9')
		{
			num=num+ch[i];//420
			i++;
		}
		int rev=0;
		for(int j=0;j<num.length();j++)
		{
			char d=num.charAt(j);
			rev=rev*10+(d-48);
			
		}
	 sum=sum+rev;
	}
	System.out.println(sum);
}
}
