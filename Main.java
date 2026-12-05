 import java.util.Scanner;
 class mese{
    private int anno;
    private int mese;
    public int getAnno() {
        return anno;
    }
    public int getMese() {
        return mese;
    }   
    mese(int anno, int mese){
        this.anno = anno;
        this.mese = mese;
    }
    public int getGiorni(){
        if(mese == 2){
            if(anno % 4 == 0 && (anno % 100 != 0 || anno % 400 == 0)){
                return 29;
            }else{
                return 28;
            }
        }else if(mese == 4 || mese == 6 || mese == 9 || mese == 11){
            return 30;
        }else{
            return 31;
        }
    }

 }
 class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inserisci il mese: ");
        int mese = input.nextInt();

        if (mese < 1 || mese > 12) {
            System.out.println("Mese non valido.");
            input.close();
            return;
        }
        
        System.out.print("Inserisci l'anno: ");
        int anno = input.nextInt();
        if (anno < 1) {
            System.out.println("Anno non valido.");
            input.close();
            return;
        }
        input.close();
        mese m = new mese(anno, mese);
        System.out.println("Il numero di giorni nel mese è: " + m.getGiorni());
    }
}
