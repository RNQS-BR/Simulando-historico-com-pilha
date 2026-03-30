
package view;
import br.pilhastring.util.PilhaString;
import javax.swing.JOptionPane;
import controller.HistoricoController;
public class Principal {
    public static void main(String[] args) throws Exception{
      PilhaString historico = new PilhaString();
      HistoricoController hc = new HistoricoController();
      int num=0;
      while(num != 9){
          num = Integer.parseInt(JOptionPane.showInputDialog(
                  "1- adicionar endereço \n"
                  + "2- remover endereço \n"
                          + "3- ver historico \n"
                          + "9- sair"));
      
      switch(num){
          case 1:
           hc.InserirEndereco(historico);
           break;
          case 2:
            hc.RemoveHistorico(historico);
            break; 
          case 3:
           hc.ConsultaHistorico(historico);
            break;
          case 9:
              System.exit(0);
        }
       }
    }
}
