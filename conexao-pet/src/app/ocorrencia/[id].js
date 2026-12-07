import { useLocalSearchParams } from 'expo-router';
import { useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { Botao, Campo, Card, Selo, Tela, Titulo, Vazio } from '../../components/ui';
import { useApp } from '../../context/AppContext';
import { corUrgencia, cores } from '../../theme';

export default function DetalheOcorrencia() {
  const { id } = useLocalSearchParams();
  const { ocorrencias, assumirOcorrencia, resolverOcorrencia } = useApp();
  const [voluntario, setVoluntario] = useState('');
  const [erro, setErro] = useState('');
  const o = ocorrencias.find((x) => x.id === id);

  if (!o) return <Vazio texto="Ocorrência não encontrada." />;

  function assumir() {
    if (voluntario.trim().length < 3) {
      setErro('Informe seu nome para assumir o atendimento.');
      return;
    }
    setErro('');
    assumirOcorrencia(o.id, voluntario.trim());
  }

  return (
    <Tela>
      <Card style={{ borderLeftWidth: 6, borderLeftColor: corUrgencia[o.urgencia] }}>
        <View style={styles.linha}>
          <Text style={styles.titulo}>{o.especie}</Text>
          <Selo texto={o.status} />
        </View>
        <Selo texto={`Urgência ${o.urgencia}`} cor={corUrgencia[o.urgencia]} />
        <Text style={[styles.texto, { marginTop: 10 }]}>{o.descricao}</Text>
      </Card>

      <Card>
        <Text style={styles.texto}>📍 {o.local}</Text>
        <Text style={styles.texto}>📅 Registrada em {o.data}</Text>
        <Text style={styles.texto}>📞 Quem reportou: {o.contato}</Text>
        {o.responsavel ? <Text style={styles.texto}>🙋 Responsável: {o.responsavel}</Text> : null}
      </Card>

      <Titulo>Andamento</Titulo>
      <Etapa feito texto="Ocorrência registrada" />
      <Etapa feito={o.status !== 'Aberta'} texto="Voluntário a caminho / em atendimento" />
      <Etapa feito={o.status === 'Resolvida'} texto="Caso resolvido" />

      {o.status === 'Aberta' ? (
        <View style={{ marginTop: 12 }}>
          <Campo
            rotulo="Sou voluntário e vou atender"
            value={voluntario}
            onChangeText={setVoluntario}
            erro={erro}
            placeholder="Seu nome"
          />
          <Botao titulo="Assumir atendimento" variante="secundario" onPress={assumir} />
        </View>
      ) : null}

      {o.status === 'Em atendimento' ? (
        <Botao titulo="✔ Marcar como resolvida" variante="secundario" onPress={() => resolverOcorrencia(o.id)} style={{ marginTop: 12 }} />
      ) : null}
    </Tela>
  );
}

function Etapa({ feito, texto }) {
  return (
    <View style={styles.etapa}>
      <View style={[styles.bolinha, feito && { backgroundColor: cores.sucesso, borderColor: cores.sucesso }]}>
        {feito ? <Text style={{ color: '#fff', fontSize: 12 }}>✓</Text> : null}
      </View>
      <Text style={[styles.texto, !feito && { color: cores.textoSuave }]}>{texto}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  linha: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 8 },
  titulo: { fontSize: 20, fontWeight: '800', color: cores.secundaria },
  texto: { color: cores.texto, lineHeight: 22 },
  etapa: { flexDirection: 'row', alignItems: 'center', marginBottom: 10 },
  bolinha: {
    width: 22,
    height: 22,
    borderRadius: 11,
    borderWidth: 2,
    borderColor: cores.borda,
    alignItems: 'center',
    justifyContent: 'center',
    marginRight: 10,
  },
});
