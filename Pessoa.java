 public class Pessoa
 {
    

 private String nome;
 private int ano;
 private int mes;
 private int dia;

 public int getDiasDeVida(){
    int anosVividos = 2025 - ano;
    int mesesVividos = anosVividos * 1;
    int diasVividos = anosVividos * 365;
 }

 public int getNome(){
    return nome;
 }

 public void setNome(int nome){
    this.nome = nome;
 }

 public string getAno(){
    return nome;
 }

 public void setAno(String ano){
    this.ano = ano;
 }

 public string getMes(){
   return mes;
}

public void setMes(String mes){
   this.mes = mes;
}

public string getDia(){
   return dia;
}

public void setDia(String dia){
   this.dia = dia;
}
 


}