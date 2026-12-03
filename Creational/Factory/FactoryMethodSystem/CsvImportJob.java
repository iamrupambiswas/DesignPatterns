package Creational.Factory.FactoryMethodSystem;

import Creational.Factory.DocumentParserSystem.CsvParser;
import Creational.Factory.DocumentParserSystem.DocumentParser;

public class CsvImportJob extends ImportJob {
    @Override
    protected DocumentParser createParser() {
        return new CsvParser();
    }
}
