/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.figures.domain;

/**
 *
 * @author elkin
 */
public class Triangle implements Figure{

    private double base;
    private double altura;
    
    public Double getBase() {
        return base;
    }

    public void setBase(Double base) {
        this.base = base;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }
    
    public Triangle(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    private double getHipotenusa(){
        double hipotenusa;
        hipotenusa = Math.sqrt(Math.pow(this.base/2, 2) + Math.pow(this.altura, 2)); //formula de la hipotenusa h=sqrt(ca^2+co^2)
        return hipotenusa;
    }
    
    @Override
    public double calculatePerimeter() {
        return base+2*getHipotenusa(); 
    }

    @Override
    public double calculateArea() {
        return (base*altura)/2;
    }
}
