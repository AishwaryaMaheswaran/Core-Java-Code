package COREJAVA;

abstract class DataExporter {

  
    public final void export() {
        prepare();
        serialize();
        write();
        System.out.println();
    }

    
    protected abstract void prepare();
    protected abstract void serialize();
    protected abstract void write();
}


class CSVExporter extends DataExporter {

    @Override
    protected void prepare() {
        System.out.println("CSV Prepare");
    }

    @Override
    protected void serialize() {
        System.out.println("CSV Serialize");
    }

    @Override
    protected void write() {
        System.out.println("CSV Write");
    }
}


class JSONExporter extends DataExporter {

    @Override
    protected void prepare() {
        System.out.println("JSON Prepare");
    }

    @Override
    protected void serialize() {
        System.out.println("JSON Serialize");
    }

    @Override
    protected void write() {
        System.out.println("JSON Write");
    }
}

public class TemplateMethodDemo {
    public static void main(String[] args) {

        DataExporter csv = new CSVExporter();
        csv.export();

        DataExporter json = new JSONExporter();
        json.export();
    }
}

