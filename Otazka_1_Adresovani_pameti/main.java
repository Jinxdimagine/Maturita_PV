public class Main {
    public static void main(String[] args) {
        // Vytvoření proměnných a objektů
        // Primitivní datový typ je ve stacku a objekt je ve heapu a reference na něj je ve stacku
        int x = 5;
        Person p = new Person(); 
        //String pool - stringy jsou immutable a jsou uloženy ve speciální části heapu, která se nazývá string pool
        // Pokud vytvoříme string pomocí literálu, Java zkontroluje string pool, zda již existuje stejný string. Pokud ano, použije existující instanci. Pokud ne, vytvoří nový string a uloží ho do poolu.
        String a = "ahoj";
        String b = "ahoj";
        //V tomto pripade vytravime pres keyword new novou instanci stringu, která nebude sdílet stejnou referenci jako a a b
        String c = new String("ahoj");
        //Vytvarime objekt a pokud na něj již neexistuje žádná reference, stává se kandidátem pro garbage collection
        Object o = new Object();
        o = null;
        // Garbage collector automaticky uvolňuje paměť, kterou již nepotřebujeme, ale můžeme ho také explicitně vyvolat pomocí System.gc() nebo Runtime.getRuntime().gc(), ale není zaručeno, že se okamžitě spustí.
        System.gc();
        Runtime.getRuntime().gc();
        // Vytvoření dvou proměnných, které odkazují na stejný objekt
        Person p1 = new Person("Alice", 30);
        Person p2 = p1;
        p2.age = 31;
        System.out.println(p1.age);
    }
}