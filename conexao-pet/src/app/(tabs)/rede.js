import { router, useLocalSearchParams } from 'expo-router';
import { useEffect, useState } from 'react';
import { Alert, Pressable, StyleSheet, Text, TextInput, View } from 'react-native';
import { BarraProgresso, Botao, Card, Opcoes, Selo, Tela } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { parceiros } from '../../data/dadosIniciais';
import { cores } from '../../theme';

const ABAS = ['Lares temporários', 'Doações', 'Parceiros'];

export default function Rede() {
  // Permite abrir direto em uma aba, ex.: /rede?aba=Doações (usado pelo atalho "Doar itens").
  const params = useLocalSearchParams();
  const [aba, setAba] = useState(ABAS.includes(params.aba) ? params.aba : ABAS[0]);

  // A aba pode já estar montada quando o atalho é usado: acompanha o parâmetro.
  useEffect(() => {
    if (ABAS.includes(params.aba)) setAba(params.aba);
  }, [params.aba]);

  return (
    <Tela>
      <Opcoes opcoes={ABAS} valor={aba} onChange={setAba} />
      {aba === 'Lares temporários' ? <Lares /> : null}
      {aba === 'Doações' ? <Doacoes /> : null}
      {aba === 'Parceiros' ? <Parceiros /> : null}
    </Tela>
  );
}

function Lares() {
  const { lares, alterarOcupacao } = useApp();
  return (
    <View>
      <Text style={styles.intro}>
        Lares temporários acolhem animais resgatados até que encontrem uma família definitiva.
      </Text>
      <Botao titulo="🏡 Quero ser lar temporário" onPress={() => router.push('/cadastrar-lar')} style={{ marginBottom: 14 }} />
      {lares.map((l) => {
        const livre = l.capacidade - l.ocupacao;
        return (
          <Card key={l.id}>
            <View style={styles.linha}>
              <Text style={styles.nome}>{l.nome}</Text>
              <Selo texto={livre > 0 ? `${livre} vaga(s)` : 'Lotado'} cor={livre > 0 ? cores.sucesso : cores.perigo} />
            </View>
            <Text style={styles.suave}>📍 {l.bairro} · Aceita: {l.aceita}</Text>
            <Text style={styles.suave}>📞 {l.telefone}</Text>
            <BarraProgresso valor={l.ocupacao} total={l.capacidade} cor={cores.secundaria} />
            <View style={styles.ocupacao}>
              <Text style={styles.suave}>
                Ocupação: {l.ocupacao}/{l.capacidade}
              </Text>
              <View style={{ flexDirection: 'row', gap: 8 }}>
                <BotaoMini texto="−" onPress={() => alterarOcupacao(l.id, -1)} />
                <BotaoMini texto="+" onPress={() => alterarOcupacao(l.id, +1)} />
              </View>
            </View>
          </Card>
        );
      })}
    </View>
  );
}

function Doacoes() {
  const { necessidades, registrarDoacao } = useApp();
  const [quantidades, setQuantidades] = useState({});

  function doar(n) {
    const qtd = parseInt(quantidades[n.id], 10);
    if (!qtd || qtd <= 0) {
      Alert.alert('Quantidade inválida', 'Informe quanto você vai doar.');
      return;
    }
    registrarDoacao(n.id, qtd);
    setQuantidades({ ...quantidades, [n.id]: '' });
    Alert.alert('Obrigado! 💛', `Sua doação de ${qtd} ${n.unidade} de ${n.item.toLowerCase()} foi registrada.`);
  }

  return (
    <View>
      <Text style={styles.intro}>
        Itens que o programa mais precisa no momento. Entregue no ponto de coleta do campus Itajaí e registre aqui.
      </Text>
      {necessidades.map((n) => {
        const completo = n.arrecadado >= n.meta;
        return (
          <Card key={n.id}>
            <View style={styles.linha}>
              <Text style={styles.nome}>{n.item}</Text>
              {completo ? <Selo texto="Meta atingida" cor={cores.sucesso} /> : null}
            </View>
            <Text style={styles.suave}>
              {n.arrecadado} de {n.meta} {n.unidade}
            </Text>
            <BarraProgresso valor={n.arrecadado} total={n.meta} cor={completo ? cores.sucesso : cores.primaria} />
            <View style={styles.doar}>
              <TextInput
                style={styles.inputQtd}
                keyboardType="numeric"
                placeholder="Qtd."
                placeholderTextColor="#A09890"
                value={quantidades[n.id] ?? ''}
                onChangeText={(t) => setQuantidades({ ...quantidades, [n.id]: t.replace(/\D/g, '') })}
              />
              <Botao titulo="Registrar doação" variante="contorno" style={{ flex: 1, marginTop: 0 }} onPress={() => doar(n)} />
            </View>
          </Card>
        );
      })}
    </View>
  );
}

function Parceiros() {
  return (
    <View>
      <Text style={styles.intro}>
        O Conexão PET atua em parceria com o poder público, o setor privado e a comunidade acadêmica.
      </Text>
      {parceiros.map((p) => (
        <Card key={p.id}>
          <Selo texto={p.tipo} />
          <Text style={[styles.nome, { marginTop: 8 }]}>{p.nome}</Text>
          <Text style={styles.suave}>{p.descricao}</Text>
        </Card>
      ))}
    </View>
  );
}

function BotaoMini({ texto, onPress }) {
  return (
    <Pressable onPress={onPress} style={({ pressed }) => [styles.mini, pressed && { opacity: 0.5 }]}>
      <Text style={styles.miniTexto}>{texto}</Text>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  intro: { color: cores.textoSuave, lineHeight: 20, marginBottom: 12 },
  linha: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 4 },
  nome: { fontSize: 16, fontWeight: '700', color: cores.texto },
  suave: { color: cores.textoSuave, fontSize: 13, marginTop: 3 },
  ocupacao: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginTop: 8 },
  mini: {
    width: 34,
    height: 34,
    borderRadius: 17,
    borderWidth: 1.5,
    borderColor: cores.secundaria,
    alignItems: 'center',
    justifyContent: 'center',
  },
  miniTexto: { fontSize: 18, fontWeight: '700', color: cores.secundaria },
  doar: { flexDirection: 'row', gap: 10, marginTop: 12, alignItems: 'center' },
  inputQtd: {
    width: 80,
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: cores.borda,
    borderRadius: 10,
    paddingHorizontal: 10,
    paddingVertical: 10,
    fontSize: 15,
  },
});
