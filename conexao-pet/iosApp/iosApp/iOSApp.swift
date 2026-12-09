import SwiftUI

// Ponto de entrada no iOS: exibe a tela criada em Kotlin (ContentView -> MainViewController).
@main
struct iOSApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
