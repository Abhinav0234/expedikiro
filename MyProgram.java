/*Required import statements for this project are written below. This imports all
required Java libraries for MyProgram including GUI components, graphics rendering,
event handling, and data structures. Preconditions include that these Java libraries are
available in the environment, while Postconditions include that classes from these libraries
can now be used throughout the program.*/
import javax.swing.*; 
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Color;

/* MyProgram Driver Class authored by Rohit, Abhinav, and Zack.
This class is the core game panel for this turn-based battle game which handles
important features such as rendering, taking in user input, performing animations,
instantiating different objects required for the game, and facilitating the overall
game flow. The player fights enemies via attacks, defends via parries, and can summon
special abilities while the UI continuously provides feedback through the implementation of
visualized health bars, status effects, upgrades, and attack/damage animations.
*/
public class MyProgram extends JPanel
{
    /*Instance variables of MyProgram are declared here. These variables maintain
    the complete state of the game including core objects such as the player, enemy,
    and battle system, user interface states such as menu and selections, animation and
    timing values, important visual assets for the game, and gameplay modifiers including
    upgrades and effects*/
    private Timer timer;
    private Player player;
    private Enemy enemy;
    private BattleManager battle;
    private Attack thunder;
    private Attack flame;
    private Attack quick;
    private Attack heavy;
    private String state = "PLAYER";
    private String battleText = "";
    private boolean menu = false;
    private boolean attacking = false;
    private boolean enemyAttacking = false;
    private boolean parryWindow = false;
    private boolean flashCrit= true;
    private boolean enemyDead = false;
    private boolean flashRestart = true;
    private boolean playerDead=false;
    private boolean bossFight=false;
    private boolean bossPhase2 = false;
    private boolean choosingUpgrade=false;
    private boolean upgradeChosen=false;
    private int playerDeathTimer=60;
    private int restartTimer = 0;
    private int deathTimer = 60;
    private ArrayList<DamageText> damageTexts;
    private int playerX = 100;
    private int enemyX = 600;
    private int attackTimer = 0;
    private int enemyAttackTimer = 0;
    private int attackEffectTimer=0;
    private int hitPauseTimer=0;
    private int textTimer = 0;
    private int parryTimer = 0;
    private int flashCritTimer = 0;
    private int critTimer=0;
    private int hitFlashTimer=0;
    private int pendingDamage=0; 
    private int resetTimer=0;
    private int menuSelection=1;
    private int shakeTimer=0;
    private int bonusDamage=0;
    private int bonusHeal=0;
    private int burnBonus=0;
    private int shakeStrength;
    private Image backgroundImg;
    private Font titleFont=new Font("SansSerif",Font.BOLD,20);
    private Font normalFont=new Font("SansSerif",Font.BOLD,14);
    private Color dark = new Color(0,0,0,170);
    private Color light = new Color(40,40,40,200);

