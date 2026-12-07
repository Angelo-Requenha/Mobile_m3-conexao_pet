import { router } from 'expo-router';
import { useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { Botao, Card, Opcoes, Selo, Tela, Vazio } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { corUrgencia, cores } from '../../theme';

const ordemUrgencia = { Alta: 0, Média: 1, Baixa: 2 };

export default function Resgate() {
  const { ocorrencias } = useApp();
  const [filtro, setFiltro] = useState('Ativas');

  const lista = ocorrencias
    .filter((o) => {
      if (filtro === 'Ativas') return o.status !== 'Resolvida';
      if (filtro === 'Resolvidas') return o.status === 'Resolvida';
      return true;
    })
    // Casos mais urgentes aparecem primeiro.
    .sort((a, b) => ordemUrgencia[a.urgencia] - ordemUrgencia[b.urgencia]);

  return (
    <Tela>
      <Card style={styles.alerta}>
        <Text style={styles.alertaTitulo}>Viu um animal ferido ou em risco?</Text>
        <Text style={styles.alertaTexto}>
          Registre a ocorrência para que os voluntários do Conexão PET possam ir até o local.
        </Text>
        <Botao titulo="🚨 Reportar animal em risco" onPress={() => router.push('/nova-ocorrencia')} />
      </Card>

      <Opcoes opcoes={['Ativas', 'Resolvidas', 'Todas']} valor={filtro} onChange={setFiltro} />

      {lista.length === 0 ? <Vazio texto="Nenhuma ocorrência por aqui. 🎉" /> : null}

      {lista.map((o) => (
        <Card
          key={o.id}
          onPress={() => router.push(`/ocorrencia/${o.id}`)}
          style={{ borderLeftWidth: 6, borderLeftColor: corUrgencia[o.urgencia] }}
        >
          <View style={styles.linha}>
            <Text style={styles.titulo}>
              {o.especie === 'Gato' ? '🐱' : o.especie === 'Cão' ? '🐶' : '🐾'} {o.especie} · urgência {o.urgencia.toLowerCase()}
            </Text>
            <Selo texto={o.status} />
          </View>
          <Text style={styles.texto} numberOfLines={2}>
            {o.descricao}
          </Text>
          <Text style={styles.suave}>📍 {o.local}</Text>
          <Text style={styles.suave}>
            📅 {o.data}
            {o.responsavel ? `  ·  🙋 ${o.responsavel}` : ''}
          </Text>
        </Card>
      ))}
    </Tela>
  );
}

const styles = StyleSheet.create({
  alerta: { backgroundColor: '#FDECEA', borderColor: '#F5C6C0' },
  alertaTitulo: { fontSize: 16, fontWeight: '800', color: cores.perigo },
  alertaTexto: { color: cores.texto, marginVertical: 6, lineHeight: 20 },
  linha: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 6, gap: 6 },
  titulo: { fontSize: 15, fontWeight: '700', color: cores.texto, flex: 1 },
  texto: { color: cores.texto, lineHeight: 20 },
  suave: { color: cores.textoSuave, fontSize: 13, marginTop: 4 },
});
