// Tokenization : 

class program663
{
 public static void main( String a [])
 {
    
   String str = "india is my country";

    String Arr[] = str.split(" ") ;           // space is de=limitor here    //             
 
    System.out.println(Arr.length);
 }

}

/*
token : words 

string : india is my country 
token : 4


java madhe tukde padayla have " split() " when spaces is found 

in C we have str.tok()  == java split()

String Arr[] : string cha array ahe 


0 |india    |
1 |---------|
2 |is       |
3 |         |
4 |my       |
5 |         |
6 |country  |


*/