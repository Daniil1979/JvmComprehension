
public class JvmComprehension {

    public static void main(String[] args) {
        int i = 1;                      // 1 !!! Для удобства и сохранения читабильности кода !!!
        Object o = new Object();        // 2 !!!     все комментарии сохраненв в файле        !!!
        Integer ii = 2;                 // 3 !!!                 README                       !!!
        printAll(o, i, ii);             // 4
        System.out.println("finished"); // 7
    }

    private static void printAll(Object o, int i, Integer ii) {
        Integer uselessVar = 700;                   // 5
        System.out.println(o.toString() + i + ii);  // 6
    }
}
