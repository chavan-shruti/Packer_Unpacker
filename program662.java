class program662
{
 public static void main( String a [])
 {
    
    String str = "  abc   de  fgh   ijk lm   yz  ";        //

    System.out.println(str.length());           //31 

    System.out.println(str);  

     str = str.trim();                               
    System.out.println(str);                    
    System.out.println(str.length());          //27 , start end ws janar 


     str = str.replaceAll("\\s+"," ");       
    System.out.println(str);

    System.out.println(str.length());         //20
   



 }

}

/*
  start - end chya whitepaces gets re,oved by trim() 

  in-btwn whitespaces removes kryla . we have replace all 
   
  2 ws -> 1 ws 
  3 ws-> 1 sw
  1 ws -> ekch rahili pahije 

  \\s+  : regular expression 
   
  \\ : part of regular expresssion 
  s+ : s = ek , + =  eka peksha jast 
  
  regular expression is same in all programming lang 


*/