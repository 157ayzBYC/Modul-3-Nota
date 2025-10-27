package org.example.tugas1modul3.tugas1modul3;


import javafx.collections.ObservableList;


public class Receipt {
    private final ObservableList<OrderLine> lines;
    private final double taxRate;
    private final double serviceRate;


    public Receipt(ObservableList<OrderLine> lines, double taxRate, double serviceRate) {
        if (lines == null || lines.isEmpty()) throw new IllegalArgumentException("lines kosong");
        this.lines = lines;
        this.taxRate = taxRate;
        this.serviceRate = serviceRate;
    }


    public double subtotal() {
        return lines.stream().mapToDouble(OrderLine::getLineTotal).sum();
    }


    public double tax() { return subtotal() * taxRate; }
    public double service() { return subtotal() * serviceRate; }
    public double total() { return subtotal() + tax() + service(); }
}