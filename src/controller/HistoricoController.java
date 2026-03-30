
package controller;

import br.pilhastring.util.PilhaString;
import javax.swing.JOptionPane;

public class HistoricoController {
 public HistoricoController(){
     super();
 }    
  public void InserirEndereco(PilhaString historico){
        String endereco = JOptionPane.showInputDialog("Digite um endereço: ");         
        while(!endereco.startsWith("https://") && !endereco.contains("www.")){
            endereco = JOptionPane.showInputDialog("Digite um endereço valido: ");
            }
        historico.push(endereco);
   }
   
  public void RemoveHistorico(PilhaString historico) throws Exception{
      if(historico.pilhavazia()){
          throw new Exception ("HISTORICO EM BRANCO");
      }
       historico.pop();
    }        
  
  public void ConsultaHistorico(PilhaString historico)throws Exception{
      if(historico.pilhavazia()){
          throw new Exception ("HISTORICO EM BRANCO");
      }     
      String aux = historico.pop();      
      System.out.println(aux);
      historico.push(aux);
  }     
    
}
