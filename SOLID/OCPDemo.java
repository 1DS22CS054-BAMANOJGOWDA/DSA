import java.util.*;

// Interface
interface ReportExporter {
    void export();
}

// Implementations
class PdfExporter implements ReportExporter {
    public void export() {
        System.out.println("PDF Report Generated");
    }
}

class ExcelExporter implements ReportExporter {
    public void export() {
        System.out.println("Excel Report Generated");
    }
}

// Service
class ReportService {
    private Map<String, ReportExporter> map = new HashMap<>();

    public ReportService() {
        map.put("PDF", new PdfExporter());
        map.put("EXCEL", new ExcelExporter());
    }

    public void generate(String type) {
        ReportExporter exporter = map.get(type);
        if (exporter != null) {
            exporter.export();
        } else {
            System.out.println("Unsupported type");
        }
    }
}

// Main
public class OCPDemo {
    public static void main(String[] args) {
        ReportService service = new ReportService();

        service.generate("PDF");
        service.generate("EXCEL");

        // Add new feature WITHOUT modifying old code
        service.generate("HTML"); // Unsupported now
    }
}
