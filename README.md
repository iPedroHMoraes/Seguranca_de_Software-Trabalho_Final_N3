# Assinador de PDF com Certificado Digital X.509

Trabalho Final N3 da disciplina de **Segurança de Software** (UniRV).

Aplicação web que gera certificados digitais X.509, assina digitalmente documentos PDF e valida assinaturas, aplicando criptografia assimétrica (RSA), função hash (SHA-256) e conceitos de infraestrutura de chaves públicas (PKI).

## Integrantes

| Nome | E-mail acadêmico |
|---|---|
| Pedro Henrique Moraes dos Santos | pedro.h.m.santos@academico.unirv.edu.br |
| Ethieny Cristine Conceição da Silva | ethieny.silva@academico.unirv.edu.br |

## Funcionalidades

1. **Geração de certificados:** par de chaves RSA (mínimo 2048 bits) e certificado X.509 autoassinado, com dados do titular e período de validade definidos pelo usuário. Exporta o certificado público (`.cer`) e o keystore com a chave privada (`.p12`, protegido por senha).
2. **Assinatura de PDF:** assinatura digital real no padrão CMS/PKCS#7 destacado (`adbe.pkcs7.detached`), inserida por atualização incremental, o que preserva o conteúdo original. Inclui aparência visível com os dados do assinante. Compatível com o Adobe Acrobat Reader.
3. **Validação de assinaturas:** identifica as assinaturas do PDF, exibe os dados do certificado, verifica a integridade (hash e assinatura RSA) e detecta alterações feitas após a assinatura. Informa **separadamente** se a assinatura é válida e se o certificado é confiável, autoassinado ou sem cadeia reconhecida.
4. **Verificação de integridade:** assina, modifica o PDF e submete à validação para demonstrar a detecção da alteração.

## Tecnologias

- Java 21
- Spring Boot 3 (API REST)
- Bouncy Castle (`bcprov` e `bcpkix`): RSA, X.509 e CMS
- Apache PDFBox 3: manipulação de PDF e assinatura
- React com Vite (interface web)
- Git e GitHub

## Pré-requisitos

- JDK 21 ou superior
- Maven 3.9 ou superior
- Node.js 20 ou superior

Conferir as versões instaladas:

```bash
java -version
mvn -version
node -v
```

## Como executar

> Os comandos abaixo passam a funcionar conforme as etapas do desenvolvimento forem concluídas (veja o status no final).

**Backend** (porta 8080):

```bash
cd backend
mvn spring-boot:run
```

**Frontend** (porta 5173), em outro terminal:

```bash
cd frontend
npm install
npm run dev
```

Depois, abrir `http://localhost:5173` no navegador.

## Estrutura do repositório

```
backend/     API Spring Boot (certificados, assinatura e validação)
frontend/    Interface React
exemplos/    PDFs de teste e certificado público de exemplo
```

## Segurança

- Chaves privadas, keystores (`.p12`, `.pfx`, `.jks`) e senhas **não são versionados**. O `.gitignore` bloqueia esses arquivos.
- Em `exemplos/certificados/` ficam apenas certificados **públicos** (`.cer`).
- As senhas dos keystores são informadas pelo usuário em tempo de uso e não são armazenadas.

## Status do desenvolvimento

- [x] Configuração do ambiente e do repositório
- [ ] Geração de certificados X.509
- [ ] Assinatura digital de PDF
- [ ] Validação e confiança do certificado
- [ ] Detecção de alterações e testes de integridade
- [ ] Interface React
