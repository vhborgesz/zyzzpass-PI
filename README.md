# ZyzzPass - Sistema de Gerenciamento de Treinos

## Estrutura do Projeto

```
ZyzzPass/
├── src/
│   ├── model/
│   │   ├── Exercicio.java
│   │   └── Treino.java
│   ├── service/
│   │   └── TreinoService.java
│   ├── controller/
│   │   └── TreinoController.java
│   └── main/
│       └── Main.java
└── test/
    └── test/
        └── ExercicioTest.java
```

## Como abrir no NetBeans

1. Abra o NetBeans
2. Vá em **File > New Project > Java > Java Application**
3. Nomeie como `ZyzzPass` e desmarque "Create Main Class"
4. Clique em **Finish**
5. Na pasta `src`, crie os pacotes: `model`, `service`, `controller`, `main`
6. Dentro de cada pacote, crie as classes e cole o código correspondente
7. Para os testes:
   - Clique com botão direito no projeto > **Properties > Libraries**
   - Adicione o JUnit 5 (ou use **Tools > JUnit** no NetBeans)
   - Crie o pacote `test` na pasta de testes e adicione `ExercicioTest.java`

## Executar

- Clique com botão direito em `Main.java` > **Run File**
- Para rodar os testes: clique com botão direito em `ExercicioTest.java` > **Test File**

## Saída esperada no console

```
========== ZYZZPASS - LISTA DE TREINOS ==========

>> Treino A - Peito e Tríceps | Data: 27/04/2025
   - Supino Reto | Séries: 4 | Reps: 10 | Carga: 80.0kg | Volume: 3200.0kg
   - Crucifixo | Séries: 3 | Reps: 12 | Carga: 14.0kg | Volume: 504.0kg
   - Tríceps Corda | Séries: 3 | Reps: 15 | Carga: 25.0kg | Volume: 1125.0kg
   Volume Total do Treino: 4829.0 kg

>> Treino B - Costas e Bíceps | Data: 28/04/2025
   - Puxada Frontal | Séries: 4 | Reps: 10 | Carga: 70.0kg | Volume: 2800.0kg
   - Remada Curvada | Séries: 4 | Reps: 8 | Carga: 60.0kg | Volume: 1920.0kg
   - Rosca Direta | Séries: 3 | Reps: 12 | Carga: 20.0kg | Volume: 720.0kg
   Volume Total do Treino: 5440.0 kg
```
