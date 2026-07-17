package com.example.bfs1.controller;

public class Cartcls {

    private String unit;
    private String fdname;
    private String fdprice;

    public Cartcls( String fdname, String fdprice, String unit ) {
        this.unit = unit;
        this.fdname = fdname;
        this.fdprice = fdprice;
    }

    public String getUnit() {
        return unit;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getFdname() {
        return fdname;
    }

    public void setFdname(String fdname) {
        this.fdname = fdname;
    }

    public String getFdprice() {
        return fdprice;
    }

    public void setFdprice(String fdprice) {
        this.fdprice = fdprice;
    }
}