    /*This constructor for MyProgram was created by Abhinav Boora which initializes
    the game by creating the player, enemy, battle manager, attack objects, ArrayList of
    DamageTexts objects, visual resources such as the background image for the game, and
    input/timer systems for keyboard input and the game timer loop. 
    Preconditions: None. Postconditions: The game is completely initialized 
    with all game objects, key input is enabled, and the timer begins to continuously update 
    the game at a fixed interval.*/
    public MyProgram() {
        player = new Player(100, 100, 300, 80, 120, 0);
        enemy = new Enemy(100, 500, 225, 300,200, 0);
        battle = new BattleManager(player, enemy);
        
        thunder = new Attack("Thunderous Fury", 5, 28);
        flame = new Attack("Flame Lacerations", 12, 20);
        quick = new Attack("Sonic Fury",6,12);
        heavy = new Attack("Heavy Pulverization", 18,30);
        
        damageTexts = new ArrayList<>();
        backgroundImg = new ImageIcon("images (4).jpg").getImage();
        
        /* Initializes key listener to listen for keyboard input. When any key
        is pressed, the key code is then passed to the handleKey(int key)
        method. Preconditions include that the program window is focused so that
        it may receive input, while Postconditions include that user input is 
        fully processed and affects the game state.*/
        addKeyListener(new KeyAdapter() {
           public void keyPressed(KeyEvent e) {
               handleKey(e.getKeyCode());
           } 
        });
        
        /*Instantiates a timer object of which runs every 16 milliseconds which
        is approximately 60 frames per second with each tick updating the game
        logic and redraws the screen by calling the update() and repaint() methods.
        Preconditions include that game objects have been initialized while
        Postconditions include that the game continuously updates and animates.*/
        timer = new Timer(16, new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               update();
               repaint();
           } 
        });
        /*This starts the timer loop so the game starts running with 
        preconditions that timer has been created and postconditions 
        that update() and repaint() methods are called repeatedly*/
        timer.start();
    }
    
    /* Authored by Abhinav Boora and Rohit Shivarajkumar, this method updates all game logic every frame
    through the utilization of timers for certain effects, animations, and the checking/transfer
    of states. Stores updating of the UI for critical attack, flashes of enemy and player after
    damage, the hit pause timer between attacks, and the determination of the value of certain
    boolean variables that dictate whether certain objects are drawn in paintCOmponent.
    Preconditions include that the game is running and necessary objects have been instantiated
    while Postconditions include the game state and animations.
    */
    public void update() {
        if(hitPauseTimer>0){
            hitPauseTimer--;
            return;
        }
        if(state.equals("WIN")&&!bossFight&&!upgradeChosen){
            choosingUpgrade=true;
        }
        if(state.equals("WIN")||state.equals("LOSE")) {
            restartTimer++;
            if (restartTimer%30==0){
                flashRestart=!(flashRestart);
            }
            return;
        }
        if(playerDead){
            playerDeathTimer--;
            if(playerDeathTimer<=0){
                state="LOSE";
            }
            return;
        }
        if (state.equals("CRITICAL")) {
            flashCritTimer++;
            critTimer--;
            if(flashCritTimer%20==0) {
                flashCrit = !(flashCrit);
            }
            if(critTimer<=0){
                state="ENEMY";
                enemy.getParrySystem().resetPosture();
            }
        }
        player.update();
        enemy.update();
        player.applyEffects(player,enemy);
        enemy.applyEffects(player,enemy);
        if(state.equals("ENEMY")) {
            //Abhinav
            //gets damages however not applied
            if(bossFight){
                BossEnemy boss = (BossEnemy) enemy;
                if(boss.isEnraged()){
                    pendingDamage=(int)(boss.chooseAttack() * 1.4);
                }else{
                    pendingDamage=boss.chooseAttack();
                }
            } else{
                pendingDamage=battle.getPendingEnemyDamage();
            }
            parryWindow = true;
            //20% chance for a special attack to occur
            if ((bossFight&&((BossEnemy)enemy).isUnblockableAttack()) || (!bossFight&&DamageHelper.chance(0.2))){
                state="SPECIAL_COUNTER";
                parryTimer=100;//WINDOW SHALL BE INTENTIONALLY INCREASED FOR DEMONSTRATION PURPOSES
                if (bossFight) {
                    battleText="BOSS USES DEVASTATING ATTACK! F TO COUNTER";
                } else {
                    battleText="UNBLOCKABLE ATTACK. HIT F FOR A COUNTER!";
                }
            } else {
                state = "PARRY";
                parryTimer=100;//WINDOW SHALL BE INTENTIONALLY INCREASED FOR DEMONSTRATION PURPOSES
                battleText="ENEMY IS ATTACKING WITH " + battle.getEnemyAttack() + ". HIT G TO PARRY!";
            }
            textTimer=60;
        }
        //Rohit
        if(bossFight){
            BossEnemy boss = (BossEnemy) enemy;
            if(boss.isEnraged()&&!bossPhase2){
                battleText="THE BOSS ENTERS PHASE 2!";
                textTimer=100;
                shakeTimer=30;
                hitFlashTimer=15;
                state="PLAYER";
                bossPhase2=true;
            }
        }
        //Abhinav
        if(state.equals("PARRY")||state.equals("SPECIAL_COUNTER")) {
            parryTimer --;
            if (parryTimer <= 0) {
                int recoveredAmount= DamageHelper.randomDamage(5,20);
                if (bossFight){
                    recoveredAmount*=2;
                }
                enemy.getParrySystem().reducePosture(recoveredAmount);
                if (state.equals("SPECIAL_COUNTER")) {
                    int dmg = (int)(player.getHP() * 0.75);
                    battle.applyDamageToPlayer(dmg);
                    player.addEffect(new PoisonEffect(5));
                    DamageText txt = new DamageText(player.getX() + player.getWidth()/2, player.getY() + 20, dmg, 30);
                    damageTexts.add(txt);
                    battleText="SPECIAL ATTACK LANDED!!!!! CRITICAL DAMAGE!!!";
                    textTimer = 60;
                } else {
                    doEnemyAttacks();
                }
                state="PLAYER";
                parryWindow=false;
            }
        }
        //Rohit
        if (attacking) {
            playerX+=5;
            player.setX(playerX);
            attackTimer--;
            if (attackTimer <= 0) {
                attacking = false;
                playerX = 100;
                player.setX(playerX);
            }
        }
        
        if (enemyAttacking) {
            enemyX-=5;
            enemy.setX(enemyX);
            enemyAttackTimer--;
            if (enemyAttackTimer <= 0) {
                enemyAttacking = false;
                enemyX = 550;
                if (bossFight){
                    enemyX = 350;
                }
                enemy.setX(enemyX);
            }
        }
        
        for (int i = damageTexts.size() - 1; i >= 0; i--) {
            DamageText text = damageTexts.get(i);
            text.update();
            if (!text.isAlive()) {
                damageTexts.remove(i);
            }
        }
        
        if (textTimer > 0) {
            textTimer--;
        }
        
        if (battle.isPlayerDead()&&!playerDead) {
            battleText="";
            playerDead=true;
            playerDeathTimer=60;
            damageTexts.clear();
        }
        
        
        if (battle.isEnemyDead() && !enemyDead) {
            enemyDead = true;
            deathTimer = 60;
            battleText="";
        }
        //Abhinav
        if(enemy.getParrySystem().isPostureBroken()) {
            if (!state.equals("CRITICAL")) {
                battleText = "POSTURE IS BROKEN! PRESS SPACE FOR A CRITICAL";
                textTimer = 60;
                state = "CRITICAL";
                critTimer=120;
            }
        }
        
        if (enemyDead) {
            deathTimer--;
            if(deathTimer<=0) {
                state="WIN";
            }
        }
    }
    /* This method was authored by Abhinav Boora, Rohit Shivarajkumar, and Zack Imtiaz. The handleKey Method handles all
    necessary keyboard input from the player by tracking KeyEvents and game states
    through the imported java.awt.event.KeyEvent. Preconditions include that a valid key is
    pressed while the postconditions include the game state or actions change based on input.
    The paramter of "int key" stores the key code that was pressed for key handling logic
    in the method.*/
    public void handleKey(int key) {
        if (state.equals("WIN") || state.equals("LOSE")) {
            if(key==KeyEvent.VK_R){
                restartGame(false);
            }
            if(key==KeyEvent.VK_B&&state.equals("WIN")) {
                restartGame(true);
            }
        }
        //Zack Imtiaz
        if (choosingUpgrade){
            if(key==KeyEvent.VK_1){
                bonusDamage+=3;
                choosingUpgrade=false;
                upgradeChosen=true;
                state="WIN";
            }
            if(key==KeyEvent.VK_2){
                bonusHeal+=5;
                choosingUpgrade=false;
                upgradeChosen=true;
                state="WIN";
            }
            if(key==KeyEvent.VK_3){
                burnBonus++;
                choosingUpgrade=false;
                upgradeChosen=true;
                state="WIN";
            }
            return;
        }
        if (state.equals("PLAYER")) {
            if (key == KeyEvent.VK_E) {
                menu = true;
                state = "MENU";
            }
        } else if (state.equals("MENU")) {
            if (key == KeyEvent.VK_E) {
                menu = false;
                state = "PLAYER";
                return;
            }
            if (key == KeyEvent.VK_1) {
                playerAttackHandler(thunder);
            }
            
            if (key == KeyEvent.VK_2) {
                playerAttackHandler(flame);
            }
            
            if (key == KeyEvent.VK_3) {
                player.heal(5 + bonusHeal);
                battleText = "PLAYER HEALS";
                textTimer = 60;
                state = "ENEMY";
                menu = false;
            }
            if (key == KeyEvent.VK_4) {
                playerAttackHandler(quick);
            }
            if(key == KeyEvent.VK_5) {
                playerAttackHandler(heavy);
            }
            if(key==KeyEvent.VK_UP) {
                menuSelection--;
                if(menuSelection<1) {
                    menuSelection=5;
                }
            }
            if(key==KeyEvent.VK_DOWN){
                menuSelection++;
                if(menuSelection>5) {
                    menuSelection=1;
                }
            }
            if(key==KeyEvent.VK_ENTER) {
                if(menuSelection == 1) {
                    playerAttackHandler(thunder);
                }
                if(menuSelection == 2) {
                    playerAttackHandler(flame);
                }
                if(menuSelection == 3) {
                    player.heal(10);
                    battleText="PLAYER HEALS";
                    textTimer=60;
                    state="ENEMY";
                    menu=false;
                }
                if(menuSelection==4){
                    playerAttackHandler(quick);
                }
                if(menuSelection==5){
                    playerAttackHandler(heavy);
                }
            }
        }
        //Abhinav
        if (state.equals("PARRY") && key == KeyEvent.VK_G) {
            double val = Math.random();
            int parryAmt = 0;
            if (bossFight){
                parryAmt=15;
                val = Math.random() * 1.2;
            } else{
                parryAmt=25;
            }
            if(val<0.25){
                enemy.getParrySystem().applyParry(parryAmt);
                DamageText dTxt = new DamageText(enemy.getX() + enemy.getWidth()/2, enemy.getY() + 20, pendingDamage, 30);
                damageTexts.add(dTxt);
                battleText="PERFECT PARRY!";
            } else if (val < 0.75){
                int reducedDmg=pendingDamage/2;
                battle.applyDamageToPlayer(reducedDmg);
                DamageText dTxt = new DamageText(player.getX() + player.getWidth()/2, player.getY() + 20, reducedDmg, 30);
                damageTexts.add(dTxt);
                enemy.getParrySystem().applyParry(parryAmt/2);
                battleText="PARTIAL BLOCK!";
                shakeTimer=8;
                hitFlashTimer=3;
            } else{
                if (bossFight){
                    shakeTimer = 20;
                } else {
                    shakeTimer=12;
                }
                hitFlashTimer=5;
                doEnemyAttacks();
                battleText="PARRY FAILED!";
            }
            textTimer = 60;
            attacking = true;
            attackTimer = 10;
            enemyAttacking = true;
            enemyAttackTimer = 10;
            state = "PLAYER";
            parryWindow = false;
            
        }
        //Zack Imtiaz
        if(state.equals("SPECIAL_COUNTER")&&key==KeyEvent.VK_F){
            enemy.getParrySystem().doSpecialCounter(50);
            battleText="SUCCESSFUL SPECIAL COUNTER!";
            textTimer=60;
            state="PLAYER";
            parryWindow=false;
        }
        //finsher deals 50% damage
        if (state.equals("CRITICAL") && key == KeyEvent.VK_SPACE) {
            int finisherDamage=(int)(enemy.getMaxHP()*0.50);
            enemy.getParrySystem().doFinisher(enemy,enemy.getMaxHP());
            damageTexts.add(new DamageText(enemy.getX() + enemy.getWidth()/2, enemy.getY() + 20, finisherDamage, 30));
            shakeTimer=20;
            hitFlashTimer=10;
            battleText = "CRITICAL HIT SUCCESSFULLY INFLICTED";
            textTimer=60;
            state = "ENEMY";
        }
    }
    /* Rohit Shivarajkumar authored this class which handles player attacks and applies
    damage and BurnEffects accordingly. Preconditions include that the attack parameter
    is not null, with a postcondition that the enemy takes damage and may receive
    certain status effects (e.g. BurnEffect of varying damage and duration based on the 
    particular attack used). The parameter "Attack attack" stores the attack object
    of the attack that is used by the player.
    */
    public void playerAttackHandler(Attack attack) {
        int damage = battle.playerAttack(attack) + bonusDamage;
        if(attack.getName().equals("Flame Lacerations")){
            enemy.addEffect(new BurnEffect(3, 3 + burnBonus));
        }
        if(attack.getName().equals("Sonic Fury")){
            enemy.addEffect(new BurnEffect(7, 3 + burnBonus));
        }
        DamageText txt = new DamageText(enemy.getX() + enemy.getWidth()/2, enemy.getY() + 20, damage, 30);
        damageTexts.add(txt);
        battleText = "You used " + attack.getName();
        textTimer = 60;
        attacking = true;
        attackTimer = 10;
        shakeTimer = 10;
        hitFlashTimer=5;
        hitPauseTimer=5;
        attackEffectTimer=10;
        state = "ENEMY";
        menu = false;
    }
    /*Zack Imtiaz completed the paintComponent method. This class draws all visual elements of the
    game screen, with certain elements only showing up based on the state of certain boolean
    variables which are altered in different methods based on player/enemy attacks, and different
    game states. Preconditions include that the Graphics object is valid, with the Postconditions
    including that game visuals are rendered to the screen based on the state of boolean variables
    such as menu. The parameter g is the graphics object that is used for drawing elements of the
    game visually in the graphics panel*/
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        int shakeX = 0, shakeY = 0;
        if(shakeTimer > 0){
            shakeX = (int)(Math.random()*shakeStrength - shakeStrength/2);
            shakeY = (int)(Math.random()*shakeStrength - shakeStrength/2);
            shakeTimer--;
        }
        g.translate(shakeX,shakeY);
        g.drawImage(backgroundImg,0,0,getWidth(),getHeight(),null);
        g.setColor(Color.YELLOW);
        Color newColor=new Color(0,0,0,150);
        g.setColor(newColor);
        g.fillRect(30,20,260,70);
        g.fillRect(520,20,270,90);
        g.setColor(Color.RED);
        g.fillRect(50,70,200,15);
        g.fillRect(540,70,200,15);
        g.setColor(Color.GREEN);
        g.fillRect(50,70,player.getHP()*2,15);
        if (bossFight) {
            g.fillRect(540,70,(int)(enemy.getHP()*(2.0/5)),15);
        } else {
            
            g.fillRect(540,70,enemy.getHP()*2,15);
        }
        g.setColor(Color.WHITE);
        g.drawRect(50,70,200,15);
        g.drawRect(540,70,200,15);
        g.drawRect(540,90,200,15);
        drawTextWithBox(g,"Player HP: "+player.getHP(),50,50);
        if (bossFight) {
            drawTextWithBox(g,"Boss HP: "+enemy.getHP(),550,50);
        } else {
            drawTextWithBox(g,"Enemy HP: "+enemy.getHP(),550,50);
        }
        g.setColor(Color.YELLOW);
        int postureBarWidth=(int)(((double)enemy.getParrySystem().getCurrentPosture()/enemy.getParrySystem().getMaxPosture())*200);
        g.fillRect(540,90,200,15);
        g.setColor(Color.WHITE);
        g.fillRect(540,90,postureBarWidth,15);
        player.draw(g);
        enemy.draw(g);
        //Rohit
        if (enemy.hasEffect("Burn")){
            g.setColor(Color.ORANGE);
            g.drawString("BURNING!",enemy.getX(),enemy.getY()-10);
        }
        if (player.hasEffect("Poison")) {
            g.setColor(Color.GREEN);
            g.drawString("POISONED!",player.getX(),player.getY()-10);
        }
        if (!(state.equals("WIN") || state.equals("LOSE"))) {
            for(DamageText dTxt : damageTexts) {
                dTxt.draw(g);
            }
        }
        if (textTimer > 0 && !(state.equals("WIN")||state.equals("LOSE") || state.equals("CRITICAL"))) {
            Color c1 = new Color(0,0,0,180);
            g.setColor(c1);
            g.fillRect(240,320,320,60);
            g.setColor(Color.WHITE);
            drawBattleText(g,battleText,270,345);
        }
        //Zack Imtiaz
        if (menu) {
            Color c1 = new Color(30,30,30,200);
            g.setColor(c1);
            g.setColor(Color.GRAY);
            g.drawRect(240,360,330,230);
            g.setFont(titleFont);
            g.setColor(Color.WHITE);
            g.drawString("ACTIONS",360,406);
            g.setFont(normalFont);
            drawOption(g, "1: Thunderous Fury",260,440,1);
            drawOption(g, "2: Flame Lacerations",260,470,2);
            drawOption(g, "3: Runic of Healing",260,500,3);
            drawOption(g, "4: Sonic Fury",430,440,4);
            drawOption(g, "5: Heavy Blow",430,470,5);
            g.setColor(Color.LIGHT_GRAY);
            g.drawString("Arrow Keys + Enter, E to Close",265,550);
            
        } else if(!(state.equals("WIN")||state.equals("LOSE"))){
            drawTextWithBox(g,"Press E to open menu", 300, 450);
        }
        //Rohit
        if(choosingUpgrade){
            Color c1 = new Color(0,0,0,200);
            g.setColor(c1);
            g.fillRect(200,200,400,200);
            g.setColor(Color.WHITE);
            g.setFont(titleFont);
            g.drawString("CHOOSE AN UPGRADE",260,240);
            g.setFont(normalFont);
            g.drawString("1: +3 Attack Damage",260,280);
            g.drawString("2: +5 Healing Power",260,310);
            g.drawString("3: +1 Burn Damage",260,340);
        }
        if (state.equals("WIN")) {
            g.setFont(titleFont);
            if(bossFight){
                drawTextWithBox(g,"YOU DEFEATED THE BOSS!",300,250);
            }
        }
        if (state.equals("LOSE")) {
            g.setFont(titleFont);
            drawTextWithBox(g,"YOU LOSE. HAHA",300,250);
        }
        if ((state.equals("WIN")||state.equals("LOSE")) && flashRestart && !choosingUpgrade) {
            drawTextWithBox(g,"Press R to Restart Game",300,350);
            if (state.equals("WIN")) {
                drawTextWithBox(g,"Press B to Fight Boss",300,380);
            }
        }
        
        if(state.equals("PARRY")) {
            drawTextWithBox(g,"PRESS G TO PARRY",270,300);
        }
        if(enemy.getParrySystem().isPostureBroken()) {
            if (state.equals("PLAYER")||state.equals("PARRY")||state.equals("SPECIAL_COUNTER")) {
                g.setColor(Color.ORANGE);
            }
        }
        if(state.equals("CRITICAL") && flashCrit) {
            if (critTimer < 40){
                Color c1 = new Color(255,0,0,80);
                g.setColor(c1);
            } else {
                Color c2 = new Color(255,140,0,80);
                g.setColor(c2);
            } 
            g.fillRect(0,0,getWidth(),getHeight());
            Color c3 = new Color(255,140,0,120);
            g.setColor(c3);
            g.fillOval(enemy.getX() + enemy.getWidth()/2-60,enemy.getY()+enemy.getHeight()/2-60,120,120);
            enemyX-=2;
            playerX+=2;
            g.setColor(Color.ORANGE);
            Font f = new Font("Arial", Font.BOLD, 24);
            g.setFont(f);
            g.drawString("CRITICAL ATTACK IS CHARGED",200,250);
            Font f1 = new Font("Arial", Font.BOLD, 16);
            g.setFont(f1);
            g.drawString("PRESS SPACE TO ATTACK",270,290);
        }
        if(state.equals("SPECIAL_COUNTER")) {
            drawTextWithBox(g,"SPECIAL ATTACK INCOMING",280,260);
            drawTextWithBox(g,"PRESS F TO COUNTER",280,300);
        }
        if (player.getHP()<30&&!state.equals("LOSE")){
            Color c1=new Color(255,0,0,60);
            g.setColor(c1);
            g.fillRect(0,0,getWidth(),getHeight());
        }
        if(attackEffectTimer>0){
            Color c1 = new Color(255,255,0,150);
            g.setColor(c1);
            g.fillRect(player.getX() + player.getWidth(),player.getY() + player.getHeight()/2,60,10);
            attackEffectTimer--;
        }
        if(hitFlashTimer > 0) {
            g.setColor(new Color(255,255,255,120));
            g.fillRect(0,0,getWidth(),getHeight());
            hitFlashTimer--;
        }
        if(bossFight && !state.equals("LOSE")){
            BossEnemy boss=(BossEnemy) enemy;
            if (boss.isEnraged()){
                Color c1 = new Color(255,0,0,70);
                g.setColor(c1);
                g.fillRect(0,0,getWidth(),getHeight());
            }
        }
        g.translate(-shakeX,-shakeY);
    }
    /*deals damage that was in "pendingDamage". Abhinav authored this class. 
    Handles enemy attacking the player and numerous variables dictating the instantiation
    of DamageTexts to display damage, the displaying of what should be shown in the
    battleText, shaking effects, hit flash timers, enemy attacking timers, and other
    important variables for enemy attacks and responsive UI. Preconditions is whether
    or not the enemy turn is active, hence if state is "ENEMY". Postconditions is that
    player receives pendingDamage and may receive poison effect.*/
    public void doEnemyAttacks() {
        battle.applyDamageToPlayer(pendingDamage);
        if(DamageHelper.chance(0.25)){
            player.addEffect(new PoisonEffect(5));
        }
        DamageText newTxt = new DamageText(player.getX()+player.getWidth()/2, player.getY() + 20, pendingDamage, 30);
        damageTexts.add(newTxt);
        battleText = "Enemy attack landed";
        textTimer = 60;
        if (bossFight) {
            shakeTimer = 20;
            hitPauseTimer=8;
        } else {
            shakeTimer = 10;
            hitPauseTimer=5;
        }
        hitFlashTimer=5;
        enemyAttacking = true;
        enemyAttackTimer = 10;
    }
    /*Rohit Shivarajkumar created and authored the drawBattleText method. 
    This method draws wrapped battleText onto the screen to make sure the 
    battleText fits in its surrounding box and on the extents of the panel
    itself. Preconditions include that the graphics object is valid, the text
    string is not null, and the x and y positions are valid integers of which fit within the
    extents of the game's graphics panel. Postconditions include that the passed in text
    is displayed with wrapping. The Graphics g parameter stores the graphics object, the
    String txt parameter stores the text to display, the int xPos paramter stores the 
    x position the text should be drawn into, and the int yPos paramter stores the y position
    that the text should be drawn into.
    */
    public void drawBattleText(Graphics g, String txt, int xPos, int yPos) {
        g.setFont(normalFont);
        int maxChars=30;
        String[] words = txt.split(" ");
        String line="";
        int lineOffset=0;
        for(int i = 0;i<words.length;i++){
            if((line.length() + words[i].length())>maxChars){
                g.drawString(line,xPos,yPos+lineOffset);
                line=words[i]+" ";
                lineOffset+=18;
            }else{
                line+=words[i]+" ";
            }
        }
        g.drawString(line,xPos,yPos+lineOffset);
    }
    /*This method, created by Rohit Shivarajkumar, draws selectable menu option
    on screen and highlights it if it's currently selected by the player, which
    is used for the game's toggleable attack menu. Preconditions include
    that the Graphics object and String txt is valid, and the option 
    corresponts to a valid menu item. Postconditions include that the 
    option text is drawn, and the selected option is highlighted. The Graphics
    g parameter stores the Graphics object used for drawing, the String txt
    parameter stores the text of the menu option to draw, the int xPos
    parameter stores the x position where the text is drawn, the int yPos
    parameter stores the y position of where the text is drawn, and the 
    int option parameter stores the number representing this menu option.*/
    public void drawOption(Graphics g, String txt, int xPos, int yPos, int option) {
        if (menuSelection == option) {
            g.setColor(new Color(255,200,0));
            if(option < 3) {
                g.fillRect(xPos-10,yPos-15,175,20);
            } else if (option == 3) {
                g.fillRect(xPos-10,yPos-15,165,20);
            } else {
                g.fillRect(xPos-5,yPos-15,120,20);
            }
            g.setColor(Color.BLACK);
        } else {
            g.setColor(Color.WHITE);
        }
        g.drawString(txt,xPos,yPos);
    }
    
    /*This method, created by Zack Imtiaz, draws a text string with a styled
    background behind it for better visibility on the screen amid a brightly lit
    background image displayed on the graphics panel. Preconditions include
    that graphics object is valid, and that the text is not null. Postconditions
    include that an appropriately sized background box and text are rendered
    at the given position. The parameter Graphics g stores the graphics object 
    used for drawing, the parameter String txt stores the text to display, the
    parameter xPos stores the x coordinate where the text should be drawn, and 
    the parameter yPos stores the y coordinate where the text is to be drawn.*/
    public void drawTextWithBox(Graphics g, String txt, int xPos, int yPos) {
        g.setFont(normalFont);
        g.setColor(dark);
        g.fillRect(xPos-12,yPos-18,240,28);
        g.setColor(new Color(100,100,100));
        g.drawRect(xPos-12,yPos-18,240,28);
        g.setColor(Color.WHITE);
        g.drawString(txt,xPos,yPos);
    }
    
    /*This method was authored by Abhinav Boora. This method resets the game to its
    initial state by resetting player and enemy's x positions, numerous boolean variables
    dictating certain game states, resetting the turn to PLAYER, and resetting various
    timers used to dictate the duration of certain objects drawn onto the graphics panel.
    ArrayList of DamageTexts is cleared, and the timer is restarted with the condition of
    there being a bossFight set to the passed in parameter "boolean boss". Reinstantiate
    a player, enemy as BossEnemy is boss is true, and enemy as a reinstantiated enemy
    if otherwise. BattleManager is reinstantiated. Preconditions include that the
    game is ended or a restart has been requested, with boss being a valid value of true
    or false (not null). Postconditions include that the player, enemy, and game state
    are all reset. The "boolean boss" parameter dictates whether boss fight is enabled, and
    whether or not to reinstantiate enemy as a BossEnemy or as a normal Enemy.*/
    public void restartGame(boolean boss) {
        bossFight=boss;
        player = new Player(100, 100, 300, 80, 120, 0);
        if (bossFight) {
            enemy = new BossEnemy(500,350,100,600,400,0);
        } else {
            enemy = new Enemy(100, 500, 225, 300,200, 0);
        }
        battle = new BattleManager(player,enemy);
        playerX=100;
        enemyX=600;
        state="PLAYER";
        battleText="";
        attacking = false;
        enemyDead = false;
        enemyAttacking = false;
        playerDead=false;
        playerDeathTimer=60;
        restartTimer=0;
        flashRestart=true;
        bossPhase2=false;
        hitFlashTimer=0;
        shakeTimer=0;
        textTimer=0;
        critTimer=0;
        attackEffectTimer=0;
        damageTexts.clear();
        timer.start();
    }
    
    /*The main method was created by Zack Imtiaz. This is the entry point of the program which
    creates the game window. Preconditions: none. Postconditions include that the
    game window is displayed and running. The parameter args stores command line arguments
    and is not used.*/
    public static void main(String[] args) {
        JFrame window = new JFrame("Turn-Based Battle Game");
        MyProgram panel = new MyProgram();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(800, 600);
        window.add(panel);
        window.setVisible(true);
        panel.requestFocusInWindow();
    }
    
}