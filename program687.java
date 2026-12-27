//File IO 
//Folder 

import java.io.* ;
import java.util.* ;


class program687

{
 public static void main( String a[]) throws Exception 
 {
    String FolderName = "Demo" ;
     String  PackFileName = " Pack.txt ";
    String Header = "" ;

    File fobj = new File(FolderName) ;                   // folder is trated as file 

    if (fobj.exists() && fobj.isDirectory())
    {
         File Packobj = new File (PackFileName);
         Packobj .createNewFile() ;
        FileOutputStream foobj = new FileOutputStream(Packobj);
        System.out.println("Folder is present ");

         File fArr[] = fobj.listFiles() ;                // object of A.text , b.txt , c.txt  

         System.out.println("Number of file in the folder are : "+fArr.length);    //3 

         for (int i = 0 ;  i < fArr.length ; i++)
         {
            Header = Header + fArr[i].getName() ;
            Header = Header + " " ;
            Header = Header + fArr[i].length() ;

            //100 byte cha header  
            for (int j =Header.length() ; j < 100 ; j++)
            {
              Header = Header + " " ; 
            }
   

            System.out.println(Header) ; 
            System.out.println(Header.length());

            foobj.write(Header.getBytes());

            Header ="" ;        // impo
         }

         foobj.close(); 
    }

    else
    {
        System.out.println("Folder is Not present");

    }


 }

}

/*
 list file :
 folder madhlya che  file object deto
 
  // object of A.text , b.txt , c.txt  

  getName : file cha nav pn yebnr
  te object File chya array madeh yeo
  array aslya mul loop pn lvta yenr 
*/