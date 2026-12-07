// Dados fictícios usados para popular o protótipo.
// Não há back-end: tudo fica em memória enquanto o app está aberto.

export const animaisIniciais = [
  {
    id: 'a1',
    nome: 'Amora',
    especie: 'Cão',
    emoji: '🐶',
    idade: '2 anos',
    sexo: 'Fêmea',
    porte: 'Médio',
    castrado: true,
    vacinado: true,
    temperamento: 'Dócil e brincalhona, se dá bem com crianças.',
    historia: 'Resgatada na região central após ser atropelada. Recuperou-se totalmente e procura uma família.',
    protetor: 'Lar temporário da Ana',
    local: 'Itajaí - Fazenda',
    status: 'Disponível',
  },
  {
    id: 'a2',
    nome: 'Frajola',
    especie: 'Gato',
    emoji: '🐱',
    idade: '8 meses',
    sexo: 'Macho',
    porte: 'Pequeno',
    castrado: true,
    vacinado: true,
    temperamento: 'Curioso e carinhoso. Gosta de colo.',
    historia: 'Encontrado ainda filhote próximo ao campus. Foi cuidado por voluntários do programa.',
    protetor: 'Voluntários Conexão PET',
    local: 'Itajaí - São Vicente',
    status: 'Disponível',
  },
  {
    id: 'a3',
    nome: 'Thor',
    especie: 'Cão',
    emoji: '🐕',
    idade: '5 anos',
    sexo: 'Macho',
    porte: 'Grande',
    castrado: true,
    vacinado: false,
    temperamento: 'Calmo, ótimo guardião. Prefere casas com quintal.',
    historia: 'Foi abandonado após a mudança da antiga família. Aguarda a segunda dose da vacina.',
    protetor: 'Lar temporário do Carlos',
    local: 'Balneário Camboriú',
    status: 'Disponível',
  },
  {
    id: 'a4',
    nome: 'Mel',
    especie: 'Gato',
    emoji: '🐈',
    idade: '3 anos',
    sexo: 'Fêmea',
    porte: 'Pequeno',
    castrado: true,
    vacinado: true,
    temperamento: 'Independente e tranquila. Ideal para apartamento.',
    historia: 'Resgatada de uma situação de maus-tratos. Hoje é muito sociável.',
    protetor: 'Voluntários Conexão PET',
    local: 'Itajaí - Cordeiros',
    status: 'Em processo',
  },
  {
    id: 'a5',
    nome: 'Pipoca',
    especie: 'Cão',
    emoji: '🐩',
    idade: '1 ano',
    sexo: 'Fêmea',
    porte: 'Pequeno',
    castrado: false,
    vacinado: true,
    temperamento: 'Agitada e alegre. Precisa de passeios diários.',
    historia: 'Resgatada em uma feira de adoção. Castração agendada pelo programa.',
    protetor: 'Lar temporário da Ana',
    local: 'Itajaí - Fazenda',
    status: 'Disponível',
  },
];

export const ocorrenciasIniciais = [
  {
    id: 'o1',
    especie: 'Cão',
    local: 'Rua Uruguai, próximo ao bloco 7 do campus',
    descricao: 'Cachorro mancando, aparenta estar com a pata traseira machucada.',
    urgencia: 'Alta',
    status: 'Aberta',
    contato: '(47) 99999-1111',
    data: '05/12/2026',
    responsavel: null,
  },
  {
    id: 'o2',
    especie: 'Gato',
    local: 'Praça Vidal Ramos',
    descricao: 'Ninhada com 4 filhotes sem a mãe por perto.',
    urgencia: 'Média',
    status: 'Em atendimento',
    contato: '(47) 99999-2222',
    data: '04/12/2026',
    responsavel: 'Voluntária Júlia',
  },
  {
    id: 'o3',
    especie: 'Cão',
    local: 'Av. Sete de Setembro',
    descricao: 'Cão idoso e magro circulando há dias na região.',
    urgencia: 'Baixa',
    status: 'Resolvida',
    contato: '(47) 99999-3333',
    data: '28/11/2026',
    responsavel: 'Voluntário Pedro',
  },
];

export const laresIniciais = [
  { id: 'l1', nome: 'Ana Souza', bairro: 'Fazenda', aceita: 'Ambos', capacidade: 4, ocupacao: 3, telefone: '(47) 98888-1010' },
  { id: 'l2', nome: 'Carlos Lima', bairro: 'Balneário Camboriú', aceita: 'Cães', capacidade: 2, ocupacao: 1, telefone: '(47) 98888-2020' },
  { id: 'l3', nome: 'Beatriz Rocha', bairro: 'São Vicente', aceita: 'Gatos', capacidade: 3, ocupacao: 0, telefone: '(47) 98888-3030' },
];

export const parceiros = [
  { id: 'p1', nome: 'Clínica Veterinária (parceira)', tipo: 'Clínica veterinária', descricao: 'Atendimentos emergenciais com valor social.' },
  { id: 'p2', nome: 'Prefeitura - setor de bem-estar animal', tipo: 'Poder público', descricao: 'Mutirões de castração e microchipagem.' },
  { id: 'p3', nome: 'Pet shop (parceiro)', tipo: 'Setor privado', descricao: 'Ponto de coleta de ração e espaço para feiras de adoção.' },
  { id: 'p4', nome: 'Curso de Medicina Veterinária', tipo: 'Comunidade acadêmica', descricao: 'Apoio técnico de professores e acadêmicos.' },
];

export const campanhas = [
  { id: 'c1', titulo: 'Feira de Adoção', data: '13/12/2026', local: 'Campus Itajaí - Hall do bloco 1', emoji: '🏠' },
  { id: 'c2', titulo: 'Mutirão de Castração', data: '20/12/2026', local: 'Centro de bem-estar animal', emoji: '💉' },
  { id: 'c3', titulo: 'Palestra: Guarda responsável', data: '15/01/2027', local: 'Auditório - online e presencial', emoji: '🎤' },
];

export const necessidadesIniciais = [
  { id: 'n1', item: 'Ração para cães', unidade: 'kg', meta: 100, arrecadado: 62 },
  { id: 'n2', item: 'Ração para gatos', unidade: 'kg', meta: 60, arrecadado: 18 },
  { id: 'n3', item: 'Vermífugos', unidade: 'doses', meta: 40, arrecadado: 25 },
  { id: 'n4', item: 'Cobertores', unidade: 'un.', meta: 30, arrecadado: 30 },
];

export const solicitacoesIniciais = [
  {
    id: 's1',
    animalId: 'a4',
    nome: 'Marina Alves',
    telefone: '(47) 97777-4040',
    moradia: 'Apartamento',
    outrosAnimais: 'Não',
    motivo: 'Moro sozinha e sempre quis ter uma gata.',
    status: 'Em análise',
    data: '03/12/2026',
  },
];
