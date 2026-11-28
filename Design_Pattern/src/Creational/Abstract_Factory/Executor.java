package Creational.Abstract_Factory;

public class Executor {
    public static void main(String[] args) {
        CompanyFactory msi = new MsiFactory();
        Gpu msiGpu = msi.createGpu();
        Monitor msiMonitor = msi.createMonitor();

        CompanyFactory asus = new AsusFactory();
        Gpu asusGpu = asus.createGpu();
        Monitor asusMonitor = asus.createMonitor();
        System.out.println("MSI");
        msiGpu.assemble();
        msiMonitor.assemble();
        System.out.println("ASUS");
        asusGpu.assemble();
        asusMonitor.assemble();





    }
}
