export const cores = {
  primaria: '#E8743B',
  primariaClara: '#FCE3D5',
  secundaria: '#1F4E5F',
  secundariaClara: '#D9E8ED',
  fundo: '#FFF8F2',
  card: '#FFFFFF',
  texto: '#2B2B2B',
  textoSuave: '#6B6B6B',
  borda: '#E6DDD5',
  sucesso: '#2E8B57',
  alerta: '#E0A100',
  perigo: '#C0392B',
};

export const corUrgencia = {
  Alta: cores.perigo,
  Média: cores.alerta,
  Baixa: cores.sucesso,
};

export const corStatus = {
  Disponível: cores.sucesso,
  'Em processo': cores.alerta,
  Adotado: cores.secundaria,
  Aberta: cores.perigo,
  'Em atendimento': cores.alerta,
  Resolvida: cores.sucesso,
  'Em análise': cores.alerta,
  Aprovada: cores.sucesso,
  Recusada: cores.perigo,
};
