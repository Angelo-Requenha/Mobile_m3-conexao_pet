import { router } from 'expo-router';
import { useState } from 'react';
import { Alert } from 'react-native';
import { Botao, Campo, Opcoes, Tela } from '../components/ui';
import { useApp } from '../context/AppContext';

// Usada por protetores e lares temporários para divulgar animais para adoção.
export default function CadastrarAnimal() {
  const { cadastrarAnimal } = useApp();
  const [nome, setNome] = useState('');
  const [especie, setEspecie] = useState('Cão');
  const [sexo, setSexo] = useState('Fêmea');
  const [porte, setPorte] = useState('Médio');
  const [idade, setIdade] = useState('');
  const [castrado, setCastrado] = useState('Sim');
  const [vacinado, setVacinado] = useState('Sim');
  const [temperamento, setTemperamento] = useState('');
  const [historia, setHistoria] = useState('');
  const [protetor, setProtetor] = useState('');
  const [local, setLocal] = useState('');
  const [erros, setErros] = useState({});

  function salvar() {
    const e = {};
    if (!nome.trim()) e.nome = 'Informe o nome do animal.';
    if (!idade.trim()) e.idade = 'Informe a idade aproximada.';
    if (!protetor.trim()) e.protetor = 'Informe quem está cuidando do animal.';
    if (!local.trim()) e.local = 'Informe a cidade/bairro.';
    setErros(e);
    if (Object.keys(e).length > 0) return;

    cadastrarAnimal({
      nome: nome.trim(),
      especie,
      sexo,
      porte,
      idade: idade.trim(),
      castrado: castrado === 'Sim',
      vacinado: vacinado === 'Sim',
      temperamento: temperamento.trim() || 'Não informado.',
      historia: historia.trim() || 'Não informada.',
      protetor: protetor.trim(),
      local: local.trim(),
    });
    Alert.alert('Animal cadastrado!', `${nome.trim()} já aparece na lista de adoção.`);
    router.back();
  }

  return (
    <Tela>
      <Campo rotulo="Nome" value={nome} onChangeText={setNome} erro={erros.nome} placeholder="Ex.: Bolinha" />
      <Opcoes rotulo="Espécie" opcoes={['Cão', 'Gato']} valor={especie} onChange={setEspecie} />
      <Opcoes rotulo="Sexo" opcoes={['Fêmea', 'Macho']} valor={sexo} onChange={setSexo} />
      <Opcoes rotulo="Porte" opcoes={['Pequeno', 'Médio', 'Grande']} valor={porte} onChange={setPorte} />
      <Campo rotulo="Idade aproximada" value={idade} onChangeText={setIdade} erro={erros.idade} placeholder="Ex.: 2 anos" />
      <Opcoes rotulo="Castrado?" opcoes={['Sim', 'Não']} valor={castrado} onChange={setCastrado} />
      <Opcoes rotulo="Vacinado?" opcoes={['Sim', 'Não']} valor={vacinado} onChange={setVacinado} />
      <Campo rotulo="Temperamento" value={temperamento} onChangeText={setTemperamento} multiline placeholder="Como ele se comporta?" />
      <Campo rotulo="História do resgate" value={historia} onChangeText={setHistoria} multiline placeholder="Como foi encontrado?" />
      <Campo rotulo="Responsável / lar temporário" value={protetor} onChangeText={setProtetor} erro={erros.protetor} />
      <Campo rotulo="Localização" value={local} onChangeText={setLocal} erro={erros.local} placeholder="Cidade - bairro" />
      <Botao titulo="Cadastrar para adoção" onPress={salvar} />
    </Tela>
  );
}
