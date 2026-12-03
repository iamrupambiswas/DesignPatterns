package Creational.Factory.FactoryMethodSystem;

import Creational.Factory.DocumentParserSystem.DocumentParser;

public abstract class ImportJob {

    // The factory method: subclasses decide which parser to create
    protected abstract DocumentParser createParser();

    public void run(byte[] data) {
        System.out.println("Import started");
        createParser().parse(data);
        System.out.println("Import finished");
    }
}
