import { Pressable, ScrollView, StyleSheet, Text, TextInput, View } from 'react-native';
import { cores, corStatus } from '../theme';

// Componentes visuais reutilizados pelas telas.

export function Tela({ children, style }) {
  return (
    <ScrollView
      style={styles.tela}
      contentContainerStyle={[styles.telaConteudo, style]}
      contentInsetAdjustmentBehavior="automatic"
      keyboardShouldPersistTaps="handled"
    >
      {children}
    </ScrollView>
  );
}

export function Card({ children, style, onPress }) {
  if (onPress) {
    return (
      <Pressable
        onPress={onPress}
        style={({ pressed }) => [styles.card, pressed && { opacity: 0.7 }, style]}
      >
        {children}
      </Pressable>
    );
  }
  return <View style={[styles.card, style]}>{children}</View>;
}

export function Titulo({ children, style }) {
  return <Text style={[styles.titulo, style]}>{children}</Text>;
}

export function Botao({ titulo, onPress, variante = 'primario', desabilitado, style }) {
  const estilosVariante = {
    primario: { bg: cores.primaria, texto: '#fff', borda: cores.primaria },
    secundario: { bg: cores.secundaria, texto: '#fff', borda: cores.secundaria },
    contorno: { bg: 'transparent', texto: cores.secundaria, borda: cores.secundaria },
    perigo: { bg: 'transparent', texto: cores.perigo, borda: cores.perigo },
  }[variante];

  return (
    <Pressable
      onPress={onPress}
      disabled={desabilitado}
      style={({ pressed }) => [
        styles.botao,
        { backgroundColor: estilosVariante.bg, borderColor: estilosVariante.borda },
        (pressed || desabilitado) && { opacity: 0.5 },
        style,
      ]}
    >
      <Text style={[styles.botaoTexto, { color: estilosVariante.texto }]}>{titulo}</Text>
    </Pressable>
  );
}

export function Selo({ texto, cor, style }) {
  const c = cor || corStatus[texto] || cores.secundaria;
  return (
    <View style={[styles.selo, { backgroundColor: c + '22', borderColor: c }, style]}>
      <Text style={[styles.seloTexto, { color: c }]}>{texto}</Text>
    </View>
  );
}

export function Campo({ rotulo, erro, ...props }) {
  return (
    <View style={{ marginBottom: 14 }}>
      <Text style={styles.rotulo}>{rotulo}</Text>
      <TextInput
        placeholderTextColor="#A09890"
        style={[styles.input, props.multiline && { height: 90, textAlignVertical: 'top' }, erro && { borderColor: cores.perigo }]}
        {...props}
      />
      {erro ? <Text style={styles.erro}>{erro}</Text> : null}
    </View>
  );
}

// Grupo de opções em que apenas uma pode ser escolhida.
export function Opcoes({ rotulo, opcoes, valor, onChange }) {
  return (
    <View style={{ marginBottom: 14 }}>
      {rotulo ? <Text style={styles.rotulo}>{rotulo}</Text> : null}
      <View style={styles.opcoes}>
        {opcoes.map((op) => {
          const ativo = op === valor;
          return (
            <Pressable
              key={op}
              onPress={() => onChange(op)}
              style={[styles.opcao, ativo && styles.opcaoAtiva]}
            >
              <Text style={[styles.opcaoTexto, ativo && { color: '#fff' }]}>{op}</Text>
            </Pressable>
          );
        })}
      </View>
    </View>
  );
}

export function BarraProgresso({ valor, total, cor = cores.primaria }) {
  const pct = Math.min(100, Math.round((valor / total) * 100));
  return (
    <View style={styles.barraFundo}>
      <View style={[styles.barra, { width: `${pct}%`, backgroundColor: cor }]} />
    </View>
  );
}

export function Vazio({ texto }) {
  return <Text style={styles.vazio}>{texto}</Text>;
}

const styles = StyleSheet.create({
  tela: { flex: 1, backgroundColor: cores.fundo },
  telaConteudo: { padding: 16, paddingBottom: 40 },
  card: {
    backgroundColor: cores.card,
    borderRadius: 14,
    padding: 14,
    marginBottom: 12,
    borderWidth: 1,
    borderColor: cores.borda,
  },
  titulo: { fontSize: 18, fontWeight: '700', color: cores.secundaria, marginBottom: 10, marginTop: 6 },
  botao: {
    borderRadius: 12,
    paddingVertical: 12,
    paddingHorizontal: 16,
    alignItems: 'center',
    borderWidth: 1.5,
    marginTop: 6,
  },
  botaoTexto: { fontSize: 15, fontWeight: '700' },
  selo: {
    alignSelf: 'flex-start',
    borderRadius: 20,
    borderWidth: 1,
    paddingHorizontal: 10,
    paddingVertical: 3,
  },
  seloTexto: { fontSize: 12, fontWeight: '700' },
  rotulo: { fontSize: 14, fontWeight: '600', color: cores.texto, marginBottom: 6 },
  input: {
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: cores.borda,
    borderRadius: 10,
    paddingHorizontal: 12,
    paddingVertical: 10,
    fontSize: 15,
    color: cores.texto,
  },
  erro: { color: cores.perigo, fontSize: 12, marginTop: 4 },
  opcoes: { flexDirection: 'row', flexWrap: 'wrap', gap: 8 },
  opcao: {
    borderWidth: 1.5,
    borderColor: cores.secundaria,
    borderRadius: 20,
    paddingHorizontal: 14,
    paddingVertical: 7,
  },
  opcaoAtiva: { backgroundColor: cores.secundaria },
  opcaoTexto: { color: cores.secundaria, fontWeight: '600' },
  barraFundo: { height: 10, backgroundColor: cores.borda, borderRadius: 5, overflow: 'hidden', marginTop: 8 },
  barra: { height: 10, borderRadius: 5 },
  vazio: { textAlign: 'center', color: cores.textoSuave, marginVertical: 24 },
});
