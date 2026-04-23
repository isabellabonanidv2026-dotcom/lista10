package projetoAula10;


public class Ex01_c {

	public static void main(String[] args) {
		
		    
		
String texto = "Oi mundo";
int contador = 0;
texto = texto.toLowerCase();
for (int i = 0; i < texto.length(); i++) {
 char c = texto.charAt(i);
		if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
		                contador++;
		            }
		        }

System.out.println("Número de vogais: " + contador);
		    }
		}