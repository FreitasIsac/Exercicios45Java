package flamingo.aprendendo.introducao;

    public class TiposPrimitivos {

        public static void main (String[] args) {
//            byte : -128 a 127
//            short : -32.768 a 32.767
            short idade =  128;
            int municipio = 114000000;
            long contaBancaria = 999999999999999999L;
            float salario = 15000.66f;
            double salarioExtra = 25000.50;
            char primeiraLetraDoNome = 'R';
            boolean vaiEstudarNasFerias = false;
            System.out.println("Minha idade é" + idade);
            System.out.println("São Paulo (SP): mais de " + municipio + " milhões de moradores.");
            System.out.println("PL caiu = " + salarioExtra);
            System.out.println("Meu salario depois de estudar com bigas é " + salario);


        }
}
