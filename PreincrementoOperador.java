public class PreincrementoOperador{
    public static void main (String[] args){
        int variable =5;
        System.out.println("Original value of the variable= " + variable);
        int preIncrement= ++variable;

        System.out.println("variable= " + variable);
        System.out.println("preIncrement= " + preIncrement);
        System.out.println("++preIncrement= " + ++preIncrement);
    }
}

//El codigo comienza con una variable inicializada en 5, luego se aplica el operador de preincremento (++variable)
// que incrementa el valor de la variable en 1 antes de asignarla a preIncrement.
// Luego se imprime el valor actualizado de la variable y preIncrement, seguido de otro incremento en preIncrement
// usando el operador de preincremento antes de la variable (++preIncrement) y se imprime el valor final.