import { Tabs } from 'expo-router';
import { Text } from 'react-native';
import { cores } from '../../theme';

function Icone({ emoji, focused }) {
  return <Text style={{ fontSize: 22, opacity: focused ? 1 : 0.5 }}>{emoji}</Text>;
}

export default function TabsLayout() {
  return (
    <Tabs
      screenOptions={{
        headerStyle: { backgroundColor: cores.secundaria },
        headerTintColor: '#fff',
        headerTitleStyle: { fontWeight: '700' },
        tabBarActiveTintColor: cores.primaria,
        tabBarInactiveTintColor: cores.textoSuave,
        tabBarLabelStyle: { fontSize: 12, fontWeight: '600' },
      }}
    >
      <Tabs.Screen
        name="index"
        options={{
          title: 'Conexão PET',
          tabBarLabel: 'Início',
          tabBarIcon: ({ focused }) => <Icone emoji="🏠" focused={focused} />,
        }}
      />
      <Tabs.Screen
        name="adocao"
        options={{
          title: 'Adoção responsável',
          tabBarLabel: 'Adoção',
          tabBarIcon: ({ focused }) => <Icone emoji="🐾" focused={focused} />,
        }}
      />
      <Tabs.Screen
        name="resgate"
        options={{
          title: 'Resgates e emergências',
          tabBarLabel: 'Resgate',
          tabBarIcon: ({ focused }) => <Icone emoji="🚑" focused={focused} />,
        }}
      />
      <Tabs.Screen
        name="rede"
        options={{
          title: 'Rede de apoio',
          tabBarLabel: 'Rede',
          tabBarIcon: ({ focused }) => <Icone emoji="🤝" focused={focused} />,
        }}
      />
    </Tabs>
  );
}
