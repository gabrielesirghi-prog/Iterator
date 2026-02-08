package iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
public class EsIteratore {
    public static void main(String[] args) {
        //Esercizio 1
        System.out.println("Esercizio 1 -----");
        List<Integer> l = new ArrayList<>();
        for(int i = 0; i <= 100; i++){
            l.add(i);
        }
        Iterator<Integer> it = l.iterator();
        while(it.hasNext()){
            int n = it.next();
            if(n % 3 == 0 && n % 2 != 0){
                System.out.println(n);
            }
        }
        //Esercizio 2
        System.out.println("Esercizio 2 -----");
        List<String> stl = new ArrayList<>();
        for(int i = 0; i <= 20; i++){
            stl.add("stringa " + i);
        }
        Iterator<String> its = stl.iterator();
        while(its.hasNext()){
            String s = its.next();
            if(s.toLowerCase().contains("r")){
                System.out.println(s);
            }
        }
        //Esercizio 3
        System.out.println("Esercizio 3 -----");
        List<Integer> lPrimi = new ArrayList<>();
        for(int i = 0; i <= 30; i++){
            lPrimi.add(i);
        }
        Iterator<Integer> itPrimi = lPrimi.iterator();
        while(itPrimi.hasNext()){
            int n = itPrimi.next();
            boolean primo = true;
            if(n < 2){
                primo = false;
            }else{
                for(int i = 2; i <= Math.sqrt(n); i++){
                    if(n % i == 0){
                        primo = false;
                    }
                }
            }
            if(primo){
                itPrimi.remove();
            }
        }
        System.out.println(lPrimi);
        
        //Esercizio 4
        System.out.println("Esercizio 4 --------");
        List<Integer> lDisp = new ArrayList<>();
        for(int i = 0; i <= 20; i++){
            lDisp.add(i);
        }
        Iterator<Integer> itDisp = lDisp.iterator();
        while(itDisp.hasNext()){
            int n = itDisp.next();
            if(n % 2 != 0){
                System.out.println(n + "0");
            }else{
                System.out.println(n);
            }
        }
        
        //Esercizio 5
        System.out.println("Esercizio 5 -----------");
        List<Integer> lD = new ArrayList<>();
        for(int i = 0; i <= 20; i++){
            lD.add(i);
        }
        Iterator<Integer> itD = lD.iterator();
        while(itD.hasNext()){
            int n = itD.next();
            if(n % 2 != 0){
                System.out.println("0" + n);
            }else{
                System.out.println(n);
            }
        }
    }
    
}
