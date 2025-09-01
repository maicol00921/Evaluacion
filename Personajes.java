public abstract class Personajes {
private String nombre;
private String secreto;
private String habilidad;
private String raza;

public Personajes( String nombre, String secreto ){
    this.secreto=secreto;
    this.nombre=nombre;
}
public String getSecreto(){
    return secreto;
}
public String getNombre(){
    return nombre;
}
public String getHabilidad(){
    return habilidad;
}
public void setHabilidad(String habilidad){
    this.habilidad=habilidad;
}
public String getRaza(){
    return raza;
}
public void setRaza(String raza){
    this.raza=raza;
    
}
public abstract void Accion();
public void MostrarInfo(){
    System.out.println("Raza: "+getRaza()+
    "\n nombre: "+getNombre()+
    "\n habilidad: "+getHabilidad()+
    "\n secreto: "+getSecreto());

}

}
     class Ogros extends Personajes {
        public Ogros(String nombre, String secreto){
            super(nombre, secreto);
            setHabilidad("Fuerza");
            setRaza("Ogro");
            
        }
    @Override
    public void Accion(){
        System.out.println(getNombre() +" pudo arrancar un arbol gracias a su fuerza");
    }
        
    }
     class Elfos extends Personajes {
        public Elfos(String nombre, String secreto){
            super(nombre, secreto);
            setHabilidad("Juventud eterna");
            setRaza("Elfo");
        }
        @Override
       public void Accion(){
        System.out.println(getNombre() +" presencio muchos eventos historicos, gracias a su juventud eterna");
    }
    }
    
 class Humanos extends Personajes {
    public Humanos(String nombre, String secreto){
        super(nombre, secreto);
        setHabilidad("Inteligencia");
        setRaza("Humano");
    }
     @Override
       public void Accion(){
        System.out.println(getNombre() +" Resolvio muchos problemas porque posee una gran inteligencia");
}
}
