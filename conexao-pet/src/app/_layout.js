import { Stack } from 'expo-router';
import { StatusBar } from 'expo-status-bar';
import { AppProvider } from '../context/AppContext';
import { cores } from '../theme';

export const unstable_settings = { anchor: '(tabs)' };

export default function RootLayout() {
  return (
    <AppProvider>
      <StatusBar style="light" />
      <Stack
        screenOptions={{
          headerTransparent: false,
          headerStyle: { backgroundColor: cores.secundaria },
          headerTintColor: '#fff',
          headerTitleStyle: { fontWeight: '700' },
          contentStyle: { backgroundColor: cores.fundo },
        }}
      >
        <Stack.Screen name="(tabs)" options={{ headerShown: false }} />
        <Stack.Screen name="animal/[id]" options={{ title: 'Detalhes do animal' }} />
        <Stack.Screen name="adotar/[id]" options={{ title: 'Quero adotar', presentation: 'modal' }} />
        <Stack.Screen name="cadastrar-animal" options={{ title: 'Cadastrar animal' }} />
        <Stack.Screen name="solicitacoes" options={{ title: 'Solicitações de adoção' }} />
        <Stack.Screen name="nova-ocorrencia" options={{ title: 'Novo resgate', presentation: 'modal' }} />
        <Stack.Screen name="ocorrencia/[id]" options={{ title: 'Ocorrência' }} />
        <Stack.Screen name="cadastrar-lar" options={{ title: 'Ser lar temporário' }} />
      </Stack>
    </AppProvider>
  );
}
