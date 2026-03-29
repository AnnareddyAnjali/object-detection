public class Read{
    Public Static Void main(string args[])
    {
        String longstring = " hii im anjalireddy, im pursuving b.tech 3rd year in St marys womens engineering college at budampadu";
        int visible length = 20;
        if (longstring.length() > visiblelength)
        {
            System.out.println(longstring.substring(0, visiblelength) + "...........read more");
        } 
        else{
            System.out.println(longstring);
        }
        Scannare scanner = new scaneer(System.in);
        system.out.println("type 'more' to read the full string:");
        string input = scanner.nextInt();
        if (input.equal Ignorencecase("more"))
        {
            System.out.println(longstring);
        }
        else{
            System.out.println("okey", my be later);
        }
        scaneer.close();
    }
}

