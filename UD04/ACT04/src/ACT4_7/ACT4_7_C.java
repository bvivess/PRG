package ACT4_7;

import ACT4_9.src.EXAMEN.*;
import java.util.ArrayList;
import java.util.Arrays;

public class ACT4_7_C { 
    static int NTAULER = UtilitatsConsola.llegirSencer("Mida del tauler: ");
    static int NALIENS = UtilitatsConsola.llegirSencer("Nombre de Aliens: ");
    static int FILA_INICIAL_ALIENS = 4;
    static final int SIMBOL_BUIT = 0;
    static final int SIMBOL_NAU = 1;
    static final int SIMBOL_ALIEN = 9;

    public static void main(String[] args) {
        int[][] tauler = new int[NTAULER][NTAULER];  // matriu NTAULERxNTAULER
        ArrayList<int[]> aliens = new ArrayList<>();  // [[m,n][k,l]...[a,b]] --> posició dels aliens
        int[] nau = new int[2];  // [a,b] és la posició de la nau en el tauler 
        int accio;  // Acció a realitzar
        boolean aliensTAtrapen;
        
        inicialitzaJoc(tauler, nau, aliens);
        
        do {
            mostrarTauler(tauler, nau, aliens);
            accio = UtilitatsConsola.llegirSencer("PUNTUACIÓ: " + (NALIENS - aliens.size()) + ", 4:ESQUERRA, 6:DRETA, 9: DISPAR, 0:SORTIR: ");

            aliensTAtrapen = executaAccio(tauler, nau, aliens, accio);
            
        } while (accio != 0 && !aliensTAtrapen && !aliens.isEmpty());
        
        // Final del joc
        if (aliensTAtrapen)
            System.out.println("GAME OVER: Els aliens t'han atrapat!!!");
        else if (aliens.isEmpty())
            System.out.println("GAME OVER: Has guanyat!!!");
        else
            System.out.println("GAME OVER: Partida finalitzada per l'usuari.");
    }
    
    public static void inicialitzaJoc(int[][] tauler, int[] nau, ArrayList<int[]> aliens) {
        // Genera posició Inicial nau
        int[] pos = UtilitatsArrays.generaArray(2, 0, NTAULER-1);
        nau[0] = 0;
        nau[1] = pos[1];
      
        // Genera posició de cada alien 
        for (int i=1; i <= NALIENS; i++)
            afegeixUnAlien(tauler, nau, aliens);
    }
    
    public static void afegeixUnAlien(int[][] tauler, int[] nau, ArrayList<int[]> aliens) {
        int[] pos;  // posicio 
        boolean ok;

        // Recorre 'aliens' per veure que 'pos' és correcta
        do {
            ok = true;
            pos  = UtilitatsArrays.generaArray(2, 0, NTAULER-1); // genera posició del alien
            
            if (pos[0] >= FILA_INICIAL_ALIENS)
                // Recorre 'aliens' per veure que 'pos' és correcta
                for (int[] p : aliens) {
                    if (Arrays.equals(p, pos)){
                        ok = false;
                        break;
                    }
                }
            else
                ok = false;
        } while (!ok);
        
        // Afegeix alien
        aliens.add(pos);
    }
    
    public static boolean executaAccio(int[][] tauler, int[] nau, ArrayList<int[]> aliens, int accio) { 
        //int[] a;
        
        switch (accio) {
            case 4 -> { 
                // nau ESQ
                nau[1] = (nau[1] == 0 ? NTAULER-1 : --nau[1]); 
            }
            case 6  -> { 
                // nau DRETA
                nau[1] = (nau[1] == NTAULER-1 ? 0 : ++nau[1]); 
            }
            case 9 -> { // DISPARAR
                /*
                for(int[] alien : new ArrayList<>(aliens))  // es fa una còpia de l'ArrayList original en el 'for'
                    if (nau[1] == alien[1])                 // per tal evitar l'error: "ConcurrentModificationException"
                        aliens.remove(alien);  // s'elimina per valor i no per posició (índex)
                                               // Eliminar per índex no és correcte ja que aquest canvia a la vegada que s'eliminen els elements de l'ArrayList
                */
                for (int i = aliens.size() - 1; i >= 0; i--)
                    if (nau[1] == aliens.get(i)[1])
                        aliens.remove(i);
                                           
                // Desprès de cada dispar, cal baixar cada alien en una fila
                for (int[] alien : aliens)
                    if (--alien[0] == 0) {
                        return true;
                }
            }
        }
        
        // Moviment aliens (aleatòriament DRETA, ESQ, no es mouen)
        if (Math.random() < 0.33)
            // aliens DRETA
            for (int[] alien : aliens)
                alien[1] = (alien[1] == NTAULER-1 ? 0 : ++alien[1]);
        else if (Math.random() < 0.66)
            // aliens ESQ
            for (int[] alien : aliens)
                alien[1] = (alien[1] == 0 ? NTAULER-1 : --alien[1]);
        return false;
    }
 
    public static void mostrarTauler(int[][] tauler, int[] nau, ArrayList<int[]> aliens) {
        String car="";
        
        netejaTauler(tauler);
        situaNau(tauler, nau);
        situaAliens(tauler, aliens);
        
        for (int i = 0; i < NTAULER ; i++) {
            System.out.print('|');
            for (int j = 0; j < NTAULER; j++) {
                switch (tauler[i][j]) {
                    case SIMBOL_BUIT -> car = "   ";
                    case SIMBOL_ALIEN -> car = " * ";
                    case SIMBOL_NAU -> car = " O ";
                }
                System.out.print(car);
            }
            System.out.println("|");
        }
    }
    
     public static void netejaTauler(int[][] tauler){
        for (int i = 0; i < NTAULER; i++) 
            for (int j = 0; j < NTAULER; j++)
                tauler[i][j] = SIMBOL_BUIT;
    }    

    public static void situaNau(int[][] tauler, int[] nau){
        tauler[nau[0]][nau[1]] = SIMBOL_NAU;
    }
    
    public static void situaAliens(int[][] tauler, ArrayList<int[]> aliens){
        for (int[] pos : aliens) {
            tauler[pos[0]][pos[1]] = SIMBOL_ALIEN;
        }
    }   
}
