public class Operadorincremento{
    public static void main (String[] args){
        int variable =15;
        System.out.println("Valor original de la variable: " + variable);
    
        variable++; 
        System.out.println("variable++= " + variable);
        ++variable; 
        System.out.println("++variable= " + variable);
    }

}

//El codigo inicia con una variable en 15, despues se incrementa en 1 usando el operador de incremento (varible++) 
// y se imprime el valor nuevo, luego se incrementa nuevamente en 1 usasndo el operador de incremento antes de la variable 
// (++variable) y se imprime el valor final.