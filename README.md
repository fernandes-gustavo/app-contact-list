# 📒 Agenda de Contatos

Aplicativo Android nativo desenvolvido em *Kotlin* de uma Lista de Contatos. O projeto implementa um sistema completo de CRUD, permitindo ao usuário gerenciar seus contatos com persistência de dados local.

---

## 💡 Funcionalidades

* *Gerenciamento de Dados (CRUD):*
    * Permite criar, visualizar, editar e excluir contatos da lista.
    * Validação lógica de campos para garantir a integridade das informações antes de salvar.
* *Persistência Local com Room:*
    * Utiliza a biblioteca *Room* (camada sobre o SQLite) para persistir os dados no dispositivo.
    * As operações de banco de dados (Insert, Update, Delete) são executadas em *Threads* separadas para garantir a fluidez da UI.
* *Interface e Usabilidade:*
    * *Máscara Dinâmica:* Implementação de um `TextWatcher` personalizado que formata o número de telefone automaticamente enquanto o usuário digita (padrão brasileiro).
    * *Feedback Visual de Toque:* Adição de seletores de estado (background "clicável") nos itens da lista, fornecendo feedback visual imediato ao toque do usuário.
    * *Gestos Intuitivos:* Implementação de clique longo (*Long Click*) para exibir opções de gerenciamento (Editar/Excluir), mantendo a interface limpa e intuitiva.
    
---

## ⬇️ Baixe para Testar!

Você pode baixar o arquivo APK diretamente e instalar no seu celular para testar.

* *Arquivo APK:* [app-debug.apk](https://github.com/fernandes-gustavo/app-contact-list/releases/download/v1.0/app-debug.apk)
* *Instruções de Instalação:* Lembre-se de permitir a instalação de aplicativos de "fontes desconhecidas" nas configurações do seu celular.
