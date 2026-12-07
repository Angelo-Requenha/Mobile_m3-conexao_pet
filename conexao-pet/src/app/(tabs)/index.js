import { router } from 'expo-router';
import { Linking, Pressable, StyleSheet, Text, View } from 'react-native';
import { Card, Tela, Titulo } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { campanhas } from '../../data/dadosIniciais';
import { cores } from '../../theme';

export default function Inicio() {
  const { animais, ocorrencias, lares } = useApp();

  const disponiveis = animais.filter((a) => a.status === 'Disponível').length;
  const abertas = ocorrencias.filter((o) => o.status !== 'Resolvida').length;
  const vagas = lares.reduce((soma, l) => soma + (l.capacidade - l.ocupacao), 0);

  const atalhos = [
    { emoji: '🚨', texto: 'Reportar animal em risco', rota: '/nova-ocorrencia', cor: cores.perigo },
    { emoji: '🐾', texto: 'Quero adotar', rota: '/adocao', cor: cores.primaria },
    { emoji: '🏡', texto: 'Ser lar temporário', rota: '/cadastrar-lar', cor: cores.secundaria },
    { emoji: '🎁', texto: 'Doar itens', rota: '/rede?aba=Doações', cor: cores.sucesso },
  ];

  return (
    <Tela>
      <View style={styles.banner}>
        <Text style={styles.bannerTitulo}>Juntos pelo bem-estar animal 🐶🐱</Text>
        <Text style={styles.bannerTexto}>
          Programa institucional de extensão da Univali, criado em 2024, que mobiliza a comunidade acadêmica e a sociedade
          pela causa animal.
        </Text>
      </View>

      <View style={styles.indicadores}>
        <Indicador numero={disponiveis} rotulo="para adoção" />
        <Indicador numero={abertas} rotulo="resgates ativos" />
        <Indicador numero={vagas} rotulo="vagas em lares" />
      </View>

      <Titulo>Como você quer ajudar?</Titulo>
      <View style={styles.atalhos}>
        {atalhos.map((a) => (
          <Pressable
            key={a.texto}
            onPress={() => router.navigate(a.rota)}
            style={({ pressed }) => [styles.atalho, { borderColor: a.cor }, pressed && { opacity: 0.6 }]}
          >
            <Text style={styles.atalhoEmoji}>{a.emoji}</Text>
            <Text style={[styles.atalhoTexto, { color: a.cor }]}>{a.texto}</Text>
          </Pressable>
        ))}
      </View>

      <Titulo>Próximas ações</Titulo>
      {campanhas.map((c) => (
        <Card key={c.id} style={styles.campanha}>
          <Text style={{ fontSize: 28, marginRight: 12 }}>{c.emoji}</Text>
          <View style={{ flex: 1 }}>
            <Text style={styles.campanhaTitulo}>{c.titulo}</Text>
            <Text style={styles.suave}>📅 {c.data}</Text>
            <Text style={styles.suave}>📍 {c.local}</Text>
          </View>
        </Card>
      ))}

      <Titulo>Sobre o programa</Titulo>
      <Card>
        <Text style={styles.paragrafo}>
          O Conexão PET promove ações de sensibilização e conscientização sobre o bem-estar animal, oferece cuidados
          emergenciais, estimula a adoção responsável e fortalece a rede de apoio a tutores e protetores, em parceria com o
          poder público e o setor privado.
        </Text>
        <View style={styles.ods}>
          <Text style={styles.odsNumero}>12</Text>
          <Text style={styles.odsTexto}>ODS 12 · Consumo e produção responsáveis</Text>
        </View>
        <Text style={styles.suave}>Responsável: Profª. Ilisabet Prade Krames</Text>
        <Pressable onPress={() => Linking.openURL('mailto:conexaopet@univali.br')}>
          <Text style={styles.link}>✉️ conexaopet@univali.br</Text>
        </Pressable>
        <Pressable onPress={() => Linking.openURL('https://instagram.com/conexaopetunivali')}>
          <Text style={styles.link}>📷 @conexaopetunivali</Text>
        </Pressable>
      </Card>
    </Tela>
  );
}

function Indicador({ numero, rotulo }) {
  return (
    <View style={styles.indicador}>
      <Text style={styles.indicadorNumero}>{numero}</Text>
      <Text style={styles.indicadorRotulo}>{rotulo}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  banner: { backgroundColor: cores.primaria, borderRadius: 16, padding: 18, marginBottom: 14 },
  bannerTitulo: { color: '#fff', fontSize: 20, fontWeight: '800', marginBottom: 6 },
  bannerTexto: { color: '#fff', fontSize: 14, lineHeight: 20 },
  indicadores: { flexDirection: 'row', gap: 10, marginBottom: 8 },
  indicador: {
    flex: 1,
    backgroundColor: cores.secundariaClara,
    borderRadius: 12,
    padding: 12,
    alignItems: 'center',
  },
  indicadorNumero: { fontSize: 24, fontWeight: '800', color: cores.secundaria },
  indicadorRotulo: { fontSize: 12, color: cores.secundaria, textAlign: 'center' },
  atalhos: { flexDirection: 'row', flexWrap: 'wrap', justifyContent: 'space-between', marginBottom: 4 },
  atalho: {
    width: '48%',
    backgroundColor: '#fff',
    borderWidth: 1.5,
    borderRadius: 14,
    padding: 14,
    marginBottom: 10,
    alignItems: 'center',
  },
  atalhoEmoji: { fontSize: 28, marginBottom: 6 },
  atalhoTexto: { fontWeight: '700', textAlign: 'center' },
  campanha: { flexDirection: 'row', alignItems: 'center' },
  campanhaTitulo: { fontSize: 16, fontWeight: '700', color: cores.texto },
  suave: { color: cores.textoSuave, marginTop: 2 },
  paragrafo: { fontSize: 14, lineHeight: 21, color: cores.texto, marginBottom: 10 },
  ods: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: '#BF8B2E',
    borderRadius: 10,
    padding: 8,
    marginBottom: 10,
  },
  odsNumero: { color: '#fff', fontSize: 22, fontWeight: '900', marginRight: 8 },
  odsTexto: { color: '#fff', fontWeight: '700', flex: 1 },
  link: { color: cores.primaria, fontWeight: '700', marginTop: 6 },
});
