package Day29.FindException;

public class FindException {

    static void test() {
    try {
        System.out.println("A");
        return;
    } finally {
        System.out.println("B");
    }
}


}
