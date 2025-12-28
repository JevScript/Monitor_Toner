# 📦 Sistema de Controle de Estoque (Toners)

Sistema de gerenciamento de estoque desenvolvido em Java, focado no controle de entrada e saída de toners (e outros insumos). O projeto foi criado para resolver uma demanda real de controle interno, operando como uma aplicação Desktop portátil.

## 🚀 Funcionalidades

- **Cadastro de Produtos:** Adição de novos itens ao inventário.
- **Movimentação:** Registro de Entradas (Recebimento) e Saídas (Uso Interno).
- **Consulta:** Visualização rápida do saldo atual de estoque.
- **Alertas Automáticos:** Envio de e-mail quando o estoque atinge o nível mínimo.
- **Persistência de Dados:** Integração com banco de dados PostgreSQL (via Supabase) para acesso remoto e seguro aos dados.
- **Portabilidade:** Executável (`.exe`) nativo para Windows que dispensa instalação complexa.

## 🛠️ Tecnologias Utilizadas

- **Java (JDK 8+):** Linguagem principal.
- **JDBC:** Para conexão com o banco de dados.
- **PostgreSQL (Supabase):** Banco de dados em nuvem.
- **JavaMail API:** Para disparo de alertas por e-mail.
- **Launch4j:** Para empacotamento da aplicação em executável Windows.
- **Git/GitHub:** Versionamento de código.

## ⚙️ Como executar o projeto

### Pré-requisitos
- Java 8 ou superior instalado.
- Acesso à internet (para conexão com o banco na nuvem).

### 1. Clonando o Repositório
```bash
git clone [https://github.com/SEU_USUARIO/sistema-estoque-java.git](https://github.com/SEU_USUARIO/sistema-estoque-java.git)

2. Configurando o Banco de Dados (Supabase)
O projeto utiliza PostgreSQL. Configure as credenciais de acesso na classe de conexão (ex: src/br/com/estoque/dao/ConexaoBanco.java):

Java

private static final String HOST = "db.seu-projeto.supabase.co";
private static final String BANCO = "postgres";
private static final String USUARIO = "postgres";
private static final String SENHA = "SUA_SENHA_DO_BANCO";

3. Configurando Alertas por E-mail
O sistema conta com um módulo de notificações (EmailService.java) que dispara avisos automáticos via Gmail quando um produto atinge o nível crítico.

A. Configurando o Remetente (Código) Edite a classe src/br/com/estoque/service/EmailService.java:

Java

private final String meuEmail = "seu.email@gmail.com"; 
private final String minhaSenha = "xxxx xxxx xxxx xxxx"; // Senha de App do Google

⚠️ Nota Importante: Devido às políticas de segurança do Google, não utilize sua senha de login tradicional.
Você deve gerar uma Senha de App:

Acesse sua Conta Google > Segurança.

Ative a "Verificação em duas etapas".

Busque por "Senhas de app", gere uma nova senha e cole o código na variável minhaSenha.

B. Configurando os Destinatários (SQL) O sistema busca os e-mails de destino no banco de dados.
Execute o script abaixo no seu banco para cadastrar quem receberá os alertas:

SQL

CREATE TABLE IF NOT EXISTS tb_destinatario (
    id SERIAL PRIMARY KEY,
    email_destinatario VARCHAR(100) NOT NULL
);

-- Inserir e-mails

INSERT INTO tb_destinatario (email_destinatario) VALUES ('responsavel@empresa.com');
📦 Gerando o Executável
Este projeto foi configurado para ser portável. Utilizamos o Launch4j para gerar o arquivo .exe.

Exporte o projeto como Runnable JAR na sua IDE.

Abra o Launch4j e configure o caminho do JAR e o JRE mínimo (1.8.0).

Gere o executável.

🔜 Melhorias Futuras

[ ] Implementar interface gráfica (GUI) com JavaFX ou Swing.

[ ] Adicionar sistema de Threads para melhor desempenho.


Desenvolvido Jean Vicente Lima da Silva