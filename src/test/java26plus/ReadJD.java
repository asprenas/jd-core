import org.jd.core.v1.*;
import org.jd.core.v1.api.loader.*;
import org.jd.core.v1.printer.*;
import java.nio.file.*;
class ReadJD {
 public static void main(String[] a)throws Exception{
 PlainTextPrinter p=new PlainTextPrinter();
 new ClassFileToJavaSourceDecompiler().decompile(new Loader(){
 public boolean canLoad(String n){return Files.exists(Paths.get(a[0],n+".class"));}
 public byte[] load(String n){try{return Files.readAllBytes(Paths.get(a[0],n+".class"));}catch(Exception e){return null;}}
 },p,a[1]);
 System.out.print(p);
 }
}
