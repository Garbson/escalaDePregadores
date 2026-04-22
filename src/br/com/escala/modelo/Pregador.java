package br.com.escala.modelo;

public class Pregador {
   private String nome;
   private String telefone;
   private String igreja;
 public Pregador(String nome, String telefone, String igreja) {
     this.nome = nome;
     this.telefone = telefone;
     this.igreja = igreja;
 }

 public String getNome() {
     return nome;
 }
 public void setNome(String nome) {
     this.nome = nome;
 }
 public String getTelefone() {
     return telefone;
 }

 public void setTelefone(String telefone) {
     this.telefone = telefone;
 }

 public String getIgreja(){
     return igreja;
 }

 public void setIgreja(String igreja){
     this.igreja = igreja;
 }

 public String toString(){
     return "Nome: " + this.nome + ", Telefone: " + this.telefone + ", Igreja: " + this.igreja;
 }
}
