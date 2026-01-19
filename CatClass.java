/************************************************************
 * CatClass.java
 * Ada Cortez
 *
 * Este programa define la clase CatClass, para gatos,
 * en un sistema de registro de mascotas.
 ************************************************************/

// Clase que representa un gato en el sistema de registro de mascotas
public class CatClass { 
    // Crea la clase CatClass
    // Es pública para que se puedan crear objetos (registros) desde cualquier otra clase

    // Atributo: número del espacio asignado al gato
    private int catSpaceNumber;  
    // Es privado para proteger el atributo y que no pueda ser modificado directamente desde fuera de la clase

    // Constructor: se llama automáticamente al crear un objeto CatClass
    public CatClass(int catSpaceNumber) { 
        // Es público para que cualquier clase pueda usarlo y crear un objeto
        // Se llama igual que la clase porque así Java sabe que es un constructor, no un método normal
        // Recibe un parámetro entero (int) que indica el número de espacio que queremos asignar al gato

        setCatSpaceNumber(catSpaceNumber); //Llamada al setter para validar datos de entrada.
    }

    // Método getter: permite leer el número de espacio del gato
    public int getCatSpaceNumber() {
        return catSpaceNumber;
    }

    // Método setter: permite cambiar el número de espacio del gato
    // Incluye validación: solo acepta números positivos
    public void setCatSpaceNumber(int catSpaceNumber) {
    if (catSpaceNumber > 0) {
        this.catSpaceNumber = catSpaceNumber; // this. diferencia el atributo del parámetro
    } else {
        System.out.println("El número de espacio debe ser positivo.");
    }
}

}

