package edu.zuj.oop.week12.lecture3;

public class Table {

   private int tablenumber;

    public Table() {
    }

    public Table(int tablenumber) {
        this.tablenumber = tablenumber;
    }

    public int getTablenumber() {
        return tablenumber;
    }

    public void setTablenumber(int tablenumber) {
        this.tablenumber = tablenumber;
    }

    @Override
    public String toString() {
        return "Table{" + "tablenumber=" + tablenumber + '}';
    }
   
   
}
