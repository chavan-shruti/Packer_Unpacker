//File IO 

//PACKING CH FILE

import java.io.* ;
import java.util.* ;


class program678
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


    scanner = new Scanner(System.in);

    String SrcFileName  = null ;
    String  DestFileName = null ;

    //Buffer 
    byte Buffer[] = new byte[1024]; 
    int iRet = 0 ;                     //jo parent while madhe 0 yet nahi 
    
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
    
        fiobj = new FileInputStream(SrcFile);
        foobj = new FileOutputStream(DestFile);

     while((iRet = fiobj.read(Buffer)) != -1 )
     {
        foobj.write(Buffer, 0,iRet);          //buffer chya 0 offset pasun 
     }


     fiobj.close();
     foobj.close();
     scanner.close();

 }

}

/*



*/