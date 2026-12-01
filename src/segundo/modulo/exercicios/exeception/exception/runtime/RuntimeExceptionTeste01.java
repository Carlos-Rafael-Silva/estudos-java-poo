package segundo.modulo.exercicios.exeception.exception.runtime;

public class RuntimeExceptionTeste01 {
    static String[] fichas = {"0", "1", null};

    public static void main(String[] args) {
        try {
            erro();
        } catch (NullPointerException e) {
            System.out.println( e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println( e.getMessage());
        }catch (RuntimeException e){
            System.out.println( e.getMessage());
        }
    }

    public static void erro() {
        System.out.println(fichas[4]); // Vai lançar ArrayIndexOutOfBoundsException

        for (int i = 0; i < fichas.length; i++) {
            System.out.println(fichas[i].toString()); // Lançaria NullPointerException
        }
    }
}
