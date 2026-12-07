import { createContext, useContext, useState } from 'react';
import {
  animaisIniciais,
  ocorrenciasIniciais,
  laresIniciais,
  necessidadesIniciais,
  solicitacoesIniciais,
} from '../data/dadosIniciais';

// Estado global do app, mantido apenas em memória (sem back-end).
const AppContext = createContext(null);

const hoje = () => new Date().toLocaleDateString('pt-BR');
let contador = 100;
const novoId = (prefixo) => `${prefixo}${++contador}`;

export function AppProvider({ children }) {
  const [animais, setAnimais] = useState(animaisIniciais);
  const [ocorrencias, setOcorrencias] = useState(ocorrenciasIniciais);
  const [lares, setLares] = useState(laresIniciais);
  const [necessidades, setNecessidades] = useState(necessidadesIniciais);
  const [solicitacoes, setSolicitacoes] = useState(solicitacoesIniciais);

  // ---------- Adoção ----------
  function cadastrarAnimal(dados) {
    const emoji = dados.especie === 'Gato' ? '🐱' : '🐶';
    setAnimais((lista) => [{ ...dados, id: novoId('a'), emoji, status: 'Disponível' }, ...lista]);
  }

  function enviarSolicitacao(animalId, dados) {
    setSolicitacoes((lista) => [
      { ...dados, id: novoId('s'), animalId, status: 'Em análise', data: hoje() },
      ...lista,
    ]);
    setAnimais((lista) =>
      lista.map((a) => (a.id === animalId && a.status === 'Disponível' ? { ...a, status: 'Em processo' } : a))
    );
  }

  function avaliarSolicitacao(id, aprovada) {
    const solicitacao = solicitacoes.find((s) => s.id === id);
    if (!solicitacao) return;
    const novoStatus = aprovada ? 'Aprovada' : 'Recusada';
    const outras = solicitacoes.filter(
      (s) => s.animalId === solicitacao.animalId && s.id !== id && s.status === 'Em análise'
    );

    setSolicitacoes((lista) =>
      lista.map((s) => {
        if (s.id === id) return { ...s, status: novoStatus };
        // Se o animal foi adotado, as demais solicitações para ele são encerradas.
        if (aprovada && s.animalId === solicitacao.animalId && s.status === 'Em análise') {
          return { ...s, status: 'Recusada' };
        }
        return s;
      })
    );

    setAnimais((lista) =>
      lista.map((a) => {
        if (a.id !== solicitacao.animalId) return a;
        if (aprovada) return { ...a, status: 'Adotado' };
        // Recusada e sem outras solicitações pendentes: volta a ficar disponível.
        return outras.length === 0 ? { ...a, status: 'Disponível' } : a;
      })
    );
  }

  // ---------- Resgate / emergências ----------
  function registrarOcorrencia(dados) {
    setOcorrencias((lista) => [
      { ...dados, id: novoId('o'), status: 'Aberta', data: hoje(), responsavel: null },
      ...lista,
    ]);
  }

  function assumirOcorrencia(id, responsavel) {
    setOcorrencias((lista) =>
      lista.map((o) => (o.id === id ? { ...o, status: 'Em atendimento', responsavel } : o))
    );
  }

  function resolverOcorrencia(id) {
    setOcorrencias((lista) => lista.map((o) => (o.id === id ? { ...o, status: 'Resolvida' } : o)));
  }

  // ---------- Rede de apoio ----------
  function cadastrarLar(dados) {
    setLares((lista) => [...lista, { ...dados, id: novoId('l'), ocupacao: 0 }]);
  }

  function alterarOcupacao(id, delta) {
    setLares((lista) =>
      lista.map((l) =>
        l.id === id ? { ...l, ocupacao: Math.min(l.capacidade, Math.max(0, l.ocupacao + delta)) } : l
      )
    );
  }

  function registrarDoacao(id, quantidade) {
    setNecessidades((lista) =>
      lista.map((n) => (n.id === id ? { ...n, arrecadado: n.arrecadado + quantidade } : n))
    );
  }

  const valor = {
    animais,
    ocorrencias,
    lares,
    necessidades,
    solicitacoes,
    cadastrarAnimal,
    enviarSolicitacao,
    avaliarSolicitacao,
    registrarOcorrencia,
    assumirOcorrencia,
    resolverOcorrencia,
    cadastrarLar,
    alterarOcupacao,
    registrarDoacao,
  };

  return <AppContext.Provider value={valor}>{children}</AppContext.Provider>;
}

export function useApp() {
  const ctx = useContext(AppContext);
  if (!ctx) throw new Error('useApp deve ser usado dentro de <AppProvider>');
  return ctx;
}
