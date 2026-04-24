package charactersandstring;

public class Prog10 {

	public static void main(String[] args) {

	      // Input a string of alphabets. Find out the number of occurrence of all
        // alphabets in that string.
        // Find out the alphabet with maximum occurrence.
        // aabbccaa:- a4b2c2

        String s = "ramanab";
        StringBuilder sb = new StringBuilder(s);
        int max=0;
        char maxOccurChar = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = sb.charAt(i);// a
            
            if (ch == '~') {
                continue;
            }
            int count = 0;

            for (int j = 0; j < s.length(); j++) {
                if (ch == sb.charAt(j)) {
                    sb.setCharAt(j, '~');
                    count++;
                }
            }
            System.out.print(ch + ""+ count);
            
            if(max<count) {
                maxOccurChar=ch;
                max=count;
            }
        }
        //System.out.println();
        System.out.println("\n"+maxOccurChar);

    }


//	String s = "dddaabbccaaddaa";
//	
//	int c[]=new int[26];
//	
//	for(int i=0;i<s.length();i++) {
//		char ch=s.charAt(i);
//		c[ch-97]=c[ch-97]+1;
//	}
//	String t="";
//	for(int i=0;i<c.length;i++) {
//		if(c[i]!=0) {
//			char ch=(char) (i+97);
//			t=t+""+ch+c[i];
//		}
//	}
//	
//	System.out.println(t);
		
	}


