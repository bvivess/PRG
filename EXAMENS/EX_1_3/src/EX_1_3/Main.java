package EX_1_3;

import java.util.ArrayList;

public class Main {
    static final int NTAULER = UtilitatsConsola.llegirSencer("Mida del tauler: ");
    static final int NMURS = UtilitatsConsola.llegirSencer("Numero de murs: ");
    static int NCOCOS = UtilitatsConsola.llegirSencer("Numero de cocos: ");
    static final int NFANTASMES = UtilitatsConsola.llegirSencer("Numero de fantasmes: ");

    static final char SIMBOL_BUIT     = ' ';
    static final char SIMBOL_PACMAN   = 'C';
    static final char SIMBOL_MUR      = '#';
    static final char SIMBOL_FANTASME = 'F';
    static final char SIMBOL_COCO     = '*';

    public static void main(String[] args) {
        char[][] tauler = new char[NTAULER][NTAULER];
        int[] pacman = new int[2];    // {fila, columna}
        ArrayList<int[]> murs = new ArrayList<>();
        ArrayList<int[]> cocos = new ArrayList<>();
        ArrayList<int[]> fantasmes = new ArrayList<>();

        int accio;
        boolean pacmanAtrapat = false;

        inicialitzaJoc(tauler, pacman, murs, cocos, fantasmes);

        do {
            mostraTauler(tauler);

            accio = UtilitatsConsola.llegirSencer("Cocos restants: " + NCOCOS + " - ACCIONS: 8:ALT, 4:ESQUERRA, 6:DRETA, 2:BAIX; 0:SORTIR: ");

            // Cambiar la posició de Pacman 
            pacmanAtrapat = cambiaPosicio(tauler, pacman, SIMBOL_PACMAN, accio);
            
            // Cambiar la posició de cada fantasme
            if (!pacmanAtrapat)
                pacmanAtrapat = cambiaPosicioFantasmes(tauler, fantasmes);
        } while (accio != 0 && !pacmanAtrapat && NCOCOS > 0);

        /** Mostrar el resultat final:
         *    - si s'ha GUANYAT (NCOCOS == 0)
         *    - si s'ha PERDUT (pacmanAtrapat)
         *    - sino, l'usuari ha sortit voluntariament
        */
        mostraTauler(tauler);
        
        if (pacmanAtrapat)
            System.out.println("GAME OVER: El fantasma t'ha atrapat!!!");
        else if (NCOCOS == 0)
            System.out.println("GAME OVER: T'has menjat tots els cocos!!!");
        else
            System.out.println("GAME OVER: Partida finalitzada per l'usuari.");
    }
    
    public static void inicialitzaJoc(char[][] tauler, int[] pacman, 
                                      ArrayList<int[]> murs, 
                                      ArrayList<int[]> cocos, 
                                      ArrayList<int[]> fantasmes) {
        /** Situar els elements del joc sobre el tauler: 
         *    - pacman,
         *    - cocos,
         *    - murs,
         *    - fantasmes
        */
        // Inicialitzar tauler
        emplenarTauler(tauler);
        
        // Situam el Pac-Man
        int[] pos = UtilitatsArrays.generaArray(2, 0, NTAULER - 1);
        pacman[0] = pos[0];
        pacman[1] = pos[1];
        tauler[pacman[0]][pacman[1]] = SIMBOL_PACMAN;
      
        // Situam els cocos en una casella buida
        situaElements(tauler, NCOCOS, SIMBOL_COCO, cocos );

        // Situam els murs en una casella buida
        situaElements(tauler, NMURS, SIMBOL_MUR, murs);
        
        // Situam els Fantasmes en una casella buida
        situaElements(tauler, NFANTASMES, SIMBOL_FANTASME, fantasmes);
    }
    
    private static void emplenarTauler(char[][] tauler) {
        for (int i = 0; i < NTAULER; i++)
            for (int j = 0; j < NTAULER; j++)
                tauler[i][j] = SIMBOL_BUIT;
    }
    
    private static void situaElements(char[][] tauler, int NSIMBOLS, char SIMBOL, ArrayList<int[]> elements ) {
        int[] pos;

        for (int i = 0; i < NSIMBOLS; i++) {
            do {
                pos = UtilitatsArrays.generaArray(2, 0, NTAULER - 1);
            } while (tauler[pos[0]][pos[1]] != SIMBOL_BUIT);

            elements.add(pos);
            tauler[pos[0]][pos[1]] = SIMBOL;
        }         
    }
    
