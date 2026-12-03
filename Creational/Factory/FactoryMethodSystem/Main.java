package Creational.Factory.FactoryMethodSystem;

public class Main {
    public static void main(String[] args) {
        ImportJob pdfJob = new PdfImportJob();
        pdfJob.run(new byte[0]);

        ImportJob csvJob = new CsvImportJob();
        csvJob.run(new byte[0]);
    }
}
