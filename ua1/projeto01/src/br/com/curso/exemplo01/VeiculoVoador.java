package br.com.curso.exemplo01;


//Uma interface funciona como um contrato que as classes assinam 
// (usando a palavra-chave implements), comprometendo-se a implementar um conjunto padronizado de métodos. 
// Ela contém apenas as assinaturas dos métodos, garantindo compatibilidade entre diferentes implementações.
public interface VeiculoVoador {
  public void voar();
    public void pousar();
    public void decolar();
}
