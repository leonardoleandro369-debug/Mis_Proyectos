
package Modelo;

public class Alumno {

    public String getNotfalu() {
        return notfalu;
    }

    public void setNotfalu(String notfalu) {
        this.notfalu = notfalu;
    }

    public double getNot1() {
        return not1alu;
    }

    public void setNot1(double not1alu) {
        this.not1alu = not1alu;
    }

    public double getNot2() {
        return not2alu;
    }

    public void setNot2(double not2alu) {
        this.not2alu = not2alu;
    }

    public double getNot3() {
        return not3alu;
    }

    public void setNot3(double not3alu) {
        this.not3alu = not3alu;
    }

    public double getNot4() {
        return not4alu;
    }

    public void setNot4(double not4alu) {
        this.not4alu = not4alu;
    }

    public double getResultado() {
        return resalu;
    }

    public void setResultado(double resultado) {
        this.resalu = resultado;
    }
 
    private String nomalu;
    private int codalu;
    private int gralu;
    private double not1alu;
    private double not2alu;
    private double not3alu;
    private double not4alu;
    private double resalu;
    private String notfalu;
    
    
    
    public void CalcularnotasAnuales(){
        resalu = (getNot1() + getNot2() + getNot3() + getNot4()) / 4.0;
        
    }
    
    public String getEstado() {
    if(resalu >= 12){
        setNotfalu("APROBADO");
    }else{
        setNotfalu("DESAPROBADO");
    }
        return notfalu;
    }

    public String getNombre() {
        return nomalu;
    }

    public void setNombre(String nomalu) {
        this.nomalu = nomalu;
    }

    public int getCodigo() {
        return codalu;
    }

    public void setCodigo(int codalu) {
        this.codalu = codalu;
    }

    public int getGrado() {
        return gralu;
    }

    public void setGrado(int gralu) {
        this.gralu = gralu;
    }
}