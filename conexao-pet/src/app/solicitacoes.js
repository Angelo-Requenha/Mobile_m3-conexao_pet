import { useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { Botao, Card, Opcoes, Selo, Tela, Vazio } from '../components/ui';
import { useApp } from '../context/AppContext';
import { cores } from '../theme';

// Tela da equipe do programa: avalia os pedidos de adoção recebidos.
export default function Solicitacoes() {
  const { solicitacoes, animais, avaliarSolicitacao } = useApp();
  const [filtro, setFiltro] = useState('Em análise');

  const lista = solicitacoes.filter((s) => filtro === 'Todas' || s.status === filtro);

  return (
    <Tela>
      <Opcoes opcoes={['Em análise', 'Aprovada', 'Recusada', 'Todas']} valor={filtro} onChange={setFiltro} />

      {lista.length === 0 ? <Vazio texto="Nenhuma solicitação nesta categoria." /> : null}

      {lista.map((s) => {
        const animal = animais.find((a) => a.id === s.animalId);
        return (
          <Card key={s.id}>
            <View style={styles.linha}>
              <Text style={styles.titulo}>
                {animal?.emoji} {animal?.nome ?? 'Animal'}
              </Text>
              <Selo texto={s.status} />
            </View>
            <Text style={styles.texto}>👤 {s.nome}</Text>
            <Text style={styles.texto}>📞 {s.telefone}</Text>
            <Text style={styles.texto}>
              🏠 {s.moradia} · Outros animais: {s.outrosAnimais}
            </Text>
            <Text style={[styles.texto, { fontStyle: 'italic' }]}>“{s.motivo}”</Text>
            <Text style={styles.data}>Enviada em {s.data}</Text>

            {s.status === 'Em análise' ? (
              <View style={styles.acoes}>
                <Botao titulo="Recusar" variante="perigo" style={{ flex: 1 }} onPress={() => avaliarSolicitacao(s.id, false)} />
                <Botao titulo="Aprovar adoção" variante="secundario" style={{ flex: 1 }} onPress={() => avaliarSolicitacao(s.id, true)} />
              </View>
            ) : null}
          </Card>
        );
      })}
    </Tela>
  );
}

const styles = StyleSheet.create({
  linha: { flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', marginBottom: 8 },
  titulo: { fontSize: 17, fontWeight: '700', color: cores.texto },
  texto: { color: cores.texto, marginTop: 3, lineHeight: 20 },
  data: { color: cores.textoSuave, fontSize: 12, marginTop: 8 },
  acoes: { flexDirection: 'row', gap: 10, marginTop: 8 },
});
