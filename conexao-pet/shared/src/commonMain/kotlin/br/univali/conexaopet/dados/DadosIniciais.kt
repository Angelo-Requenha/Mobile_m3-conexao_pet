package br.univali.conexaopet.dados

// Dados fictícios usados para popular o protótipo.
// Não há back-end: tudo fica em memória enquanto o app está aberto.

val animaisIniciais = listOf(
    Animal(
        id = "a1",
        nome = "Amora",
        especie = "Cão",
        emoji = "🐶",
        idade = "2 anos",
        sexo = "Fêmea",
        porte = "Médio",
        castrado = true,
        vacinado = true,
        temperamento = "Dócil e brincalhona, se dá bem com crianças.",
        historia = "Resgatada na região central após ser atropelada. Recuperou-se totalmente e procura uma família.",
        protetor = "Lar temporário da Ana",
        local = "Itajaí - Fazenda",
        status = "Disponível",
    ),
    Animal(
        id = "a2",
        nome = "Frajola",
        especie = "Gato",
        emoji = "🐱",
        idade = "8 meses",
        sexo = "Macho",
        porte = "Pequeno",
        castrado = true,
        vacinado = true,
        temperamento = "Curioso e carinhoso. Gosta de colo.",
        historia = "Encontrado ainda filhote próximo ao campus. Foi cuidado por voluntários do programa.",
        protetor = "Voluntários Conexão PET",
        local = "Itajaí - São Vicente",
        status = "Disponível",
    ),
    Animal(
        id = "a3",
        nome = "Thor",
        especie = "Cão",
        emoji = "🐕",
        idade = "5 anos",
        sexo = "Macho",
        porte = "Grande",
        castrado = true,
        vacinado = false,
        temperamento = "Calmo, ótimo guardião. Prefere casas com quintal.",
        historia = "Foi abandonado após a mudança da antiga família. Aguarda a segunda dose da vacina.",
        protetor = "Lar temporário do Carlos",
        local = "Balneário Camboriú",
        status = "Disponível",
    ),
    Animal(
        id = "a4",
        nome = "Mel",
        especie = "Gato",
        emoji = "🐈",
        idade = "3 anos",
        sexo = "Fêmea",
        porte = "Pequeno",
        castrado = true,
        vacinado = true,
        temperamento = "Independente e tranquila. Ideal para apartamento.",
        historia = "Resgatada de uma situação de maus-tratos. Hoje é muito sociável.",
        protetor = "Voluntários Conexão PET",
        local = "Itajaí - Cordeiros",
        status = "Em processo",
    ),
    Animal(
        id = "a5",
        nome = "Pipoca",
        especie = "Cão",
        emoji = "🐩",
        idade = "1 ano",
        sexo = "Fêmea",
        porte = "Pequeno",
        castrado = false,
        vacinado = true,
        temperamento = "Agitada e alegre. Precisa de passeios diários.",
        historia = "Resgatada em uma feira de adoção. Castração agendada pelo programa.",
        protetor = "Lar temporário da Ana",
        local = "Itajaí - Fazenda",
        status = "Disponível",
    ),
)

val ocorrenciasIniciais = listOf(
    Ocorrencia(
        id = "o1",
        especie = "Cão",
        local = "Rua Uruguai, próximo ao bloco 7 do campus",
        descricao = "Cachorro mancando, aparenta estar com a pata traseira machucada.",
        urgencia = "Alta",
        status = "Aberta",
        contato = "(47) 99999-1111",
        data = "05/12/2026",
        responsavel = null,
    ),
    Ocorrencia(
        id = "o2",
        especie = "Gato",
        local = "Praça Vidal Ramos",
        descricao = "Ninhada com 4 filhotes sem a mãe por perto.",
        urgencia = "Média",
        status = "Em atendimento",
        contato = "(47) 99999-2222",
        data = "04/12/2026",
        responsavel = "Voluntária Júlia",
    ),
    Ocorrencia(
        id = "o3",
        especie = "Cão",
        local = "Av. Sete de Setembro",
        descricao = "Cão idoso e magro circulando há dias na região.",
        urgencia = "Baixa",
        status = "Resolvida",
        contato = "(47) 99999-3333",
        data = "28/11/2026",
        responsavel = "Voluntário Pedro",
    ),
)

val laresIniciais = listOf(
    Lar("l1", "Ana Souza", "Fazenda", "Ambos", capacidade = 4, ocupacao = 3, telefone = "(47) 98888-1010"),
    Lar("l2", "Carlos Lima", "Balneário Camboriú", "Cães", capacidade = 2, ocupacao = 1, telefone = "(47) 98888-2020"),
    Lar("l3", "Beatriz Rocha", "São Vicente", "Gatos", capacidade = 3, ocupacao = 0, telefone = "(47) 98888-3030"),
)

val parceiros = listOf(
    Parceiro("p1", "Clínica Veterinária (parceira)", "Clínica veterinária", "Atendimentos emergenciais com valor social."),
    Parceiro("p2", "Prefeitura - setor de bem-estar animal", "Poder público", "Mutirões de castração e microchipagem."),
    Parceiro("p3", "Pet shop (parceiro)", "Setor privado", "Ponto de coleta de ração e espaço para feiras de adoção."),
    Parceiro("p4", "Curso de Medicina Veterinária", "Comunidade acadêmica", "Apoio técnico de professores e acadêmicos."),
)

val campanhas = listOf(
    Campanha("c1", "Feira de Adoção", "13/12/2026", "Campus Itajaí - Hall do bloco 1", "🏠"),
    Campanha("c2", "Mutirão de Castração", "20/12/2026", "Centro de bem-estar animal", "💉"),
    Campanha("c3", "Palestra: Guarda responsável", "15/01/2027", "Auditório - online e presencial", "🎤"),
)

val necessidadesIniciais = listOf(
    Necessidade("n1", "Ração para cães", "kg", meta = 100, arrecadado = 62),
    Necessidade("n2", "Ração para gatos", "kg", meta = 60, arrecadado = 18),
    Necessidade("n3", "Vermífugos", "doses", meta = 40, arrecadado = 25),
    Necessidade("n4", "Cobertores", "un.", meta = 30, arrecadado = 30),
)

val solicitacoesIniciais = listOf(
    Solicitacao(
        id = "s1",
        animalId = "a4",
        nome = "Marina Alves",
        telefone = "(47) 97777-4040",
        moradia = "Apartamento",
        outrosAnimais = "Não",
        motivo = "Moro sozinha e sempre quis ter uma gata.",
        status = "Em análise",
        data = "03/12/2026",
    ),
)
