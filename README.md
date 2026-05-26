# 🚀 Playwright Java Automation

**Projeto de automação web utilizando Playwright + Java.**

## 📌 Sobre o projeto

Este projeto automatiza o site:
https://www.saucedemo.com/

## ✅ Fluxo automatizado
- Login
- Adicionar produto
- Validar carrinho

## 🧱 Tecnologias utilizadas
1. Instalar dependências:
   mvn clean install

2. Instalar browsers:
   mvn exec:java -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"

3. Rodar testes:
   mvn test

## ⚙️ Configurações
setHeadless(false)
setSlowMo(1000)

## 👨‍💻 Autor
Elvis da Silva


