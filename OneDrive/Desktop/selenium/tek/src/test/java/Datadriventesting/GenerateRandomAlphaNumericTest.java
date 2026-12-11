package Datadriventesting;

public class GenerateRandomAlphaNumericTest {

	public static void main(String[] args) {
       int n=20;
       
       //choose a character random from the given String
       String AlphaNumericString="ABHGFDSXCVBNIU4338UIJHVBNDSE5659680OPJKBNBNNMNLJOUYITUYUDTC";
       
       //create Stringbuffer size of AlphaNumericString
       StringBuffer sb=new  StringBuffer(n);
       for(int i=0;i<n;i++);{
    	   
    	   
    	   //generate a random number from 0 to alphanumeric string with the specified variavle length
    	   int index =(int)(AlphaNumericString.length()*Math.random());
    	   
       //add charaxter one by one in end of sb
    	   sb.append(AlphaNumericString.charAt(index));
    	   
       }
      // System.out.println(AlphaNumericString);
       //  O/P:-ABHGFDSXCVBNIU4338UIJHVBNDSE5659680OPJKBNBNNMNLJOUYITUYUDTC
       
       System.out.println(sb);
       // O/P:-OUTPUT VALUES
	}

}
