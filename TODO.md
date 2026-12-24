## Impellente
- [ ] sostituire stampe con eventi, PlayerController: logica attuale in un service o nei model, graficazione in ConsoleCombatView
- [ ] stilare SwingCombatView
- [ ] combat in FSM Finite State Machine, 3 metodi con responsabilità diverse: 
        - startCombat(party, environment): setta stato, utile per pausa tattica (PAUSED O RUNNING, a seconda)
        - update(int dt)
        - assignAction(Entity actor, Action action, List<Entity> targets)
- [ ] finestra swing con "avanza di un passo" che chiama solo update(10), stampa eventi in una "JTextArea"
- [ ] pulsanti azione
- [ ] test correttezza ricompense

## Direzione generale
- [ ] mappa e map manager
- [ ] encounters non combat e encounter manager (che chiami combat manager se necessario, ma più ampio, può chiamare anche shop o encounters testuali)
- [ ] generazione procedurale per layout mappa ed encounters
- [ ] valùta e ottenimento/drop oggetti

## COMMIT STANDARD
- feat      : feature
- fix       : correzione bugs
- refactor  : riscrittura mantenendo funzionalità invariate
- docs      : scrittura documenti
- chore     : riordino cartelle o altro