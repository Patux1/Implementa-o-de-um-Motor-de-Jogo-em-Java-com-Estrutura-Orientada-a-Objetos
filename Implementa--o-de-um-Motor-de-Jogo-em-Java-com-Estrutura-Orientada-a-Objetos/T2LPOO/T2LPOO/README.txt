

DESCRIÇÃO DAS ATIVIDADES IMPLEMENTADAS:

A1 - Criação e operações de um jogo: COMPLETAMENTE IMPLEMENTADA
- Criação de jogo com cena "Main Scene" padrão
- Adição de novas cenas à lista de cenas
- Escrita de cena em arquivo
- Leitura de cena de arquivo
- Remoção de cena da lista por nome
- Remoção de todas as cenas
- Obtenção de cena por nome
- Atravessamento da lista de cenas
- Exibição do jogo

A2 - Criação e operações de uma cena: COMPLETAMENTE IMPLEMENTADA
- Criação de cena com três objetos padrão (Cube com Mesh, Light com Light, Main Camera com Camera)
- Obtenção e alteração do nome da cena
- Adição de novo objeto de jogo à lista
- Remoção de objeto de jogo por nome
- Remoção de todos os objetos de jogo
- Obtenção de objeto de jogo por nome
- Atravessamento da lista de objetos
- Exibição da cena

A3 - Criação e operações de um objeto de jogo: COMPLETAMENTE IMPLEMENTADA
- Criação de objeto vazio com componente Transform obrigatório
- Obtenção e alteração do nome do objeto
- Adição de novo objeto filho
- Remoção de objeto filho por nome
- Remoção de todos os objetos filhos
- Obtenção de objeto filho por nome
- Atravessamento da lista de objetos filhos
- Adição de componente (sem duplicatas do mesmo tipo)
- Remoção de componente por nome da classe (exceto Transform)
- Remoção de todos os componentes (exceto Transform)
- Obtenção de componente por nome da classe
- Atravessamento da lista de componentes
- Exibição do objeto de jogo

A4 - Criação e operações de componentes: COMPLETAMENTE IMPLEMENTADA
- Obtenção do nome da classe do componente
- Inspeção do componente
- Transform com atributos: posição (Vector3D), rotação (Vector3D), escala (double)
- Mesh com atributos: nome da malha (String), nome do material (String)
- Light com atributos: tipo (pontual/direcional), cor RGB (int, int, int)
- Camera com atributos: tipo de projeção (perspectiva/paralela), ângulo de vista (double), distâncias dos planos de recorte (double, double)

A5 - Aplicação de teste: COMPLETAMENTE IMPLEMENTADA
- Motor de jogos com métodos para criação, edição e exibição
- Teste de criação e exibição do jogo padrão
- Edição do jogo (adição/remoção de cenas, objetos e componentes)
- Salvamento de jogo em arquivo
- Remoção do jogo e carregamento do arquivo
- Log de todas as operações efetuadas
- Teste de todas as funcionalidades descritas