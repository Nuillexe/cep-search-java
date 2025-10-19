# 📍 Cep Register

Projeto desenvolvido em Java para consulta de endereços via API do [ViaCEP](https://viacep.com.br), com persistência local em arquivo `.json`. O sistema permite buscar, visualizar, deletar e salvar registros de lugares com base no CEP informado.

---

## 🚀 Funcionalidades

- Consulta de dados de endereço via API pública
- Validação e formatação de CEPs
- Armazenamento dos dados em arquivo JSON
- Visualização dos registros salvos
- Exclusão e limpeza da lista de registros
- Interface interativa via terminal

---

## 🛠️ Tecnologias e conceitos aplicados

- Java 17
- API HTTP com `HttpClient`
- Serialização com `Gson`
- Manipulação de arquivos com `FileReader` e `FileWriter`
- Tratamento de exceções com `try-catch`
- Estrutura de dados com `ArrayList`
- Recursividade para validação de entrada

---

## 📚 Aprendizado

Este projeto foi desenvolvido como parte do curso [Consumindo API, gravando arquivos e lidando com erros](https://cursos.alura.com.br/completeCourse/java-consumindo-api-gravando-arquivos-lidando-erros) da Alura. A proposta foi aplicar os conceitos aprendidos em um projeto funcional e extensível.

---

## 📈 Pontos de melhoria e evolução futura

- 🔄 **Encapsulamento**: Criar uma classe `CepManager` para separar responsabilidades e tornar o código mais modular.
- 🧾 **Persistência seletiva**: Usar `record` para salvar apenas os campos essenciais no JSON.
- 🔍 **Busca otimizada**: Implementar busca binária para melhorar desempenho em listas grandes.
- 🧪 **Testes automatizados**: Adicionar testes unitários com JUnit.
- 🌐 **Interface gráfica**: Evoluir para uma interface com JavaFX ou Swing.
- 📦 **Banco de dados**: Migrar a persistência para SQLite ou PostgreSQL.
- 🌍 **Internacionalização**: Preparar o sistema para múltiplos idiomas com `ResourceBundle`.

