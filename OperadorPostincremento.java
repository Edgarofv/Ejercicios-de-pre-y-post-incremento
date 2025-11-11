public class OperadorPostincremento {
    public static void main(String[] args) {
        int variable = 100;
        System.out.println("valor original de la variable= " + variable);
       
        int postIncrement = variable++; 
        System.out.println("postincremento= " + postIncrement);
        System.out.println("variable= " + variable + "\n");

      
        System.out.println("postIncrement++ = " + postIncrement++);
       
        System.out.println("postIncrement++ = " + postIncrement++);
        
        System.out.println("postIncrement++ = " + postIncrement++);

        System.out.println("\npostIncrement = " + postIncrement);
    }
}

//El codigo comienza con una variable inicializada en 100, luego se aplica el operador de postincremento (variable++)
// que asigna el valor actual de la variable a postIncrement antes de incrementarla en 1.
// Luego se imprime el valor de postIncrement y el valor actualizado de la variable.