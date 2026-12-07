import { router, useLocalSearchParams } from 'expo-router';
import { StyleSheet, Text, View } from 'react-native';
import { Botao, Card, Selo, Tela, Titulo, Vazio } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { cores } from '../../theme';

export default function DetalheAnimal() {
  const { id } = useLocalSearchParams();
  const { animais, solicitacoes } = useApp();
  const animal = animais.find((a) => a.id === id);

  if (!animal) return <Vazio texto="Animal não encontrado." />;

  const interessados = solicitacoes.filter((s) => s.animalId === id && s.status === 'Em análise').length;

  return (
    <Tela>
      <View style={styles.topo}>
        <Text style={{ fontSize: 80 }}>{animal.emoji}</Text>
        <Text style={styles.nome}>{animal.nome}</Text>
        <Selo texto={animal.status} style={{ alignSelf: 'center' }} />
      </View>

      <View style={styles.grade}>
        <Info rotulo="Espécie" valor={animal.especie} />
        <Info rotulo="Sexo" valor={animal.sexo} />
        <Info rotulo="Idade" valor={animal.idade} />
        <Info rotulo="Porte" valor={animal.porte} />
        <Info rotulo="Castrado" valor={animal.castrado ? 'Sim ✅' : 'Não ❌'} />
        <Info rotulo="Vacinado" valor={animal.vacinado ? 'Sim ✅' : 'Pendente ⏳'} />
      </View>

      <Titulo>Temperamento</Titulo>
      <Card>
        <Text style={styles.texto}>{animal.temperamento}</Text>
      </Card>

      <Titulo>História</Titulo>
      <Card>
        <Text style={styles.texto}>{animal.historia}</Text>
      </Card>

      <Card style={{ backgroundColor: cores.secundariaClara, borderColor: cores.secundariaClara }}>
        <Text style={styles.texto}>🏡 Sob cuidados de: {animal.protetor}</Text>
        <Text style={styles.texto}>📍 {animal.local}</Text>
        {interessados > 0 ? (
          <Text style={[styles.texto, { marginTop: 6 }]}>👥 {interessados} solicitação(ões) em análise</Text>
        ) : null}
      </Card>

      {animal.status === 'Adotado' ? (
        <Text style={styles.adotado}>🎉 {animal.nome} já encontrou um lar!</Text>
      ) : (
        <Botao titulo={`Quero adotar ${animal.nome}`} onPress={() => router.push(`/adotar/${animal.id}`)} />
      )}
      <Text style={styles.aviso}>
        A adoção é gratuita e responsável: a equipe do Conexão PET entra em contato para uma entrevista antes da entrega
        do animal.
      </Text>
    </Tela>
  );
}

function Info({ rotulo, valor }) {
  return (
    <View style={styles.info}>
      <Text style={styles.infoRotulo}>{rotulo}</Text>
      <Text style={styles.infoValor}>{valor}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  topo: { alignItems: 'center', marginBottom: 16, gap: 6 },
  nome: { fontSize: 26, fontWeight: '800', color: cores.secundaria },
  grade: { flexDirection: 'row', flexWrap: 'wrap', justifyContent: 'space-between' },
  info: {
    width: '31%',
    backgroundColor: '#fff',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: cores.borda,
    padding: 8,
    marginBottom: 8,
    alignItems: 'center',
  },
  infoRotulo: { fontSize: 11, color: cores.textoSuave },
  infoValor: { fontSize: 14, fontWeight: '700', color: cores.texto, marginTop: 2 },
  texto: { fontSize: 14, lineHeight: 21, color: cores.texto },
  adotado: { textAlign: 'center', fontSize: 16, fontWeight: '700', color: cores.sucesso, marginVertical: 10 },
  aviso: { fontSize: 12, color: cores.textoSuave, textAlign: 'center', marginTop: 12 },
});
