package SistemadeVendasComAutenticação;

public class ServicoDeVenda {

    private static final int MAX_PRODUTOS = 20;
    private static final int MAX_VENDAS = 15;
    private static final int MAX_USUARIOS = 10;

    private Produto[] produtos;
    private Venda[] vendas;
    private Usuario[] usuarios;

    private int totalProdutos;
    private int totalVendas;
    private int totalUsuarios;

    private Usuario usuarioLogado;

    public ServicoDeVenda() {
        produtos = new Produto[MAX_PRODUTOS];
        vendas = new Venda[MAX_VENDAS];
        usuarios = new Usuario[MAX_USUARIOS];
    }

    public void cadastrarProduto(int codigo, String nome, double preco, int quantidade) {

        if (totalProdutos >= MAX_PRODUTOS) {
            System.out.println("Limite de produtos atingido.");
            return;
        }

        produtos[totalProdutos++] =
            new Produto(codigo, nome, preco, quantidade);
    }
    public void cadastrarUsuario(String nomeDeUsuario, String senha) {
        if (totalUsuarios >= MAX_USUARIOS) {
            System.out.println("Limite de usuários atingido.");
            return;
        }

        usuarios[totalUsuarios++] = new Usuario(nomeDeUsuario, senha);
    }

    public boolean autenticarUsuario(String nomeDeUsuario, String senha) {
        for (int i = 0; i < totalUsuarios; i++) {
            Usuario usuario = usuarios[i];

            if (usuario.getNomeDeUsuario().equals(nomeDeUsuario)
                    && usuario.getSenha().equals(senha)) {

                usuarioLogado = usuario;
                return true;
            }
        }
        return false;
    }

    public void realizarVenda(Produto produto, int quantidade) {
        if (usuarioLogado == null) {
            System.out.println("Usuário não autenticado.");
            return;
        }

        if (totalVendas >= MAX_VENDAS) {
            System.out.println("Limite de vendas atingido.");
            return;
        }

        vendas[totalVendas++] = new Venda(produto, quantidade);
    }

    public void exibirRelatorioVendas() {
        double totalGeral = 0;

        for (int i = 0; i < totalVendas; i++) {
            totalGeral += vendas[i].getValorTotal();
        }

        System.out.println("Total geral de vendas: R$ " + totalGeral);
    }

    public Produto buscarProdutoPorCodigo(int codigo) {
        for (int i = 0; i < totalProdutos; i++) {
            if (produtos[i].getCodigo() == codigo) {
                return produtos[i];
            }
        }
        return null;
    }
    
    public void listarProdutos() {

        if (totalProdutos == 0) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n=== PRODUTOS CADASTRADOS ===");

        for (int i = 0; i < totalProdutos; i++) {
            Produto p = produtos[i];
            System.out.println(
                "Código: " + p.getCodigo() +
                " | Nome: " + p.getNome() +
                " | Preço: R$ " + p.getPreco() +
                " | Quantidade: " + p.getQuantidade()
            );
        }
    }
    

}
