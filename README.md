# Descripción:
Los árboles del bosque de los cedros dan frutos de una forma peculiar. El primer fruto que nace en el árbol se coloca en la parte central del árbol. Los frutos que nacen después van descendiendo en relación a los ya existentes dependiendo de su peso: si el peso del fruto nuevo es menor al peso del fruto central del árbol entonces éste descenderá del lado izquierdo, de lo contrario descenderá del lado derecho; en caso de que el espacio ya esté ocupado por otro fruto, se comparará nuevamente hasta determinar en dónde nacerá el nuevo fruto. Dado el orden de nacimiento y los pesos de los 
"F" frutos del árbol, determine la cantidad de frutos después de los cuales ya no descendió ningún otro fruto.

# Entrada:
Un entero "F" que determina el número de frutos que nacerán del árbol. La siguiente línea contendrá "F" enteros separados por un espacio que 
denotan los pesos "Pi" de los frutos del "1" al "F" . Puede suponer que "1 <= F, Pi <= 10,000".

# Salida:
Un entero "H" que representa el número de frutos en las hojas del árbol, seguido de una línea con "H"
enteros, es decir, los pesos de dichos frutos en orden ascendente.
