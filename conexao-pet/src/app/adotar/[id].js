import { router, useLocalSearchParams } from 'expo-router';
import { useState } from 'react';
import { Alert, Text } from 'react-native';
import { Botao, Campo, Card, Opcoes, Tela, Vazio } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { cores } from '../../theme';

export default function FormularioAdocao() {
  const { id } = useLocalSearchParams();
  const { animais, enviarSolicitacao } = useApp();
  const animal = animais.find((a) => a.id === id);

  const [nome, setNome] = useState('');
  const [telefone, setTelefone] = useState('');
  const [moradia, setMoradia] = useState('Casa com quintal');
  const [outrosAnimais, setOutrosAnimais] = useState('Não');
  const [motivo, setMotivo] = useState('');
  const [termo, setTermo] = useState(false);
  const [erros, setErros] = useState({});

  if (!animal) return <Vazio texto="Animal não encontrado." />;

  function enviar() {
    const e = {};
    if (nome.trim().length < 3) e.nome = 'Informe seu nome completo.';
    if (telefone.replace(/\D/g, '').length < 10) e.telefone = 'Informe um telefone com DDD.';
    if (motivo.trim().length < 10) e.motivo = 'Conte um pouco mais (mín. 10 caracteres).';
    if (!termo) e.termo = 'É preciso aceitar o termo de guarda responsável.';
    setErros(e);
    if (Object.keys(e).length > 0) return;

    enviarSolicitacao(animal.id, { nome: nome.trim(), telefone, moradia, outrosAnimais, motivo: motivo.trim() });
    Alert.alert('Solicitação enviada! 🐾', `A equipe do Conexão PET vai analisar seu pedido para adotar ${animal.nome}.`);
    router.back();
  }

  return (
    <Tela>
      <Card style={{ backgroundColor: cores.primariaClara, borderColor: cores.primariaClara }}>
        <Text style={{ fontSize: 16, fontWeight: '700', color: cores.texto }}>
          {animal.emoji} Interesse em adotar {animal.nome}
        </Text>
      </Card>

      <Campo rotulo="Nome completo" value={nome} onChangeText={setNome} erro={erros.nome} placeholder="Seu nome" />
      <Campo
        rotulo="Telefone / WhatsApp"
        value={telefone}
        onChangeText={setTelefone}
        erro={erros.telefone}
        keyboardType="phone-pad"
        placeholder="(47) 90000-0000"
      />
      <Opcoes
        rotulo="Tipo de moradia"
        opcoes={['Casa com quintal', 'Casa sem quintal', 'Apartamento']}
        valor={moradia}
        onChange={setMoradia}
      />
      <Opcoes rotulo="Já possui outros animais?" opcoes={['Não', 'Sim']} valor={outrosAnimais} onChange={setOutrosAnimais} />
      <Campo
        rotulo="Por que você quer adotar?"
        value={motivo}
        onChangeText={setMotivo}
        erro={erros.motivo}
        multiline
        placeholder="Conte sobre sua rotina e sobre a família"
      />
      <Opcoes
        rotulo="Termo de guarda responsável"
        opcoes={['Li e concordo ✔']}
        valor={termo ? 'Li e concordo ✔' : null}
        onChange={() => setTermo(!termo)}
      />
      <Text style={{ color: cores.textoSuave, fontSize: 12, marginTop: -6, marginBottom: 6 }}>
        Comprometo-me a oferecer alimentação, abrigo, cuidados veterinários e a não abandonar o animal.
      </Text>
      {erros.termo ? <Text style={{ color: cores.perigo, fontSize: 12 }}>{erros.termo}</Text> : null}

      <Botao titulo="Enviar solicitação" onPress={enviar} style={{ marginTop: 14 }} />
    </Tela>
  );
}
