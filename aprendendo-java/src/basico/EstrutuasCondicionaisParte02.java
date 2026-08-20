package basico;

public class EstrutuasCondicionaisParte02 {
    public static void main(String[] args) {

        // <15 - infantil
        // >= 15 && < 18 - juvenil
        // >= 18 - Adulto

        byte idade = 16;
        String categoria;

        if (idade > 15) {
            categoria = "Categoria infantil";
        }else if (idade< 18){
            categoria = "Categoria juvenil";
        }else {
            categoria = "Categoria adulto";
        }
        System.out.println(categoria);
    }
}
