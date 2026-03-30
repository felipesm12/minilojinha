package miniloja;
import java.util.Scanner; 

	class Main {
	    public static void main(String[] args) {
	        Scanner entrada = new Scanner(System.in);
	     
	        int opcao;
	        double total = 0;
	        double subtotal = 0;
	        int Qtdcamiseta = 0;
	        int Qtdcalca = 0;
	        int Qtdtenis = 0;
	        
	     do { 
	         System.out.println("------ Menu de opcoes ------");   
	     System.out.println("1. Camisa (R$ 30)");
	     System.out.println("2. Calca (R$ 80) "); 
	     System.out.println("3. Tenis (R$ 120) "); 
	     System.out.println("4. Mostrar total da compra ");
	     System.out.println("5. Sair ");
	     System.out.println("---------------------"); 
	     
	     System.out.println("Digite uma opcao: "); 
	     opcao = entrada.nextInt();  
	    
	          switch(opcao){
	    case 1: 
	        System.out.println("Digite quantas camisetas deseja comprar: ");
	                Qtdcamiseta += entrada.nextInt(); 
	                total += Qtdcamiseta * 30;
	                subtotal = Qtdcamiseta * 30;
	        System.out.printf("%d Camisetas = %.2f\n", Qtdcamiseta, subtotal);
	        System.out.println("---------------------"); 
	                break;
	                
	   case 2:             
	        System.out.println("Digite quantas calcas deseja comprar: ");
	                Qtdcalca += entrada.nextInt(); 
	                total += Qtdcalca * 80;
	                subtotal = Qtdcalca * 80;
	        System.out.printf("%d Calcas = %.2f\n", Qtdcalca, subtotal);
	        System.out.println("---------------------"); 
	                break;   
	             
	            
	         
	    case 3:             
	            System.out.println("Digite quantos tenis deseja comprar: ");
	                Qtdtenis += entrada.nextInt(); 
	                total += Qtdtenis * 120;
	                subtotal = Qtdtenis * 120;
	        System.out.printf("%d Calcas = %.2f\n", Qtdtenis, subtotal);
	        System.out.println("---------------------"); 
	                break;     
	            
	            
	    
	    case 4:             
	        System.out.println("==== Resumo das compras ==== ");
	        System.out.println("----------------------");
	        System.out.println(Qtdcamiseta + " Camisetas = R$ " + (Qtdcamiseta * 30));
	        System.out.println("----------------------");
	        System.out.println(Qtdcalca + " Calcas = R$ " + (Qtdcalca * 80));
	        System.out.println("----------------------");
	        System.out.println(Qtdtenis + " Tenis = R$ " + (Qtdtenis * 120));
	         System.out.println("----------------------");
	          System.out.println("TOTAL = R$ " + total);
	        
	            break; 
	         
	         
	    case 5:             
	     System.out.println("Encerrando o programa...");      
	             
	              
	         break;      
	              
	              
	              
	              default:
	                 System.out.println("Opcao invalida!");
	      }
	   
	         
	         
	     }
	      while  (opcao != 5);
	         
	       
	        System.out.println("Encerrando o programa... ");
	        entrada.close();
	      
	        
	      } 
	          }
	    

