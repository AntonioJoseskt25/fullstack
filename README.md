Nome do Projeto

Sistema de Biblioteca – Aplicação Full Stack (React + Spring Boot)

📝 Descrição

Este projeto consiste no desenvolvimento de uma aplicação Full Stack utilizando React.js no frontend e Spring Boot no backend. O sistema permite o gerenciamento de livros, usuários e empréstimos, incluindo cadastro, listagem, edição e exclusão.
O objetivo é demonstrar a integração completa entre frontend, backend e banco de dados, seguindo boas práticas de arquitetura e desenvolvimento.

👥 Integrantes do Grupo

Antônio José Azevedo Bittencourt

José Luis da Silva Júnior

Nickolas Campos Duarte Oliveira

🛠️ Como Executar o Projeto Localmente
📌 Pré-Requisitos

Node.js (versão 18+)

Java (versão 17 ou 21)

Maven

MySQL (local ou Aiven/planilha de conexões)

⚛️ Frontend (React)
📂 1. Acessar a pasta
cd frontend

📦 2. Instalar dependências
npm install

🔧 3. Criar arquivo .env

Crie um arquivo na raiz do frontend chamado .env contendo:

VITE_API_URL=https://seu-backend-render.com

▶️ 4. Executar projeto
npm run dev


Aplicação rodará em:
👉 http://localhost:5173

☕ Backend (Spring Boot)
📂 1. Acessar a pasta
cd backend

🔧 2. Configurar variáveis de ambiente

Crie um arquivo application.properties (ou .env) com:

spring.datasource.url=jdbc:mysql://HOST:PORT/DATABASE_NAME
spring.datasource.username=USERNAME
spring.datasource.password=PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080


Caso esteja usando Aiven, configure SSL se necessário.

▶️ 3. Executar projeto
mvn spring-boot:run


API estará disponível em:
👉 http://localhost:8080

🌐 Links do Projeto
🖥️ Frontend (Vercel)

👉 https://fullstack-zeta-six.vercel.app/

⚙️ Backend (Render)

👉 https://fullstack-m6k4.onrender.com

Apresentação
https://drive.google.com/file/d/1PkZb5AzDTdSEFgvvG_Lmnm9KXX_SZxpI/view?usp=sharing
