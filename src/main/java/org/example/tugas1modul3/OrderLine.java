package org.example.tugas1modul3.tugas1modul3;


import javafx.beans.property.*;


public class OrderLine {
    private final ObjectProperty<MenuItem> item = new SimpleObjectProperty<>();
    private final IntegerProperty qty = new SimpleIntegerProperty(1);
    private final DoubleProperty lineTotal = new SimpleDoubleProperty(0);


    public OrderLine(MenuItem item, int qty) {
        this.item.set(item);
        this.qty.set(qty);
        recalc();
// re-hitung jika qty berubah
        this.qty.addListener((obs, o, n) -> recalc());
    }


    private void recalc() {
        if (getItem() != null) {
            lineTotal.set(getItem().getPrice() * getQty());
        }
    }


    public MenuItem getItem() { return item.get(); }
    public void setItem(MenuItem i) { item.set(i); recalc(); }
    public ObjectProperty<MenuItem> itemProperty() { return item; }


    public int getQty() { return qty.get(); }
    public void setQty(int q) { qty.set(q); }
    public IntegerProperty qtyProperty() { return qty; }


    public double getLineTotal() { return lineTotal.get(); }
    public ReadOnlyDoubleProperty lineTotalProperty() { return lineTotal; }
}