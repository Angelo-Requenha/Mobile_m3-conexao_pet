import { router } from 'expo-router';
import { useState } from 'react';
import { Alert, Text } from 'react-native';
import { Botao, Campo, Opcoes, Tela } from '../components/ui';
import { useApp } from '../context/AppContext';
import { cores } from '../theme';

export default function NovaOcorrencia() {
  const { registrarOcorrencia } = useApp();
  const [especie, setEspecie] = useState('Cão');
  const [urgencia, setUrgencia] = useState('Média');
  const [local, setLocal] = useState('');
  const [descricao, setDescricao] = useState('');
  const [contato, setContato] = useState('');
  const [erros, setErros] = useState({});

  function enviar() {
    const e = {};
    if (local.trim().length < 5) e.local = 'Descreva o local com mais detalhes.';
    if (descricao.trim().length < 10) e.descricao = 'Descreva a situação do animal (mín. 10 caracteres).';
    setErros(e);
    if (Object.keys(e).length > 0) return;

    registrarOcorrencia({
      especie,
      urgencia,
      local: local.trim(),
      descricao: descricao.trim(),
      contato: contato.trim() || 'Não informado',
    });
    Alert.alert('Ocorrência registrada', 'Obrigado! Os voluntários foram avisados.');
    router.back();
  }

  return (
    <Tela>
      <Opcoes rotulo="Qual animal?" opcoes={['Cão', 'Gato', 'Outro']} valor={especie} onChange={setEspecie} />
      <Opcoes rotulo="Urgência" opcoes={['Alta', 'Média', 'Baixa']} valor={urgencia} onChange={setUrgencia} />
      <Text style={{ color: cores.textoSuave, fontSize: 12, marginTop: -6, marginBottom: 12 }}>
        Alta: ferido, atropelado ou em perigo imediato. Média: filhotes ou animal debilitado. Baixa: animal saudável
        em situação de rua.
      </Text>
      <Campo
        rotulo="Onde ele está?"
        value={local}
        onChangeText={setLocal}
        erro={erros.local}
        placeholder="Rua, número ou ponto de referência"
      />
      <Campo
        rotulo="O que está acontecendo?"
        value={descricao}
        onChangeText={setDescricao}
        erro={erros.descricao}
        multiline
        placeholder="Ex.: cachorro mancando, parece machucado"
      />
      <Campo
        rotulo="Seu contato (opcional)"
        value={contato}
        onChangeText={setContato}
        keyboardType="phone-pad"
        placeholder="(47) 90000-0000"
      />
      <Botao titulo="Enviar ocorrência" onPress={enviar} />
    </Tela>
  );
}
