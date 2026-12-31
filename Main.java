package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SpringBootApplication
@RestController
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return """
            <!doctype html>
            <html lang="pt-BR">
            <head>
              <meta charset="utf-8">
              <meta name="viewport" content="width=device-width, initial-scale=1">
              <title>Floresta dos Slimes</title>
              <style>
                * { box-sizing: border-box; }
                body { margin: 0; min-height: 100vh; display: grid; place-items: center; padding: 20px; color: #f6f0d8; background: radial-gradient(ellipse at top, #294b43, #14251f 75%); font-family: system-ui, sans-serif; }
                .game { width: min(960px, 100%); }
                @media (min-width: 621px) {
                  body { padding: 10px 16px; }
                  canvas { max-height: calc(100vh - 230px); object-fit: contain; }
                }
                @media (min-width: 621px) and (max-height: 760px) {
                  body { padding-top: 6px; padding-bottom: 6px; }
                  header { margin-bottom: 7px; }
                  .stats { gap: 6px; margin-bottom: 7px; }
                  .stat { padding: 5px 8px; }
                  .bottom { margin-top: 7px; }
                  canvas { max-height: calc(100vh - 190px); }
                }
                header { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-bottom: 12px; }
                h1 { margin: 0; color: #f8d978; font-size: clamp(20px, 4vw, 30px); }
                .subtitle { color: #b7cdb5; font-size: 13px; }
                .stats { display: flex; flex-wrap: wrap; gap: 8px; margin-bottom: 10px; }
                .stat { padding: 7px 11px; border: 1px solid #58705d; border-radius: 9px; background: #20382f; font-size: 13px; }
                .stat strong { color: #ffdc76; }
                .stage { position: relative; overflow: hidden; border: 3px solid #76906a; border-radius: 12px; background: #386544; box-shadow: 0 16px 50px #0008; }
                canvas { display: block; width: 100%; height: auto; image-rendering: pixelated; outline: none; }
                .message { position: absolute; top: 12px; left: 50%; transform: translateX(-50%); padding: 7px 12px; border-radius: 20px; background: #17261ddd; color: #fff4c4; font-size: 13px; white-space: nowrap; pointer-events: none; }
                .class-picker { position: absolute; inset: 0; z-index: 2; display: grid; place-items: center; padding: 20px; background: #101b16dd; }
                #classPicker { display: none; }
                .class-card { width: min(760px, 100%); padding: 24px; border: 1px solid #76906a; border-radius: 14px; background: #20382f; text-align: center; box-shadow: 0 12px 40px #0009; }
                .hub-picker { display: grid; overflow-y: auto; }
                .hub-card { width: min(850px, 100%); }
                .hub-shops { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px; }
                .hub-shop { display: flex; flex-direction: column; gap: 8px; padding: 12px; border: 1px solid #58705d; border-radius: 10px; background: #182a22; }
                .hub-shop h3 { margin: 0; color: #ffdc76; }
                .hub-shop p { margin: 0; min-height: 34px; font-size: 12px; }
                .hub-shop button { width: 100%; }
                .roll-controls { display: grid; grid-template-columns: minmax(0, 1fr) 105px; gap: 7px; align-items: stretch; }
                .roll-controls button { padding: 7px 5px; font-size: 12px; }
                .chance-notebook { padding: 6px; border: 1px solid #b49a61; border-radius: 7px; color: #f7e9bd; background: repeating-linear-gradient(#24382d 0 17px, #405640 18px 19px); font-size: 10px; line-height: 18px; text-align: left; }
                .chance-notebook strong { display: block; color: #ffdc76; font-size: 10px; }
                #hubPicker { display: grid; }
                .hub-island { margin: 10px auto 16px; padding: 16px; border: 1px solid #7da879; border-radius: 12px; color: #fff0b8; background: radial-gradient(ellipse at 50% 80%, #78a95d 0 25%, #328078 26% 46%, #1c5960 47%); font-size: 34px; letter-spacing: 8px; }
                .hub-footer { margin-top: 14px; color: #ffdc76; }
                .world-picker { display: none; }
                .world-options { grid-template-columns: repeat(3, 1fr); }
                .world-options button { min-height: 115px; }
                .world-options button span { display: block; }
                .world-options button [data-record] { margin-top: 7px; color: #ffdc76; font-weight: 700; }
                .power-picker { display: none; }
                .power-options button { min-height: 92px; }
                .power-options button strong { display: block; margin-bottom: 7px; color: #ffdc76; font-size: 16px; }
                .power-options button span { font-size: 12px; color: #e1e7d8; }
                #testClassPicker { display: none; }
                .class-card h2 { margin: 0 0 8px; color: #f8d978; }
                .class-card p { margin: 0 0 18px; color: #c8d5bd; }
                .class-options { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px; }
                .class-options button { min-height: 100px; background: #344b38; }
                .class-options button strong { display: block; margin-bottom: 7px; color: #ffdc76; font-size: 16px; }
                .class-options button span { font-size: 12px; color: #e1e7d8; }
                @media (max-width: 620px) { .hub-shops { grid-template-columns: 1fr; } .hub-shop p { min-height: 0; } }
                @media (max-width: 520px) { .class-options, .world-options { grid-template-columns: 1fr; } .class-options button, .world-options button { min-height: 72px; } }
                .bottom { display: flex; justify-content: space-between; gap: 12px; align-items: center; margin-top: 10px; color: #c8d5bd; font-size: 13px; }
                button { border: 1px solid #a68b49; border-radius: 9px; padding: 9px 13px; color: #fff4cf; background: #584729; font: inherit; cursor: pointer; touch-action: none; }
                button:hover { background: #745d30; }
                .mobile { display: none; justify-content: space-between; align-items: center; margin-top: 12px; }
                .pad { display: grid; grid-template-columns: repeat(3, 46px); grid-template-rows: repeat(2, 42px); gap: 4px; }
                .pad button { padding: 4px; font-size: 19px; }
                .pad .up { grid-column: 2; }
                .pad .left { grid-column: 1; grid-row: 2; }
                .pad .down { grid-column: 2; grid-row: 2; }
                .pad .right { grid-column: 3; grid-row: 2; }
                .attack { min-width: 90px; min-height: 60px; background: #713b34; }
                @media (max-width: 620px) { body { padding: 12px; } header { align-items: flex-start; flex-direction: column; } .bottom { align-items: flex-start; flex-direction: column; } .mobile { display: flex; } .message { top: 7px; font-size: 11px; } }
                body { display: block; min-height: 100vh; min-height: 100dvh; padding: 0; }
                .game { display: flex; flex-direction: column; width: 100%; height: 100vh; height: 100dvh; padding: 8px; }
                .stage { flex: 1; min-height: 0; }
                canvas { width: 100%; height: 100%; object-fit: contain; }
                .bottom { flex: 0 0 auto; justify-content: flex-end; }
                @media (max-width: 620px) { .game { padding: 8px; } .bottom { align-items: center; } }
                @media (min-width: 621px) { canvas { max-height: none; object-fit: fill; } }
              </style>
            </head>
            <body>
              <main class="game">
                <header><h1>⚔️ Floresta dos Slimes</h1><span class="subtitle">Uma pequena aventura começa aqui...</span></header>
                <section class="stats">
                  <div class="stat">❤️ Vida: <strong id="health">100 / 100</strong></div>
                  <div class="stat">⭐ Nível: <strong id="level">1</strong></div>
                  <div class="stat">🏰 Raid: <strong id="raid">1 / 100</strong></div>
                  <div class="stat">✨ XP: <strong id="xp">0 / 30</strong></div>
                  <div class="stat">🪙 Ouro: <strong id="gold">0</strong></div>
                  <div class="stat">🎲 Dados: <strong id="dice">0</strong></div>
                  <div class="stat">🧪 Poções: <strong id="potions">3</strong></div>
                </section>
                <div class="stage">
                  <canvas id="world" width="960" height="600" tabindex="0" aria-label="Jogo de RPG 2D. Use WASD ou as setas para mover, Espaço ou J para atacar e E para usar poção."></canvas>
                  <div class="message" id="message">Escolha sua classe para começar!</div>
                  <div class="class-picker hub-picker" id="hubPicker">
                    <div class="class-card hub-card">
                      <h2>🏝️ Ilha dos Aventureiros</h2>
                      <p>Prepare-se na ilha antes de partir para as raids.</p>
                      <div class="hub-island" aria-hidden="true">🌴 🏠 🌴</div>
                      <div class="hub-shops">
                        <section class="hub-shop">
                          <h3>🎲 Loja de classes</h3>
                          <p id="hubClassStatus">Você ainda não sorteou uma classe.</p>
                          <div class="roll-controls">
                            <button type="button" id="rollClass">Sortear classe · 1 🎲</button>
                            <aside class="chance-notebook" aria-label="Chances do sorteio de classe">
                              <strong>📒 Chances</strong>
                              Guerreiro: 35%<br>Arqueiro: 30%<br>Paladino: 20%<br>Ladino: 10%<br>Mago: 5%
                            </aside>
                          </div>
                          <button type="button" id="testClasses">Entrar na ilha de testes</button>
                        </section>
                        <section class="hub-shop">
                          <h3>🛠️ Loja de melhorias</h3>
                          <p id="hubWeaponStatus">Melhore seu dano para facilitar as raids.</p>
                          <button type="button" id="buyWeapon">Comprar melhoria</button>
                        </section>
                        <section class="hub-shop">
                          <h3>🧭 Partida</h3>
                          <p>Escolha um mundo e comece uma nova aventura usando a classe sorteada.</p>
                          <button type="button" id="startAdventure">Iniciar aventura</button>
                        </section>
                      </div>
                      <div class="hub-footer">🪙 Ouro: <strong id="hubGold">0</strong> · 🎲 Dados: <strong id="hubDice">0</strong></div>
                    </div>
                  </div>
                  <div class="class-picker world-picker" id="worldPicker">
                    <div class="class-card">
                      <h2>Escolha seu mundo</h2>
                      <p>Enfrente 100 raids. A cada 5 raids, um chefe mais forte aparece.</p>
                      <div class="class-options world-options">
                        <button type="button" data-world="forest"><strong>🌲 Floresta</strong><span>Fácil · slimes e criaturas da mata</span><span data-record>Recorde: 0 raids</span></button>
                        <button type="button" data-world="desert"><strong>🏜️ Deserto</strong><span>Médio · escorpiões e serpentes</span><span data-record>Recorde: 0 raids</span></button>
                        <button type="button" data-world="ice"><strong>❄️ Tundra</strong><span>Difícil · lobos e monstros de gelo</span><span data-record>Recorde: 0 raids</span></button>
                      </div>
                    </div>
                  </div>
                  <div class="class-picker" id="classPicker">
                    <div class="class-card">
                      <h2>Escolha sua classe</h2>
                      <p>Prepare-se para enfrentar os slimes da floresta.</p>
                      <div class="class-options">
                        <button type="button" data-class="warrior"><strong>⚔️ Guerreiro</strong><span>Mais vida e ataque forte</span></button>
                        <button type="button" data-class="ranger"><strong>🏹 Arqueiro</strong><span>Movimento rápido e longo alcance</span></button>
                        <button type="button" data-class="mage"><strong>✨ Mago</strong><span>Ataque mágico poderoso</span></button>
                      </div>
                    </div>
                  </div>
                  <div class="class-picker power-picker" id="powerPicker">
                    <div class="class-card">
                      <h2>Escolha um poder para a próxima raid</h2>
                      <p>Seu personagem fica mais forte com cada escolha.</p>
                      <div class="class-options power-options">
                        <button type="button" data-power="shield"><strong>🛡️ Escudo</strong><span>Absorve 60 de dano</span></button>
                        <button type="button" data-power="health"><strong>❤️ Vitalidade</strong><span>+25 de vida máxima e cura</span></button>
                        <button type="button" data-power="damage"><strong>⚔️ Força</strong><span>+1 de dano por ataque</span></button>
                        <button type="button" data-power="potion"><strong>🧪 Poções</strong><span>+2 poções</span></button>
                      </div>
                    </div>
                  </div>
                  <div class="class-picker" id="testClassPicker">
                    <div class="class-card">
                      <h2>Ilha de testes</h2>
                      <p>Escolha uma classe para treinar. Esta ilha tem 5 bonecos invulneráveis e não concede recompensas nem recordes.</p>
                      <div class="class-options">
                        <button type="button" data-test-class="creature"><strong>🟢 Criaturinha</strong><span>100 de vida · pouco dano</span></button>
                        <button type="button" data-test-class="warrior"><strong>⚔️ Guerreiro</strong><span>Mais vida e ataque forte</span></button>
                        <button type="button" data-test-class="ranger"><strong>🏹 Arqueiro</strong><span>Movimento rápido e longo alcance</span></button>
                        <button type="button" data-test-class="paladin"><strong>🛡️ Paladino</strong><span>Resistente e equilibrado</span></button>
                        <button type="button" data-test-class="rogue"><strong>🗡️ Ladino</strong><span>Rápido e ágil</span></button>
                        <button type="button" data-test-class="mage"><strong>✨ Mago</strong><span>Ataque mágico poderoso</span></button>
                      </div>
                    </div>
                  </div>
                </div>
                <div class="bottom"><button id="restart">Voltar à ilha</button></div>
                <div class="mobile">
                  <div class="pad">
                    <button class="up" data-key="ArrowUp">▲</button><button class="left" data-key="ArrowLeft">◀</button><button class="down" data-key="ArrowDown">▼</button><button class="right" data-key="ArrowRight">▶</button>
                  </div>
                  <button class="attack" id="mobileAttack">⚔️<br>Atacar</button>
                </div>
              </main>
              <script>
                const canvas = document.getElementById('world');
                const ctx = canvas.getContext('2d');
                const W = canvas.width, H = canvas.height;
                const world = { width: 1600, height: 1200 };
                const worlds = {
                  forest: { name: 'Floresta', difficulty: 0.85, background: '#47734b', creatures: [
                    { name: 'Slime', color: '#66d66d', extraHp: 0, speed: 0, damage: 0 },
                    { name: 'Cogumelo', color: '#f2d24f', extraHp: 1, speed: 20, damage: 1 },
                    { name: 'Lobo', color: '#55b9df', extraHp: 5, speed: 12, damage: 3 },
                    { name: 'Treant', color: '#b47be0', extraHp: 3, speed: -8, damage: 2 },
                    { name: 'Javali feroz', color: '#ed6656', extraHp: 4, speed: 15, damage: 4 }
                  ] },
                  desert: { name: 'Deserto', difficulty: 1, background: '#a77c45', creatures: [
                    { name: 'Escorpião', color: '#dc8b3d', extraHp: 1, speed: 0, damage: 1 },
                    { name: 'Serpente', color: '#d8c64b', extraHp: 0, speed: 24, damage: 2 },
                    { name: 'Abutre', color: '#806b58', extraHp: 3, speed: 18, damage: 3 },
                    { name: 'Besouro', color: '#4d9b64', extraHp: 6, speed: -8, damage: 4 },
                    { name: 'Golem de areia', color: '#c76a43', extraHp: 8, speed: -12, damage: 6 }
                  ] },
                  ice: { name: 'Tundra', difficulty: 1.2, background: '#527b91', creatures: [
                    { name: 'Raposa ártica', color: '#e6edf0', extraHp: 2, speed: 18, damage: 2 },
                    { name: 'Pinguim feroz', color: '#526a83', extraHp: 2, speed: 0, damage: 3 },
                    { name: 'Lobo de gelo', color: '#72c7dd', extraHp: 5, speed: 20, damage: 4 },
                    { name: 'Yeti', color: '#b8d9e4', extraHp: 8, speed: -5, damage: 6 },
                    { name: 'Dragão de gelo', color: '#8c79d9', extraHp: 10, speed: 12, damage: 8 }
                  ] }
                };
                let activeWorld = null;
                let activeWorldId = null;
                const raidRecords = (() => {
                  try { return JSON.parse(localStorage.getItem('slimeRaidRecords') || '{}') || {}; }
                  catch { return {}; }
                })();
                const classDefinitions = {
                  creature: { name: 'Criaturinha', hp: 100, speed: 190, damage: 1, reach: 45 },
                  warrior: { name: 'Guerreiro', hp: 150, speed: 175, damage: 4, reach: 62 },
                  ranger: { name: 'Arqueiro', hp: 100, speed: 235, damage: 3, reach: 168 },
                  paladin: { name: 'Paladino', hp: 140, speed: 165, damage: 4, reach: 68 },
                  rogue: { name: 'Ladino', hp: 90, speed: 265, damage: 5, reach: 72 },
                  mage: { name: 'Mago', hp: 85, speed: 190, damage: 3, reach: 117 }
                };
                let rolledClassType = null;
                let classRollCount = 0;
                let weaponLevel = 0;
                const maxWeaponLevel = 10;
                const player = { x: 800, y: 600, r: 13, hp: 100, maxHp: 100, shield: 0, level: 1, xp: 0, gold: 30, dice: 0, potions: 3, speed: 190, damage: 1, reach: 58, className: '', shotsFired: 0, faceX: 0, faceY: 1, attack: 0, hurt: 0 };
                const keys = new Set();
                const walls = [
                  { x: 310, y: 220, w: 200, h: 95 }, { x: 1080, y: 270, w: 210, h: 110 },
                  { x: 480, y: 880, w: 250, h: 90 }, { x: 1120, y: 850, w: 160, h: 160 },
                  { x: 690, y: 190, w: 55, h: 180 }, { x: 895, y: 900, w: 65, h: 150 }
                ];
                let enemies = [];
                let projectiles = [];
                let raid = 1;
                const maxRaids = 100;
                let lastTime = 0;
                let noticeUntil = 0;
                let gameOver = false;
                let started = false;
                let choosingPower = false;
                let testMode = false;
                let trainingSnapshot = null;
                let messageText = 'Escolha sua classe para começar!';
                const hubPicker = document.getElementById('hubPicker');
                const worldPicker = document.getElementById('worldPicker');
                const classPicker = document.getElementById('classPicker');
                const powerPicker = document.getElementById('powerPicker');
                const testClassPicker = document.getElementById('testClassPicker');
                                const ui = { health: document.getElementById('health'), level: document.getElementById('level'), raid: document.getElementById('raid'), xp: document.getElementById('xp'), gold: document.getElementById('gold'), dice: document.getElementById('dice'), potions: document.getElementById('potions'), message: document.getElementById('message') };
                const hubUi = { classStatus: document.getElementById('hubClassStatus'), weaponStatus: document.getElementById('hubWeaponStatus'), gold: document.getElementById('hubGold'), dice: document.getElementById('hubDice'), buyWeapon: document.getElementById('buyWeapon'), start: document.getElementById('startAdventure') };


                function say(text) { messageText = text; noticeUntil = performance.now() + 2200; }
                function refreshRaidRecords() {
                  document.querySelectorAll('[data-world]').forEach(button => {
                    const record = button.querySelector('[data-record]');
                    if (record) record.textContent = 'Recorde: ' + (raidRecords[button.dataset.world] || 0) + ' raids';
                  });
                }
                function saveRaidRecord(worldId, completedRaids) {
                  if (!worldId || completedRaids <= (raidRecords[worldId] || 0)) return;
                  raidRecords[worldId] = completedRaids;
                  try { localStorage.setItem('slimeRaidRecords', JSON.stringify(raidRecords)); } catch { }
                  refreshRaidRecords();
                }
                function saveProgress() {
                  try {
                    const campaign = testMode && trainingSnapshot ? trainingSnapshot : {
                      player, raid, activeWorldId, enemies, projectiles, started, gameOver, choosingPower
                    };
                    localStorage.setItem('slimeGameProgress', JSON.stringify({
                      ...campaign, rolledClassType, classRollCount, weaponLevel,
                      trainingMode: testMode,
                      trainingPlayer: testMode ? player : null,
                      trainingEnemies: testMode ? enemies : null,
                      trainingProjectiles: testMode ? projectiles : null,
                      showingWorldPicker: !testMode && worldPicker.style.display === 'grid'
                    }));
                  } catch { }
                }
                function loadProgress() {
                  try {
                    const saved = JSON.parse(localStorage.getItem('slimeGameProgress') || 'null');
                    if (!saved || !saved.player) { reset(); return; }
                    Object.assign(player, saved.player);
                    raid = saved.raid || 1;
                    activeWorldId = worlds[saved.activeWorldId] ? saved.activeWorldId : null;
                    activeWorld = activeWorldId ? worlds[activeWorldId] : null;
                    rolledClassType = classDefinitions[saved.rolledClassType] ? saved.rolledClassType : null;
                    classRollCount = Math.max(0, saved.classRollCount || 0);
                    weaponLevel = Math.min(maxWeaponLevel, Math.max(0, saved.weaponLevel || 0));
                    enemies = Array.isArray(saved.enemies) ? saved.enemies : [];
                    projectiles = Array.isArray(saved.projectiles) ? saved.projectiles : [];
                    started = Boolean(saved.started && activeWorld);
                    gameOver = Boolean(saved.gameOver);
                    choosingPower = Boolean(saved.choosingPower && started);
                    testMode = Boolean(saved.trainingMode && saved.trainingPlayer);
                    trainingSnapshot = testMode ? {
                      player: saved.player, raid: saved.raid || 1, activeWorldId: saved.activeWorldId || null,
                      enemies: Array.isArray(saved.enemies) ? saved.enemies : [],
                      projectiles: Array.isArray(saved.projectiles) ? saved.projectiles : [],
                      started: Boolean(saved.started), gameOver: Boolean(saved.gameOver),
                      choosingPower: Boolean(saved.choosingPower)
                    } : null;
                    if (testMode) {
                      Object.assign(player, saved.trainingPlayer);
                      activeWorldId = 'forest'; activeWorld = worlds.forest;
                      enemies = Array.isArray(saved.trainingEnemies) ? saved.trainingEnemies : [];
                      projectiles = Array.isArray(saved.trainingProjectiles) ? saved.trainingProjectiles : [];
                      started = true; gameOver = false; choosingPower = false;
                    }
                    hubPicker.style.display = started || saved.showingWorldPicker ? 'none' : 'grid';
                    worldPicker.style.display = saved.showingWorldPicker && !started ? 'grid' : 'none';
                    classPicker.style.display = 'none';
                    testClassPicker.style.display = 'none';
                    powerPicker.style.display = choosingPower ? 'grid' : 'none';
                    refresh();
                    refreshRaidRecords();
                  } catch { reset(); }
                }
                function refresh() {
                  ui.health.textContent = Math.ceil(player.hp) + ' / ' + player.maxHp;
                  ui.level.textContent = player.level;
                  ui.raid.textContent = testMode ? 'Treino' : raid + ' / ' + maxRaids;
                  ui.xp.textContent = player.xp + ' / ' + player.level * 30;
                  ui.gold.textContent = player.gold;
                  ui.dice.textContent = player.dice;
                  ui.potions.textContent = player.potions;
                  hubUi.gold.textContent = player.gold;
                  hubUi.dice.textContent = player.dice;
                  hubUi.classStatus.textContent = rolledClassType
                    ? 'Classe sorteada: ' + classDefinitions[rolledClassType].name + '. Você usará essa classe na próxima aventura.'
                    : 'Você ainda não sorteou uma classe.';
                  const weaponCost = 20 + weaponLevel * 15;
                  hubUi.classStatus.textContent = rolledClassType
                    ? 'Classe sorteada: ' + classDefinitions[rolledClassType].name + '. Cada sorteio custa 1 dado; criaturas têm 10% de chance de deixá-lo.'
                    : 'Sem classe sorteada? Você pode partir como uma Criaturinha com 100 de vida e pouco dano. Cada sorteio custa 1 dado.';
                  document.getElementById('rollClass').textContent = 'Sortear classe · 1 🎲';
                  document.getElementById('rollClass').disabled = player.dice < 1;
                  hubUi.weaponStatus.textContent = weaponLevel >= maxWeaponLevel
                    ? 'Limite de melhorias atingido: +' + maxWeaponLevel + ' de dano.'
                    : 'Melhorias compradas: ' + weaponLevel + '/' + maxWeaponLevel + ' · Próxima melhoria: +' + (weaponLevel + 1) + ' de dano.';
                  hubUi.buyWeapon.textContent = weaponLevel >= maxWeaponLevel ? 'Melhorias no máximo' : 'Comprar melhoria · ' + weaponCost + ' ouro';
                  hubUi.buyWeapon.disabled = player.gold < weaponCost || weaponLevel >= maxWeaponLevel;
                  hubUi.start.disabled = false;
                  hubUi.start.textContent = rolledClassType ? 'Iniciar aventura' : 'Iniciar como Criaturinha';
                  saveProgress();
                }
                function collides(x, y, radius) {
                  if (x < radius || y < radius || x > world.width - radius || y > world.height - radius) return true;
                  return walls.some(w => x + radius > w.x && x - radius < w.x + w.w && y + radius > w.y && y - radius < w.y + w.h);
                }
                function spawnSlime(x, y, index, isBoss = false) {
                  const creatures = activeWorld.creatures;
                  const type = creatures[Math.min(creatures.length - 1, Math.floor((raid - 1 + index) / 2))];
                  const growth = 1 + (raid - 1) * 0.035;
                  const bossTier = Math.floor(raid / 5);
                  const bossMultiplier = isBoss ? 6 + bossTier * 0.55 : 1;
                  const hp = Math.ceil((6 + raid * 2 + type.extraHp) * activeWorld.difficulty * growth * bossMultiplier);
                  const damage = Math.ceil((7 + raid + type.damage) * activeWorld.difficulty * (1 + (raid - 1) * 0.015) * (isBoss ? 1.5 + bossTier * 0.04 : 1));
                  return { x, y, r: isBoss ? 27 + Math.floor(bossTier / 3) : 14 + Math.floor(type.extraHp / 3), hp, maxHp: hp, speed: (42 + Math.random() * 12 + raid * 4 + type.speed) * (isBoss ? 0.8 + bossTier * 0.015 : 1), hit: 0, poisoned: 0, poisonTick: 0, poisonDamage: 0, wobble: Math.random() * 6, name: isBoss ? 'CHEFE: ' + type.name : type.name, color: type.color, damage, boss: isBoss };
                }
                function spawnRaid() {
                  const spots = [[610, 470], [990, 480], [540, 700], [1050, 700], [800, 360], [800, 830], [350, 570], [1250, 600], [760, 250], [850, 1000]];
                  const count = 4 + Math.floor((raid - 1) / 10);
                  const bossRaid = raid % 5 === 0;
                  enemies = Array.from({ length: count + (bossRaid ? 1 : 0) }, (_, i) => {
                    const [x, y] = spots[i % spots.length];
                    return spawnSlime(x + (Math.random() - 0.5) * 50, y + (Math.random() - 0.5) * 50, i, bossRaid && i === count);
                  });
                }
                function reset() {
                  player.x = 800; player.y = 600; player.hp = 100; player.maxHp = 100; player.shield = 0; player.level = 1; player.xp = 0; player.potions = 3; player.speed = 190; player.damage = 1; player.reach = 58; player.className = ''; player.shotsFired = 0; player.attack = 0; player.hurt = 0;
                  raid = 1; enemies = []; projectiles = []; choosingPower = false; powerPicker.style.display = 'none'; activeWorld = null; activeWorldId = null;
                  gameOver = false; started = false; testMode = false; trainingSnapshot = null;
                  hubPicker.style.display = 'grid'; worldPicker.style.display = 'none'; classPicker.style.display = 'none'; testClassPicker.style.display = 'none';
                  say('Bem-vindo à ilha! Visite as lojas para se preparar.'); refresh(); refreshRaidRecords();
                }
                function rollClass() {
                  if (player.dice < 1) { say('Você precisa de um dado para sortear uma classe. Derrote criaturas para tentar conseguir um.'); return; }
                  player.dice--;
                  classRollCount++;
                  const roll = Math.random() * 100;
                  rolledClassType = roll < 35 ? 'warrior'
                    : roll < 65 ? 'ranger'
                    : roll < 85 ? 'paladin'
                    : roll < 95 ? 'rogue'
                    : 'mage';
                  say('Você sorteou a classe ' + classDefinitions[rolledClassType].name + '!');
                  refresh();
                }
                function buyWeapon() {
                  if (weaponLevel >= maxWeaponLevel) { say('Você já atingiu o máximo de melhorias.'); return; }
                  const cost = 20 + weaponLevel * 15;
                  if (player.gold < cost) { say('Ouro insuficiente para comprar esta melhoria.'); return; }
                  player.gold -= cost;
                  weaponLevel++;
                  say('Melhoria comprada! Dano aumentado em 1.');
                  refresh();
                }
                function startAdventure() {
                  hubPicker.style.display = 'none';
                  worldPicker.style.display = 'grid';
                  say('Escolha o mundo da sua aventura!');
                }
                function openTestClasses() {
                  testClassPicker.style.display = 'grid';
                }
                function chooseTestClass(type) {
                  if (!classDefinitions[type]) return;
                  testClassPicker.style.display = 'none';
                  trainingSnapshot = JSON.parse(JSON.stringify({
                    player, raid, activeWorldId, enemies, projectiles, started, gameOver, choosingPower
                  }));
                  testMode = true;
                  activeWorld = worlds.forest; activeWorldId = 'forest';
                  const chosen = classDefinitions[type];
                  player.x = 800; player.y = 600; player.className = chosen.name;
                  player.maxHp = chosen.hp; player.hp = chosen.hp; player.shield = 0;
                  player.speed = chosen.speed; player.damage = chosen.damage; player.reach = chosen.reach;
                  player.shotsFired = 0; player.attack = 0; player.hurt = 0;
                  started = true; gameOver = false; choosingPower = false;
                  projectiles = [];
                  const dummySpots = [[650, 500], [750, 450], [850, 450], [950, 500], [800, 760]];
                  enemies = dummySpots.map(([x, y], i) => ({
                    x, y, r: 18, hp: 999999, maxHp: 999999, speed: 0, hit: 0,
                    poisoned: 0, poisonTick: 0, poisonDamage: 0, wobble: 0,
                    name: 'Boneco de treino ' + (i + 1), color: '#b9824b', damage: 0, boss: false, dummy: true
                  }));
                  hubPicker.style.display = 'none';
                  worldPicker.style.display = 'none';
                  powerPicker.style.display = 'none';
                  say('Ilha de testes: ataque os bonecos; eles não recebem dano nem dão recompensas.');
                  refresh(); canvas.focus();
                }
                function exitTestMode() {
                  if (!testMode || !trainingSnapshot) return;
                  Object.assign(player, trainingSnapshot.player);
                  raid = trainingSnapshot.raid; activeWorldId = trainingSnapshot.activeWorldId;
                  activeWorld = activeWorldId ? worlds[activeWorldId] : null;
                  enemies = trainingSnapshot.enemies; projectiles = trainingSnapshot.projectiles;
                  started = trainingSnapshot.started; gameOver = trainingSnapshot.gameOver;
                  choosingPower = trainingSnapshot.choosingPower;
                  testMode = false; trainingSnapshot = null;
                  hubPicker.style.display = started ? 'none' : 'grid';
                  worldPicker.style.display = 'none'; powerPicker.style.display = choosingPower ? 'grid' : 'none';
                  say('Você voltou da ilha de testes. Seu progresso foi preservado.');
                  refresh(); refreshRaidRecords();
                }
                function chooseWorld(type) {
                  if (!worlds[type]) return;
                  activeWorld = worlds[type];
                  activeWorldId = type;
                  worldPicker.style.display = 'none';
                  chooseClass(rolledClassType);
                }
                function chooseClass(type) {
                  const chosen = classDefinitions[type] || classDefinitions.creature;
                  player.className = chosen.name; player.maxHp = chosen.hp; player.hp = chosen.hp;
                  player.speed = chosen.speed; player.damage = chosen.damage + weaponLevel; player.reach = chosen.reach;
                  started = true; classPicker.style.display = 'none'; spawnRaid(); say('Você é ' + chosen.name + '! A Raid 1 começou.'); refresh(); canvas.focus();
                }
                function finishDefeats(defeated) {
                  if (!defeated) return;
                  say('Slime derrotado! +' + (defeated * 10) + ' XP');
                  while (player.xp >= player.level * 30) {
                    player.xp -= player.level * 30; player.level++; player.maxHp += 15; player.hp = player.maxHp;
                    say('Subiu para o nível ' + player.level + '! Vida restaurada.');
                  }
                  if (enemies.length === 0) {
                    saveRaidRecord(activeWorldId, raid);
                    if (raid < maxRaids) {
                      raid++;
                      choosingPower = true;
                      powerPicker.style.display = 'grid';
                      say('Raid concluída! Escolha um poder antes de continuar.');
                    } else {
                      gameOver = true;
                      say('Você venceu todas as raids da floresta! Parabéns!');
                    }
                  }
                  refresh();
                }
                function hitEnemy(enemy, damage) {
                  if (enemy.dummy) { enemy.hit = 0.2; return 0; }
                  enemy.hp -= damage;
                  if (enemy.hp > 0) return 0;
                  const index = enemies.indexOf(enemy);
                  if (index < 0) return 0;
                  enemies.splice(index, 1);
                  player.xp += 10; player.gold += 2 + Math.floor(Math.random() * 5);
                  if (Math.random() < 0.1) player.dice++;
                  return 1;
                }
                function swing(targetEnemy = null) {
                  if (gameOver || !started || choosingPower || player.attack > 0) return;
                  if ((player.className === 'Mago' || player.className === 'Arqueiro') && targetEnemy) {
                    const dx = targetEnemy.x - player.x, dy = targetEnemy.y - player.y;
                    const distance = Math.hypot(dx, dy);
                    if (distance > player.reach + targetEnemy.r) { say('Chegue mais perto do slime para atacar!'); return; }
                    player.faceX = dx / distance; player.faceY = dy / distance;
                    const speed = player.className === 'Mago' ? 360 : 520;
                    player.shotsFired++;
                    const isSpecial = player.shotsFired % 3 === 0;
                    projectiles.push({ x: player.x + player.faceX * 16, y: player.y + player.faceY * 16, vx: player.faceX * speed, vy: player.faceY * speed, damage: player.damage + (player.className === 'Arqueiro' && isSpecial ? player.damage * 0.02 : 0), type: player.className === 'Mago' ? 'magic' : 'arrow', special: isSpecial, life: distance / speed + 0.35 });
                    player.attack = 0.24;
                    return;
                  }
                  player.attack = 0.24;
                  if (player.className === 'Mago' || player.className === 'Arqueiro') {
                    const speed = player.className === 'Mago' ? 360 : 520;
                    player.shotsFired++;
                    const isSpecial = player.shotsFired % 3 === 0;
                    projectiles.push({ x: player.x + player.faceX * 16, y: player.y + player.faceY * 16, vx: player.faceX * speed, vy: player.faceY * speed, damage: player.damage + (player.className === 'Arqueiro' && isSpecial ? player.damage * 0.02 : 0), type: player.className === 'Mago' ? 'magic' : 'arrow', special: isSpecial, life: player.reach / speed });
                    return;
                  }
                  let defeated = 0;
                  for (const enemy of [...enemies]) {
                    const dx = enemy.x - player.x, dy = enemy.y - player.y;
                    const distance = Math.hypot(dx, dy);
                    const along = dx * player.faceX + dy * player.faceY;
                    const across = Math.abs(dx * player.faceY - dy * player.faceX);
                    const inRange = targetEnemy === enemy
                      ? distance <= player.reach + enemy.r
                      : along > -4 && along < player.reach && across < 34;
                    if (inRange && (!targetEnemy || targetEnemy === enemy)) defeated += hitEnemy(enemy, player.damage);
                  }
                  finishDefeats(defeated);
                }
                function choosePower(type) {
                  if (!choosingPower) return;
                  if (type === 'shield') { player.shield += 60; say('Escudo reforçado!'); }
                  if (type === 'health') { player.maxHp += 25; player.hp = Math.min(player.maxHp, player.hp + 25); say('Vitalidade aumentada!'); }
                  if (type === 'damage') { player.damage++; say('Seu ataque ficou mais forte!'); }
                  if (type === 'potion') { player.potions += 2; say('Você recebeu duas poções!'); }
                  choosingPower = false;
                  powerPicker.style.display = 'none';
                  spawnRaid();
                  refresh();
                }
                function drinkPotion() {
                  if (gameOver || choosingPower) return;
                  if (player.potions > 0 && player.hp < player.maxHp) {
                    player.potions--; player.hp = Math.min(player.maxHp, player.hp + 45); say('Poção usada: vida recuperada!'); refresh();
                  } else if (player.potions === 0) say('Você não tem mais poções.');
                  else say('Sua vida já está cheia!');
                }
                function update(dt) {
                  if (gameOver || !started || choosingPower) return;
                  player.attack = Math.max(0, player.attack - dt); player.hurt = Math.max(0, player.hurt - dt);
                  let dx = 0, dy = 0;
                  if (keys.has('ArrowLeft') || keys.has('a')) dx--;
                  if (keys.has('ArrowRight') || keys.has('d')) dx++;
                  if (keys.has('ArrowUp') || keys.has('w')) dy--;
                  if (keys.has('ArrowDown') || keys.has('s')) dy++;
                  if (dx || dy) {
                    const length = Math.hypot(dx, dy); dx /= length; dy /= length;
                    player.faceX = dx; player.faceY = dy;
                    const nx = player.x + dx * player.speed * dt, ny = player.y + dy * player.speed * dt;
                    if (!collides(nx, player.y, player.r)) player.x = nx;
                    if (!collides(player.x, ny, player.r)) player.y = ny;
                  }
                  for (const enemy of enemies) {
                    enemy.hit = Math.max(0, enemy.hit - dt);
                    if (enemy.dummy) continue;
                    const ex = player.x - enemy.x, ey = player.y - enemy.y, distance = Math.hypot(ex, ey);
                    if (distance > 25 && distance < 340) {
                      const mx = ex / distance * enemy.speed * dt, my = ey / distance * enemy.speed * dt;
                      if (!collides(enemy.x + mx, enemy.y, enemy.r)) enemy.x += mx;
                      if (!collides(enemy.x, enemy.y + my, enemy.r)) enemy.y += my;
                    }
                    if (enemy.poisoned > 0) {
                      enemy.poisoned = Math.max(0, enemy.poisoned - dt);
                      enemy.poisonTick -= dt;
                      if (enemy.poisonTick <= 0) {
                        const defeated = hitEnemy(enemy, enemy.poisonDamage);
                        enemy.poisonTick = 0.5;
                        finishDefeats(defeated);
                      }
                    }
                    if (distance < player.r + enemy.r + 2 && enemy.hit <= 0) {
                      let damage = enemy.damage;
                      const absorbed = Math.min(player.shield, damage);
                      player.shield -= absorbed; damage -= absorbed;
                      player.hp -= damage; enemy.hit = 0.8; player.hurt = 0.22; refresh();
                      if (player.hp <= 0) { player.hp = 0; gameOver = true; say('Você caiu na floresta! Recomece a aventura.'); }
                    }
                  }
                  for (let i = projectiles.length - 1; i >= 0; i--) {
                    const shot = projectiles[i];
                    shot.x += shot.vx * dt; shot.y += shot.vy * dt; shot.life -= dt;
                    const target = enemies.find(enemy => Math.hypot(enemy.x - shot.x, enemy.y - shot.y) < enemy.r + (shot.type === 'magic' ? 7 : 5));
                    if (target) {
                      const defeated = hitEnemy(target, shot.damage);
                      if (!defeated && !target.dummy && shot.type === 'magic' && shot.special) {
                        target.poisoned = 2;
                        target.poisonTick = 0.5;
                        target.poisonDamage = Math.max(1, Math.ceil(player.damage * 0.25));
                      }
                      projectiles.splice(i, 1);
                      finishDefeats(defeated);
                    } else if (shot.life <= 0 || collides(shot.x, shot.y, 3)) projectiles.splice(i, 1);
                  }
                }
                function drawTree(x, y, size) {
                  ctx.fillStyle = '#263d2c'; ctx.fillRect(x - 4, y + size * 0.35, 9, size * 0.55);
                  ctx.fillStyle = '#28563a'; ctx.beginPath(); ctx.arc(x, y, size * 0.62, 0, Math.PI * 2); ctx.fill();
                  ctx.fillStyle = '#39744a'; ctx.beginPath(); ctx.arc(x - size * 0.2, y - size * 0.18, size * 0.35, 0, Math.PI * 2); ctx.fill();
                  ctx.fillStyle = '#5c9657'; ctx.beginPath(); ctx.arc(x + size * 0.14, y - size * 0.24, size * 0.15, 0, Math.PI * 2); ctx.fill();
                }
                function draw() {
                  const cameraX = Math.max(0, Math.min(world.width - W, player.x - W / 2));
                  const cameraY = Math.max(0, Math.min(world.height - H, player.y - H / 2));
                  ctx.clearRect(0, 0, W, H);
                  ctx.fillStyle = activeWorld ? activeWorld.background : '#47734b'; ctx.fillRect(0, 0, W, H);
                  ctx.save(); ctx.translate(-cameraX, -cameraY);
                  for (let x = 0; x < world.width; x += 48) for (let y = 0; y < world.height; y += 48) {
                    const n = (x * 13 + y * 7) % 11;
                    if (n < 3) { ctx.fillStyle = n === 0 ? '#568052' : '#3f6b46'; ctx.fillRect(x + (n * 5), y + 10, 3, 5); }
                    if ((x > 745 && x < 850) || (y > 550 && y < 650)) { ctx.fillStyle = '#806e4d'; ctx.fillRect(x, y, 48, 48); ctx.fillStyle = '#917c56'; ctx.fillRect(x + 3, y + 5, 40, 3); }
                  }
                  ctx.fillStyle = '#263a2b'; ctx.fillRect(0, 0, world.width, 18); ctx.fillRect(0, world.height - 18, world.width, 18); ctx.fillRect(0, 0, 18, world.height); ctx.fillRect(world.width - 18, 0, 18, world.height);
                  for (const w of walls) {
                    ctx.fillStyle = '#344331'; ctx.fillRect(w.x - 7, w.y - 7, w.w + 14, w.h + 14);
                    ctx.fillStyle = '#92764d'; ctx.fillRect(w.x, w.y, w.w, w.h);
                    ctx.fillStyle = '#ad8b59'; ctx.fillRect(w.x + 8, w.y + 8, w.w - 16, 8);
                    ctx.fillStyle = '#746044'; ctx.fillRect(w.x + 12, w.y + 24, w.w - 24, w.h - 34);
                  }
                  for (let i = 0; i < 36; i++) {
                    const tx = 70 + ((i * 191 + 53) % 1450), ty = 70 + ((i * 127 + 89) % 1050);
                    if (!walls.some(w => tx > w.x - 48 && tx < w.x + w.w + 48 && ty > w.y - 48 && ty < w.y + w.h + 48) && Math.hypot(tx - 800, ty - 600) > 95) drawTree(tx, ty, 20 + (i % 3) * 4);
                  }
                  for (const enemy of enemies) {
                    if (enemy.dummy) {
                      ctx.fillStyle = '#1e392c66'; ctx.beginPath(); ctx.ellipse(enemy.x, enemy.y + 17, 19, 7, 0, 0, Math.PI * 2); ctx.fill();
                      ctx.fillStyle = enemy.hit > 0 ? '#fff0c4' : '#80552f'; ctx.fillRect(enemy.x - 5, enemy.y + 2, 10, 18);
                      ctx.fillStyle = enemy.hit > 0 ? '#fff0c4' : '#b9824b'; ctx.fillRect(enemy.x - 12, enemy.y - 10, 24, 14);
                      ctx.fillStyle = '#d7b178'; ctx.fillRect(enemy.x - 9, enemy.y - 7, 18, 7);
                      ctx.fillStyle = '#80552f'; ctx.fillRect(enemy.x - 15, enemy.y + 3, 4, 13); ctx.fillRect(enemy.x + 11, enemy.y + 3, 4, 13);
                      ctx.fillStyle = '#473426'; ctx.fillRect(enemy.x - 7, enemy.y - 5, 3, 3); ctx.fillRect(enemy.x + 4, enemy.y - 5, 3, 3);
                      ctx.fillStyle = '#fff4c4'; ctx.font = '10px system-ui'; ctx.textAlign = 'center'; ctx.fillText(enemy.name, enemy.x, enemy.y - 18); ctx.textAlign = 'left';
                      continue;
                    }
                    const enemyWidth = enemy.boss ? enemy.r * 2.2 : enemy.r + 1;
                    const enemyHeight = enemy.boss ? enemy.r * 1.65 : 12 + Math.sin(performance.now() / 150 + enemy.wobble) * 2;
                    ctx.fillStyle = '#1e392c66'; ctx.beginPath(); ctx.ellipse(enemy.x, enemy.y + enemyHeight * 0.75, enemyWidth * 0.8, enemy.boss ? 12 : 7, 0, 0, Math.PI * 2); ctx.fill();
                    ctx.fillStyle = enemy.hit > 0 ? '#f7f1ce' : enemy.color; ctx.beginPath(); ctx.ellipse(enemy.x, enemy.y, enemyWidth, enemyHeight, 0, 0, Math.PI * 2); ctx.fill();
                    ctx.fillStyle = '#263c2d'; ctx.fillRect(enemy.x - 6, enemy.y - 2, 3, 4); ctx.fillRect(enemy.x + 4, enemy.y - 2, 3, 4);
                    if (enemy.boss) { ctx.fillStyle = '#f5cf54'; ctx.beginPath(); ctx.moveTo(enemy.x - 13, enemy.y - enemyHeight + 5); ctx.lineTo(enemy.x - 9, enemy.y - enemyHeight - 8); ctx.lineTo(enemy.x - 3, enemy.y - enemyHeight + 1); ctx.lineTo(enemy.x + 3, enemy.y - enemyHeight - 9); ctx.lineTo(enemy.x + 9, enemy.y - enemyHeight + 1); ctx.lineTo(enemy.x + 14, enemy.y - enemyHeight + 5); ctx.fill(); }
                    const barWidth = enemy.boss ? 54 : 32, barY = enemy.y - enemyHeight - (enemy.boss ? 20 : 13);
                    ctx.fillStyle = '#4b2828'; ctx.fillRect(enemy.x - barWidth / 2, barY, barWidth, 5);
                    ctx.fillStyle = enemy.poisoned > 0 ? '#a4ff55' : enemy.boss ? '#ffb347' : '#ed6860'; ctx.fillRect(enemy.x - barWidth / 2, barY, barWidth * Math.max(0, enemy.hp) / enemy.maxHp, 5);
                    ctx.fillStyle = '#fff4c4'; ctx.font = enemy.boss ? 'bold 12px system-ui' : '10px system-ui'; ctx.textAlign = 'center'; ctx.fillText(enemy.name, enemy.x, barY - 4); ctx.textAlign = 'left';
                  }
                  for (const shot of projectiles) {
                    const angle = Math.atan2(shot.vy, shot.vx);
                    if (shot.type === 'magic') {
                      ctx.save(); ctx.shadowColor = shot.special ? '#a4ff55' : '#55dfff'; ctx.shadowBlur = 14;
                      ctx.fillStyle = shot.special ? '#a4ff55' : '#55dfff'; ctx.beginPath(); ctx.arc(shot.x, shot.y, 7, 0, Math.PI * 2); ctx.fill();
                      ctx.fillStyle = '#e8fbff'; ctx.beginPath(); ctx.arc(shot.x - 2, shot.y - 2, 2.5, 0, Math.PI * 2); ctx.fill(); ctx.restore();
                    } else {
                      ctx.save(); ctx.translate(shot.x, shot.y); ctx.rotate(angle);
                      ctx.strokeStyle = shot.special ? '#ff7b32' : '#d8bd7b'; ctx.lineWidth = shot.special ? 3 : 2; ctx.beginPath(); ctx.moveTo(-8, 0); ctx.lineTo(7, 0); ctx.stroke();
                      ctx.fillStyle = shot.special ? '#ffb347' : '#d8bd7b'; ctx.beginPath(); ctx.moveTo(10, 0); ctx.lineTo(4, -3); ctx.lineTo(4, 3); ctx.fill();
                      ctx.restore();
                    }
                  }
                  ctx.fillStyle = '#0005'; ctx.beginPath(); ctx.ellipse(player.x, player.y + 12, 12, 6, 0, 0, Math.PI * 2); ctx.fill();
                  if (started && weaponLevel > 0) {
                    ctx.save();
                    ctx.strokeStyle = weaponLevel >= 5 ? '#ffe37b' : '#72e8ff';
                    ctx.lineWidth = Math.min(2 + weaponLevel * 0.35, 5);
                    ctx.shadowColor = ctx.strokeStyle;
                    ctx.shadowBlur = 5 + Math.min(weaponLevel * 2, 18);
                    ctx.beginPath(); ctx.ellipse(player.x, player.y + 4, 19 + Math.min(weaponLevel, 8), 22 + Math.min(weaponLevel, 8), 0, 0, Math.PI * 2); ctx.stroke();
                    ctx.restore();
                  }
                  const skin = player.hurt > 0 ? '#ff8a75' : '#e7bd82';
                  if (player.className === 'Criaturinha') {
                    // Visual humano simples para a classe inicial.
                    ctx.fillStyle = '#33404a'; ctx.fillRect(player.x - 7, player.y + 8, 5, 10); ctx.fillRect(player.x + 2, player.y + 8, 5, 10);
                    ctx.fillStyle = '#596b72'; ctx.fillRect(player.x - 9, player.y + 16, 7, 3); ctx.fillRect(player.x + 2, player.y + 16, 7, 3);
                    ctx.fillStyle = player.hurt > 0 ? '#ff8a75' : '#557d55';
                    ctx.fillRect(player.x - 9, player.y - 1, 18, 12);
                    ctx.fillRect(player.x - 12, player.y, 4, 10); ctx.fillRect(player.x + 8, player.y, 4, 10);
                    ctx.fillStyle = player.hurt > 0 ? '#ff8a75' : '#e7bd82';
                    ctx.fillRect(player.x - 6, player.y - 10, 12, 10);
                    ctx.fillStyle = '#50392d'; ctx.fillRect(player.x - 7, player.y - 13, 14, 5);
                    ctx.fillRect(player.x - 6, player.y - 10, 3, 2); ctx.fillRect(player.x + 3, player.y - 10, 3, 2);
                    ctx.fillStyle = '#263c2d'; ctx.fillRect(player.x - 4, player.y - 6, 2, 2); ctx.fillRect(player.x + 3, player.y - 6, 2, 2);
                  } else if (player.className === 'Guerreiro') {
                    // Capa, armadura segmentada e elmo dourado.
                    ctx.fillStyle = '#71342f'; ctx.beginPath(); ctx.moveTo(player.x - 9, player.y + 2); ctx.lineTo(player.x + 9, player.y + 2); ctx.lineTo(player.x + 13, player.y + 16); ctx.lineTo(player.x - 12, player.y + 16); ctx.fill();
                    ctx.fillStyle = '#252d35'; ctx.fillRect(player.x - 8, player.y + 12, 6, 5); ctx.fillRect(player.x + 2, player.y + 12, 6, 5);
                    ctx.fillStyle = '#9daeb5'; ctx.fillRect(player.x - 10, player.y + 1, 20, 12);
                    ctx.fillStyle = '#d2dadd'; ctx.fillRect(player.x - 7, player.y + 3, 14, 7);
                    ctx.fillStyle = '#758b96'; ctx.fillRect(player.x - 2, player.y + 3, 4, 8);
                    ctx.fillStyle = '#d8ad57'; ctx.fillRect(player.x - 11, player.y + 1, 5, 5); ctx.fillRect(player.x + 6, player.y + 1, 5, 5);
                    ctx.fillStyle = '#754d32'; ctx.fillRect(player.x - 10, player.y + 10, 20, 3);
                    ctx.fillStyle = '#f0cf6a'; ctx.fillRect(player.x - 2, player.y + 10, 4, 4);
                    ctx.fillStyle = '#b7c2c3'; ctx.fillRect(player.x - 8, player.y - 8, 16, 10);
                    ctx.fillStyle = '#e0e7e5'; ctx.fillRect(player.x - 6, player.y - 7, 12, 5);
                    ctx.fillStyle = '#d8ad57'; ctx.fillRect(player.x - 10, player.y - 9, 20, 3); ctx.fillRect(player.x - 8, player.y - 12, 16, 3);
                    ctx.fillStyle = '#a77a35'; ctx.fillRect(player.x - 2, player.y - 12, 4, 3);
                    ctx.fillStyle = skin; ctx.fillRect(player.x - 4, player.y - 4, 8, 3);
                    ctx.fillStyle = '#34434a'; ctx.fillRect(player.x - 5, player.y - 2, 3, 2); ctx.fillRect(player.x + 3, player.y - 2, 3, 2);
                    ctx.fillStyle = '#d8c69b'; ctx.fillRect(player.x - 14, player.y + 4, 4, 8);
                  } else if (player.className === 'Arqueiro') {
                    // Capa verde, capuz, aljava e arco de madeira.
                    ctx.fillStyle = '#244c38'; ctx.beginPath(); ctx.moveTo(player.x - 8, player.y); ctx.lineTo(player.x + 8, player.y); ctx.lineTo(player.x + 12, player.y + 16); ctx.lineTo(player.x - 12, player.y + 16); ctx.fill();
                    ctx.fillStyle = '#775333'; ctx.fillRect(player.x + 5, player.y - 8, 6, 15);
                    ctx.fillStyle = '#d9bd78'; ctx.fillRect(player.x + 6, player.y - 10, 2, 6); ctx.fillRect(player.x + 9, player.y - 8, 2, 5);
                    ctx.fillStyle = '#39764a'; ctx.beginPath(); ctx.moveTo(player.x - 10, player.y + 2); ctx.lineTo(player.x + 9, player.y + 2); ctx.lineTo(player.x + 8, player.y + 14); ctx.lineTo(player.x - 8, player.y + 14); ctx.fill();
                    ctx.fillStyle = '#a97845'; ctx.fillRect(player.x - 8, player.y + 8, 16, 3);
                    ctx.fillStyle = '#e0c06c'; ctx.fillRect(player.x - 2, player.y + 8, 4, 4);
                    ctx.fillStyle = '#6c4a35'; ctx.fillRect(player.x - 7, player.y + 14, 5, 3); ctx.fillRect(player.x + 2, player.y + 14, 5, 3);
                    ctx.fillStyle = skin; ctx.fillRect(player.x - 5, player.y - 7, 10, 9);
                    ctx.fillStyle = '#245b39'; ctx.beginPath(); ctx.moveTo(player.x - 11, player.y - 4); ctx.lineTo(player.x, player.y - 16); ctx.lineTo(player.x + 11, player.y - 4); ctx.lineTo(player.x + 8, player.y + 1); ctx.lineTo(player.x - 8, player.y + 1); ctx.fill();
                    ctx.fillStyle = '#4c9860'; ctx.fillRect(player.x - 2, player.y - 12, 4, 5);
                    ctx.fillStyle = '#29372b'; ctx.fillRect(player.x - 5, player.y - 3, 3, 2); ctx.fillRect(player.x + 3, player.y - 3, 3, 2);
                    ctx.strokeStyle = '#d6bd84'; ctx.lineWidth = 2; ctx.beginPath(); ctx.arc(player.x + 11, player.y + 3, 9, -1.3, 1.3); ctx.stroke();
                    ctx.strokeStyle = '#aa8051'; ctx.lineWidth = 1; ctx.beginPath(); ctx.moveTo(player.x + 11, player.y - 6); ctx.lineTo(player.x + 11, player.y + 12); ctx.stroke();
                  } else if (player.className === 'Paladino') {
                    // Armadura clara, manto azul e emblema dourado.
                    ctx.fillStyle = '#315b78'; ctx.beginPath(); ctx.moveTo(player.x - 10, player.y + 2); ctx.lineTo(player.x + 10, player.y + 2); ctx.lineTo(player.x + 13, player.y + 17); ctx.lineTo(player.x - 13, player.y + 17); ctx.fill();
                    ctx.fillStyle = '#e2dfc8'; ctx.fillRect(player.x - 10, player.y + 1, 20, 12);
                    ctx.fillStyle = '#fff3d0'; ctx.fillRect(player.x - 7, player.y + 3, 14, 7);
                    ctx.fillStyle = '#c99f45'; ctx.fillRect(player.x - 2, player.y + 3, 4, 9); ctx.fillRect(player.x - 5, player.y + 5, 10, 3);
                    ctx.fillStyle = '#343c48'; ctx.fillRect(player.x - 8, player.y + 15, 6, 4); ctx.fillRect(player.x + 2, player.y + 15, 6, 4);
                    ctx.fillStyle = skin; ctx.fillRect(player.x - 5, player.y - 7, 10, 9);
                    ctx.fillStyle = '#d8d8d2'; ctx.fillRect(player.x - 8, player.y - 10, 16, 7);
                    ctx.fillStyle = '#f1eee2'; ctx.fillRect(player.x - 5, player.y - 8, 10, 4);
                    ctx.fillStyle = '#c99f45'; ctx.fillRect(player.x - 10, player.y - 11, 20, 3); ctx.fillRect(player.x - 2, player.y - 14, 4, 4);
                    ctx.fillStyle = '#334b5d'; ctx.fillRect(player.x - 4, player.y - 3, 3, 2); ctx.fillRect(player.x + 3, player.y - 3, 3, 2);
                    ctx.fillStyle = '#9fb8c7'; ctx.fillRect(player.x + 11, player.y + 2, 5, 12); ctx.fillStyle = '#d9bf69'; ctx.fillRect(player.x + 12, player.y + 5, 3, 5);
                  } else if (player.className === 'Ladino') {
                    // Capuz escuro, roupa violeta e adagas leves.
                    ctx.fillStyle = '#342746'; ctx.beginPath(); ctx.moveTo(player.x - 8, player.y); ctx.lineTo(player.x + 8, player.y); ctx.lineTo(player.x + 12, player.y + 16); ctx.lineTo(player.x - 12, player.y + 16); ctx.fill();
                    ctx.fillStyle = '#70458a'; ctx.fillRect(player.x - 8, player.y + 2, 16, 11);
                    ctx.fillStyle = '#c6a45d'; ctx.fillRect(player.x - 8, player.y + 8, 16, 3); ctx.fillRect(player.x - 2, player.y + 8, 4, 4);
                    ctx.fillStyle = '#262832'; ctx.fillRect(player.x - 7, player.y + 14, 5, 4); ctx.fillRect(player.x + 2, player.y + 14, 5, 4);
                    ctx.fillStyle = skin; ctx.fillRect(player.x - 5, player.y - 7, 10, 9);
                    ctx.fillStyle = '#30243f'; ctx.beginPath(); ctx.moveTo(player.x - 11, player.y - 4); ctx.lineTo(player.x, player.y - 17); ctx.lineTo(player.x + 11, player.y - 4); ctx.lineTo(player.x + 8, player.y + 1); ctx.lineTo(player.x - 8, player.y + 1); ctx.fill();
                    ctx.fillStyle = '#9a68b7'; ctx.fillRect(player.x - 3, player.y - 12, 6, 3);
                    ctx.fillStyle = '#282738'; ctx.fillRect(player.x - 5, player.y - 3, 3, 2); ctx.fillRect(player.x + 3, player.y - 3, 3, 2);
                    ctx.fillStyle = '#bfc7d2'; ctx.beginPath(); ctx.moveTo(player.x - 13, player.y + 5); ctx.lineTo(player.x - 10, player.y + 4); ctx.lineTo(player.x - 9, player.y + 14); ctx.lineTo(player.x - 12, player.y + 13); ctx.fill();
                    ctx.fillStyle = '#bfc7d2'; ctx.beginPath(); ctx.moveTo(player.x + 13, player.y + 5); ctx.lineTo(player.x + 10, player.y + 4); ctx.lineTo(player.x + 9, player.y + 14); ctx.lineTo(player.x + 12, player.y + 13); ctx.fill();
                  } else if (player.className === 'Mago') {
                    // Túnica com detalhes celestes, chapéu pontudo e cajado mágico.
                    ctx.fillStyle = '#33295a'; ctx.beginPath(); ctx.moveTo(player.x - 9, player.y + 1); ctx.lineTo(player.x + 9, player.y + 1); ctx.lineTo(player.x + 13, player.y + 17); ctx.lineTo(player.x - 13, player.y + 17); ctx.fill();
                    ctx.fillStyle = '#6547a1'; ctx.beginPath(); ctx.moveTo(player.x - 8, player.y + 1); ctx.lineTo(player.x + 8, player.y + 1); ctx.lineTo(player.x + 10, player.y + 14); ctx.lineTo(player.x - 10, player.y + 14); ctx.fill();
                    ctx.fillStyle = '#b5a2ef'; ctx.fillRect(player.x - 8, player.y + 12, 16, 2); ctx.fillRect(player.x - 2, player.y + 4, 4, 6);
                    ctx.fillStyle = '#ffe18a'; ctx.fillRect(player.x - 1, player.y + 5, 2, 2);
                    ctx.fillStyle = '#252342'; ctx.fillRect(player.x - 7, player.y + 15, 5, 3); ctx.fillRect(player.x + 2, player.y + 15, 5, 3);
                    ctx.fillStyle = skin; ctx.beginPath(); ctx.arc(player.x, player.y - 4, 7, 0, Math.PI * 2); ctx.fill();
                    ctx.fillStyle = '#352858'; ctx.fillRect(player.x - 5, player.y - 5, 3, 2); ctx.fillRect(player.x + 3, player.y - 5, 3, 2);
                    ctx.fillStyle = '#392c68'; ctx.beginPath(); ctx.moveTo(player.x - 12, player.y - 8); ctx.lineTo(player.x, player.y - 21); ctx.lineTo(player.x + 12, player.y - 8); ctx.fill();
                    ctx.fillStyle = '#7451aa'; ctx.fillRect(player.x - 10, player.y - 9, 20, 3);
                    ctx.fillStyle = '#75e6ed'; ctx.fillRect(player.x - 2, player.y - 14, 4, 3);
                    ctx.fillStyle = '#f3d477'; ctx.fillRect(player.x - 7, player.y - 7, 2, 2); ctx.fillRect(player.x + 5, player.y - 7, 2, 2);
                    ctx.strokeStyle = '#9b7447'; ctx.lineWidth = 3; ctx.beginPath(); ctx.moveTo(player.x + 11, player.y + 15); ctx.lineTo(player.x + 12, player.y - 10); ctx.stroke();
                    ctx.fillStyle = '#8beaff'; ctx.beginPath(); ctx.arc(player.x + 12, player.y - 11, 5, 0, Math.PI * 2); ctx.fill();
                    ctx.fillStyle = '#e9ffff'; ctx.fillRect(player.x + 10, player.y - 13, 2, 2);
                  }
                  ctx.fillStyle = '#f4dfaf'; ctx.fillRect(player.x - 7 + player.faceX * 3, player.y - 6 + player.faceY * 3, 3, 3);
                  if (player.attack > 0 && player.className === 'Guerreiro') {
                    const angle = Math.atan2(player.faceY, player.faceX);
                    ctx.save(); ctx.translate(player.x, player.y + 4); ctx.rotate(angle);
                    ctx.strokeStyle = '#f1e5c5'; ctx.lineWidth = 5; ctx.beginPath(); ctx.moveTo(12, -9); ctx.lineTo(31, -9); ctx.stroke();
                    ctx.strokeStyle = '#b98542'; ctx.lineWidth = 3; ctx.beginPath(); ctx.moveTo(11, -15); ctx.lineTo(11, -3); ctx.stroke();
                    ctx.restore();
                  }
                  ctx.restore();
                  ctx.fillStyle = '#17261dcc'; ctx.fillRect(12, H - 40, 160, 24);
                  ctx.fillStyle = '#f0d780'; ctx.font = '13px system-ui'; ctx.fillText('🌲 Raid ' + raid + '/' + maxRaids + ' · Slimes: ' + enemies.length, 20, H - 23);
                  ui.message.textContent = gameOver || performance.now() < noticeUntil ? messageText : testMode ? 'Ilha de testes · acerte os 5 bonecos sem perder progresso.' : 'Explore a floresta e derrote os slimes!';
                }
                function frame(time) { const dt = Math.min((time - lastTime) / 1000 || 0, 0.04); lastTime = time; update(dt); draw(); requestAnimationFrame(frame); }
                canvas.addEventListener('click', event => {
                  canvas.focus();
                  if (!started || gameOver || choosingPower || player.attack > 0) return;
                  const rect = canvas.getBoundingClientRect();
                  const screenX = (event.clientX - rect.left) * W / rect.width;
                  const screenY = (event.clientY - rect.top) * H / rect.height;
                  const cameraX = Math.max(0, Math.min(world.width - W, player.x - W / 2));
                  const cameraY = Math.max(0, Math.min(world.height - H, player.y - H / 2));
                  const worldX = screenX + cameraX, worldY = screenY + cameraY;
                  const target = enemies.find(enemy => Math.hypot(enemy.x - worldX, enemy.y - worldY) <= enemy.r + 12);
                  if (target) {
                    const dx = target.x - player.x, dy = target.y - player.y, distance = Math.hypot(dx, dy);
                    if (distance <= player.reach + target.r) {
                      player.faceX = dx / distance; player.faceY = dy / distance;
                      swing(target);
                    } else say('Chegue mais perto do slime para atacar!');
                  }
                });
                document.addEventListener('keydown', event => {
                  const key = event.key.length === 1 ? event.key.toLowerCase() : event.key;
                  if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', ' '].includes(event.key)) event.preventDefault();
                  keys.add(key);
                  if (!event.repeat && (event.key === ' ' || key === 'j')) swing();
                  if (!event.repeat && key === 'e') drinkPotion();
                });
                document.addEventListener('keyup', event => keys.delete(event.key.length === 1 ? event.key.toLowerCase() : event.key));
                window.addEventListener('blur', () => keys.clear());
                document.querySelectorAll('[data-key]').forEach(button => {
                  const key = button.dataset.key;
                  button.addEventListener('pointerdown', event => { event.preventDefault(); keys.add(key); button.setPointerCapture(event.pointerId); });
                  const stop = () => keys.delete(key);
                  button.addEventListener('pointerup', stop); button.addEventListener('pointercancel', stop); button.addEventListener('lostpointercapture', stop);
                });
                document.getElementById('mobileAttack').addEventListener('pointerdown', swing);
                document.getElementById('rollClass').addEventListener('click', rollClass);
                document.getElementById('buyWeapon').addEventListener('click', buyWeapon);
                document.getElementById('startAdventure').addEventListener('click', startAdventure);
                document.getElementById('testClasses').addEventListener('click', openTestClasses);
                document.querySelectorAll('[data-test-class]').forEach(button => button.addEventListener('click', () => chooseTestClass(button.dataset.testClass)));
                document.getElementById('rollClass').addEventListener('click', rollClass);
                document.getElementById('buyWeapon').addEventListener('click', buyWeapon);
                document.getElementById('startAdventure').addEventListener('click', startAdventure);
                document.querySelectorAll('[data-world]').forEach(button => button.addEventListener('click', () => chooseWorld(button.dataset.world)));
                document.querySelectorAll('[data-class]').forEach(button => button.addEventListener('click', () => chooseClass(button.dataset.class)));
                document.querySelectorAll('[data-power]').forEach(button => button.addEventListener('click', () => choosePower(button.dataset.power)));
                document.getElementById('restart').addEventListener('click', () => testMode ? exitTestMode() : reset());
                loadProgress(); refreshRaidRecords(); requestAnimationFrame(frame); setInterval(saveProgress, 1000); window.addEventListener('beforeunload', saveProgress);
              </script>
            </body>
            </html>
            """;
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello, World!");
    }
}
