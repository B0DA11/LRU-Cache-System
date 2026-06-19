
public class DS {

public static final String RESET  = "\u001B[0m";
public static final String RED    = "\u001B[31m";
public static final String GREEN  = "\u001B[32m";
public static final String YELLOW = "\u001B[33m";
public static final String BLUE   = "\u001B[34m";
public static final String CYAN   = "\u001B[36m";
public static final String PURPLE = "\u001B[35m";

public static void main(String[] args) {

        System.out.println(BLUE +"***************************************"+ RESET);
        System.out.println(BLUE + "*" + PURPLE +"         LRU CACHE SYSTEM            "+ BLUE +"*"+RESET);
        System.out.println(BLUE +"***************************************"+ RESET);

        LRU l1 = new LRU(3);

        System.out.println(YELLOW +
                "\n[1] Insert 3 Elements" + RESET);

        l1.put(1, 100);
        l1.put(2, 200);
        l1.put(3, 300);

        System.out.println(GREEN +"Cache After Insertion:" + RESET);
        l1.display();

        System.out.println(CYAN +"\n[2] Access Key 1" + RESET);

        int value1 = l1.get(1);

        System.out.println("Returned Value: "+ GREEN + value1 + RESET);

        System.out.println(GREEN +"Cache After Access:" + RESET);
        l1.display();

        System.out.println(PURPLE +"\n[3] Insert Key 4 (Eviction Test)"+ RESET);

        l1.put(4, 400);

        System.out.println(RED +"Least Recently Used Item Removed!"+ RESET);

        System.out.println(GREEN +"Current Cache:" + RESET);
        l1.display();

        System.out.println(CYAN +"\n[4] Search For Removed Key 2"+ RESET);

        int value2 = l1.get(2);

        System.out.println("Returned Value: "+ RED + value2 + RESET);

        System.out.println(YELLOW +"\n[5] Remove Key 1" + RESET);

        l1.remove(1);

        System.out.println(GREEN +"Cache After Removing Key 1:"+ RESET);

        l1.display();

        System.out.println(PURPLE +"\n[6] Update Key 3" + RESET);

        l1.put(3, 999);

        System.out.println(GREEN +"Cache After Update:" + RESET);

        l1.display();

        System.out.println(BLUE +"\n*************************************"+ RESET);

        System.out.println(BLUE + "*" + PURPLE +"   PROGRAM FINISHED SUCCESSFULLY   "+ BLUE +"*"+ RESET);

        System.out.println(BLUE +"*************************************"+ RESET);

        }
}