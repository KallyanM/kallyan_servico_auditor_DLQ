## Justificativa da Arquitetura Escolhida

A Arquitetura Hexagonal foi escolhida por permitir uma separação clara entre as regras de negócio e as partes externas da aplicação, como controllers e persistência no banco de dados.

Com essa estrutura, o domínio do sistema permanece independente de frameworks e tecnologias específicas, mantendo as regras de negócio centralizadas e protegidas. Isso reduz o acoplamento entre as camadas e facilita a organização do projeto.

Além disso, essa arquitetura torna a manutenção mais simples e segura, pois mudanças externas, como trocar o banco de dados ou criar novas formas de entrada, podem ser feitas sem alterar o núcleo da aplicação.

Outro ponto importante é a facilidade para testes, já que a lógica de negócio pode ser validada isoladamente, sem depender da infraestrutura.

Neste projeto, a Arquitetura Hexagonal foi adotada para manter o módulo de Pessoa seguindo o mesmo padrão do módulo de Produto, garantindo maior organização, reutilização de estrutura e proteção das regras de negócio no domínio.