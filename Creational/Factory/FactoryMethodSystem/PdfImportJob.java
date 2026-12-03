package Creational.Factory.FactoryMethodSystem;

import Creational.Factory.DocumentParserSystem.DocumentParser;
import Creational.Factory.DocumentParserSystem.PdfParser;

public class PdfImportJob extends ImportJob {
    @Override
    protected DocumentParser createParser() {
        return new PdfParser();
    }
}
