# Desafio Backend — Sistema de Monitoramento

Você pode usar as seguintes **histórias de usuários** como um guia para implementar os recursos do aplicativo:

---

## 1️⃣ Autenticação

* Como usuário, quero fazer login usando um **e-mail e uma senha fixos** para poder acessar rotas privadas.
* Como usuário, quero poder sair do sistema para impedir acesso não autorizado à minha conta.
* Nenhuma rota privada deve ser acessível sem autenticação.

---

## 2️⃣ Gestão de Máquinas

* Como usuário, quero criar uma nova máquina com um **nome arbitrário** e com um **tipo selecionado** de uma lista `["Bomba", "Ventilador"]` para que eu possa gerenciá-la mais tarde.
* Como usuário, desejo alterar os atributos (**nome e tipo**) de uma máquina depois de criá-la para poder manter as informações da máquina atualizadas.
* Como usuário, quero excluir uma máquina quando ela não estiver mais em uso para que ela não sobrecarregue o sistema.

---

## 3️⃣ Gestão de Pontos de Monitoramento e Sensores

* Como usuário, quero criar **pelo menos dois pontos de monitoramento** com nomes arbitrários para uma máquina para que eu possa monitorar o desempenho da máquina.
* Como usuário, quero associar um **sensor** a um ponto de monitoramento existente para que eu possa monitorar a máquina.

    * O sensor deve ter um **ID exclusivo**.
    * O nome do modelo do sensor deve ser um dentre `["TCAg", "TCAs", "HF"]`.
* Como usuário, quero que o sistema **impeça** de configurar sensores `TCAg` e `TCAs` para máquinas do tipo `Bomba`.
* Como usuário, quero ver **todos os meus pontos de monitoramento** em uma **lista paginada** para poder gerenciá-los.

    * A paginação deve exibir **10 pontos de monitoramento por página**.
    * A lista deve incluir as seguintes informações:

        * Nome da máquina
        * Tipo de máquina
        * Tipo de monitoramento
