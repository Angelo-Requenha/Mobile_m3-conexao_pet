import { router } from 'expo-router';
import { useState } from 'react';
import { Alert } from 'react-native';
import { Botao, Campo, Opcoes, Tela } from '../components/ui';
import { useApp } from '../context/AppContext';

export default function CadastrarLar() {
  const { cadastrarLar } = useApp();
  const [nome, setNome] = useState('');
  const [bairro, setBairro] = useState('');
  const [telefone, setTelefone] = useState('');
  const [aceita, setAceita] = useState('Ambos');
  const [capacidade, setCapacidade] = useState('1');
  const [erros, setErros] = useState({});

  function salvar() {
    const e = {};
    const cap = parseInt(capacidade, 10);
    if (nome.trim().length < 3) e.nome = 'Informe seu nome.';
    if (!bairro.trim()) e.bairro = 'Informe o bairro ou cidade.';
    if (telefone.replace(/\D/g, '').length < 10) e.telefone = 'Informe um telefone com DDD.';
    if (!cap || cap < 1 || cap > 10) e.capacidade = 'Informe um número entre 1 e 10.';
    setErros(e);
    if (Object.keys(e).length > 0) return;

    cadastrarLar({ nome: nome.trim(), bairro: bairro.trim(), telefone, aceita, capacidade: cap });
    Alert.alert('Cadastro realizado! 🏡', 'Obrigado por abrir as portas da sua casa. A equipe entrará em contato.');
    router.back();
  }

  return (
    <Tela>
      <Campo rotulo="Nome" value={nome} onChangeText={setNome} erro={erros.nome} />
      <Campo rotulo="Bairro / cidade" value={bairro} onChangeText={setBairro} erro={erros.bairro} />
      <Campo
        rotulo="Telefone / WhatsApp"
        value={telefone}
        onChangeText={setTelefone}
        erro={erros.telefone}
        keyboardType="phone-pad"
        placeholder="(47) 90000-0000"
      />
      <Opcoes rotulo="Pode acolher" opcoes={['Cães', 'Gatos', 'Ambos']} valor={aceita} onChange={setAceita} />
      <Campo
        rotulo="Quantos animais ao mesmo tempo?"
        value={capacidade}
        onChangeText={(t) => setCapacidade(t.replace(/\D/g, ''))}
        erro={erros.capacidade}
        keyboardType="numeric"
      />
      <Botao titulo="Cadastrar lar temporário" onPress={salvar} />
    </Tela>
  );
}
