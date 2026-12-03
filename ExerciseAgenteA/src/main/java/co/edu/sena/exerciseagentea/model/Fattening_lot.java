/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.model;

import java.util.Date;

/**
 *
 * @author Aprendiz
 */
public class Fattening_lot {
    private int id;
    private String lot_code;
    private String birthdate;
    private int density;
    private int initial_number;
    private int final_number;
    private double initial_weight;
    private Line line;
    private Shed shed;
    
    public Fattening_lot() { 
    }

    public Fattening_lot(int id, String lot_code, String birthdate, int density, int initial_number, int final_number, double initial_weight, Line line, Shed shed) {
        this.id = id;
        this.lot_code = lot_code;
        this.birthdate = birthdate;
        this.density = density;
        this.initial_number = initial_number;
        this.final_number = final_number;
        this.initial_weight = initial_weight;
        this.line = line;
        this.shed = shed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLot_code() {
        return lot_code;
    }

    public void setLot_code(String lot_code) {
        this.lot_code = lot_code;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public int getDensity() {
        return density;
    }

    public void setDensity(int density) {
        this.density = density;
    }

    public int getInitial_number() {
        return initial_number;
    }

    public void setInitial_number(int initial_number) {
        this.initial_number = initial_number;
    }

    public int getFinal_number() {
        return final_number;
    }

    public void setFinal_number(int final_number) {
        this.final_number = final_number;
    }

    public double getInitial_weight() {
        return initial_weight;
    }

    public void setInitial_weight(double initial_weight) {
        this.initial_weight = initial_weight;
    }

    public Line getLine_id() {
        return line;
    }

    public void setLine_id(Line line_id) {
        this.line = line;
    }

    public Shed getShed_id() {
        return shed;
    }

    public void setShed_id(Shed shed_id) {
        this.shed = shed;
    }
 
}
