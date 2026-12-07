import { router } from 'expo-router';
import { useState } from 'react';
import { StyleSheet, Text, TextInput, View } from 'react-native';
import { Botao, Card, Opcoes, Selo, Tela, Vazio } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { cores } from '../../theme';

export default function Adocao() {
  const { animais, solicitacoes } = useApp();
  const [especie, setEspecie] = useState('Todos');
  const [porte, setPorte] = useState('Qualquer');
  const [busca, setBusca] = useState('');
  const [mostrarAdotados, setMostrarAdotados] = useState(false);

  const pendentes = solicitacoes.filter((s) => s.status === 'Em análise').length;

  const lista = animais.filter((a) => {
    if (!mostrarAdotados && a.status === 'Adotado') return false;
    if (especie === 'Cães' && a.especie !== 'Cão') return false;
    if (especie === 'Gatos' && a.especie !== 'Gato') return false;
    if (porte !== 'Qualquer' && a.porte !== porte) return false;
    if (busca && !a.nome.toLowerCase().includes(busca.toLowerCase())) return false;
    return true;
  });

  return (
    <Tela>
      <TextInput
        style={styles.busca}
        placeholder="🔍 Buscar pelo nome"
        placeholderTextColor="#A09890"
        value={busca}
        onChangeText={setBusca}
      />
      <Opcoes opcoes={['Todos', 'Cães', 'Gatos']} valor={especie} onChange={setEspecie} />
      <Opcoes
        rotulo="Porte"
        opcoes={['Qualquer', 'Pequeno', 'Médio', 'Grande']}
        valor={porte}
        onChange={setPorte}
      />
      <Opcoes
        opcoes={['Ocultar adotados', 'Mostrar adotados']}
        valor={mostrarAdotados ? 'Mostrar adotados' : 'Ocultar adotados'}
        onChange={(v) => setMostrarAdotados(v === 'Mostrar adotados')}
      />

      <View style={styles.acoes}>
        <Botao titulo="＋ Cadastrar animal" variante="contorno" style={{ flex: 1 }} onPress={() => router.push('/cadastrar-animal')} />
        <Botao
          titulo={`📋 Solicitações${pendentes ? ` (${pendentes})` : ''}`}
          variante="secundario"
          style={{ flex: 1 }}
          onPress={() => router.push('/solicitacoes')}
        />
      </View>

      <Text style={styles.contagem}>{lista.length} animal(is) encontrado(s)</Text>

      {lista.length === 0 ? <Vazio texto="Nenhum animal encontrado com esses filtros." /> : null}

      {lista.map((a) => (
        <Card key={a.id} style={styles.item} onPress={() => router.push(`/animal/${a.id}`)}>
          <View style={styles.avatar}>
            <Text style={{ fontSize: 34 }}>{a.emoji}</Text>
          </View>
          <View style={{ flex: 1 }}>
            <View style={styles.linha}>
              <Text style={styles.nome}>{a.nome}</Text>
              <Selo texto={a.status} />
            </View>
            <Text style={styles.info}>
              {a.especie} · {a.sexo} · {a.idade} · Porte {a.porte.toLowerCase()}
            </Text>
            <Text style={styles.info}>📍 {a.local}</Text>
          </View>
        </Card>
      ))}
    </Tela>
  );
}

const styles = StyleSheet.create({
  busca: {
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: cores.borda,
    borderRadius: 12,
    paddingHorizontal: 14,
    paddingVertical: 10,
    fontSize: 15,
    marginBottom: 12,
  },
  acoes: { flexDirection: 'row', gap: 10, marginBottom: 6 },
  contagem: { color: cores.textoSuave, marginVertical: 10 },
  item: { flexDirection: 'row', alignItems: 'center' },
  avatar: {
    width: 62,
    height: 62,
    borderRadius: 31,
    backgroundColor: cores.primariaClara,
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: 12,
  },
  linha: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 4 },
  nome: { fontSize: 17, fontWeight: '700', color: cores.texto },
  info: { color: cores.textoSuave, fontSize: 13, marginTop: 2 },
});
