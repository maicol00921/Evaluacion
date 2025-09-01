
public class Main {
    public static void main(String[] args) {
        Personajes p1= new Humanos("Humberto","Le tiene miedo a las alturas");
        Personajes p2= new Ogros("Arturo", "No es bueno peleando");
        Personajes p3= new Elfos("Manuel", "no le gusta tomar agua");
        Personajes[] personajes={p1,p2,p3};
        for (Personajes p: personajes) {
            p.MostrarInfo();
            p.Accion();


        }
    }
} 
