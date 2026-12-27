//File IO 

import java.io.* ;
import java.util.* ;


class program677
{
 public static void main( String a[]) throws Exception 
 {
    Scanner scanner = null ;
  
    //Files 
    File SrcFile = null ;
    File DestFile = null ;


    ///IOStream
    FileInputStream fiobj = null ;
    FileOutputStream foobj = null ;

    fiobj = new FileInputStream(SrcFile);
   foobj = new FileOutputStream(DestFile);

    scanner = new Scanner(System.in);

    String SrcFileName  = null ;
    String  DestFileName = null ;
    
    System.out.println("Enter the name of Source file : ");
    SrcFileName = scanner.nextLine();

     System.out.println("Enter the name of Destination file : ");
     DestFileName = scanner.nextLine();

     //objects 
     SrcFile = new File(SrcFileName) ;
     DestFile = new File(DestFileName);

     //pahila dest file madhe data copy karayla , pahila src file ahe ka bagav lagl 
     if(! SrcFile.exists())
     {
        System.out.println("Unable to proceed , Source file is missing ");
        return ;
     }

     // before creating object of iostream object , pahila dest file bnav 
     DestFile.createNewFile() ;
    



     scanner.close();

 }

}


/*
source file madhun destination file la data transfetr karaychy 

src : fileInputStream lagl : read karna 
des : fileOutputStream lagl : write karna 

rikami buket :  destination file  , create file --> write data 
bharleli buket : souce file  , open file--> read data
mug : Buffer 

while ( read chi return value 0 yet nahi toprent )
{

}


*/