public class Main {
    public static void main(String[] args) { // Tirei o 'throws Exception' que é desnecessário aqui
        
        int a = 10;
        int b = 0;

        try {
            int resultado = a / b;
            System.out.println("O resultado é " + resultado);
            
        } catch (Exception e) {
            // 1. MENSAGEM PARA O USUÁRIO (Amigável)
            System.out.println("Ops! Deu erro: Não pode dividir por zero.");
            
            // 2. MENSAGEM PARA O PROGRAMADOR (Técnica)
            System.out.println("--- Detalhes do Erro (Para o Dev) ---");
            e.printStackTrace(); // <--- O COMANDO MÁGICO AQUI

        } finally {
            System.out.println("Encerrando programa.");
        }
    }
}