    private static boolean cambiaPosicioFantasmes(char[][] tauler, ArrayList<int[]> fantasmes) {
        int accio;
        boolean pacmanAtrapat = false;
        for (int[] fantasme : fantasmes) {
            accio = (int) (Math.random() * 4 + 1) * 2;  // genera aleatòriament una accio pel fantasme: 2, 4, 6, 8
            pacmanAtrapat = cambiaPosicio(tauler, fantasme, SIMBOL_FANTASME, accio);
            if (pacmanAtrapat) 
                break;
        }
        return pacmanAtrapat;
    }
    
    /**
     * Mou el Pac-Man; descompta NCOCOS si es menja un d'ells; retorna true si es tropitja un fantasme.
     * @param tauler
     * @param element
     * @param SIMBOL_ELEMENT
     * @param accio
     * @return 
     */
    public static boolean cambiaPosicio(char[][] tauler, int[] element, char SIMBOL_ELEMENT, int accio) {
        /** Calcula la nova posició de pacman i situa'l sobre el tauler
         * tenint en compte si s'hi troba:
         *   - murs: no cal moure, 
         *   - fantasmes: es perd la partida
         *   - coco: es dscompta NCOCOS
        */
        
        // 1. CALCULA LA NOVA POSICIÓ DE PACMAN EN UN ARRAY TEMPORAL, SENSE FER EL MOVIMENT
        int[] novaPos = calculaNovaPosicio(element, accio);
       
        // 2. ACTUALITZAM EL MOVIMENT DEL PACMAN
        boolean gameOver = false;
        
        // Si el simbol a canviar és un PACMAN
        if (SIMBOL_ELEMENT == SIMBOL_PACMAN)
            /** Calcula la nova posició de pacman i situa'l sobre el tauler
             * tenint en compte si s'hi troba:
             *   - murs: no cal moure, 
             *   - fantasmes: es perd la partida
             *   - buit: moure el pacman; coco: es descompta NCOCOS
            */
            switch (tauler[novaPos[0]][novaPos[1]]) {
                case SIMBOL_MUR -> 
                    gameOver = false;
                case SIMBOL_FANTASME -> {
                    actualitzaTauler(tauler, element, novaPos, SIMBOL_ELEMENT);
                    gameOver = true;
                }
                default -> {
                    if (tauler[novaPos[0]][novaPos[1]] == SIMBOL_COCO)
                        NCOCOS--;
                    actualitzaTauler(tauler, element, novaPos, SIMBOL_ELEMENT);
                    gameOver = false;
                }
            }
        // Si el simbol a canviar és un FANTASME
        else if (SIMBOL_ELEMENT == SIMBOL_FANTASME)
            /** Calcula la nova posició d'un fantasme i situa'l sobre el tauler
             * tenint en compte si s'hi troba:
             *   - murs, cocos, fantasmes: no cal moure, 
             *   - pacman: es perd la partida
             *   - buit: moure el fantasme
            */
            switch (tauler[novaPos[0]][novaPos[1]]) {
                case SIMBOL_MUR, SIMBOL_COCO, SIMBOL_FANTASME -> 
                    gameOver = false;
                case SIMBOL_PACMAN -> {
                    actualitzaTauler(tauler, element, novaPos, SIMBOL_ELEMENT);
                    gameOver = true;
                }
                default -> {  // SIMBOL_BUIT
                    actualitzaTauler(tauler, element, novaPos, SIMBOL_ELEMENT);
                    gameOver = false;
                }
            }
        
        return gameOver;
    }
    
    private static int[] calculaNovaPosicio(int[] element, int accio) {
        int[] novaPos = {element[0], element[1]};
        
        switch (accio) {
            case 4 -> novaPos[1] = (novaPos[1] == 0 ? NTAULER - 1 : novaPos[1] - 1); // ESQUERRA
            case 6 -> novaPos[1] = (novaPos[1] == NTAULER - 1 ? 0 : novaPos[1] + 1); // DRETA
            case 8 -> novaPos[0] = (novaPos[0] == 0 ? NTAULER - 1 : novaPos[0] - 1); // ALT
            case 2 -> novaPos[0] = (novaPos[0] == NTAULER - 1 ? 0 : novaPos[0] + 1); // BAIX
        }
        
        return novaPos;
    }
    
    private static void actualitzaTauler(char[][] tauler, int[] element, int[] novaPos, char SIMBOL) {
        tauler[element[0]][element[1]] = SIMBOL_BUIT;
        element[0] = novaPos[0];
        element[1] = novaPos[1];
        tauler[element[0]][element[1]] = SIMBOL;
    }

    public static void mostraTauler(char[][] tauler) {
        for (int i = 0; i < NTAULER; i++) {
            System.out.print('|');
            for (int j = 0; j < NTAULER; j++)
                System.out.print(" " + tauler[i][j] + " ");
            System.out.println("|");
        }
    }
    
}