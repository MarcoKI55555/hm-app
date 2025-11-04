package de.hmapp.service;
import org.springframework.stereotype.Service;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.File;
import java.io.IOException;
import java.time.YearMonth;

@Service
public class ReportService {
  public String generateMonthlyReportPdf(Long liegId, Long hausmeisterId, YearMonth month, String outDir) throws IOException {
    File d = new File(outDir, month.toString()); d.mkdirs();
    File out = new File(d, String.format("report_l%d_h%d_%s.pdf", liegId, hausmeisterId, month.toString()));
    try (PDDocument doc = new PDDocument()) {
      doc.addPage(new PDPage());
      doc.save(out);
    }
    return out.getAbsolutePath();
  }
}
