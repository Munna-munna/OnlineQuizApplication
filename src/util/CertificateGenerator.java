package util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Element;
import com.itextpdf.text.pdf.PdfWriter;


import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;

public class CertificateGenerator {

    private static String filePath;

    public static String generateCertificate(
            String username,
            String quizName,
            double score,
            double percentage
    ) {

        try {

            String fileName =
                    "Certificate_" + username + "_" + quizName + ".pdf";

            filePath = System.getProperty("user.dir") + File.separator + fileName;

            Document document = new Document();

            PdfWriter.getInstance(document,
                    new FileOutputStream(filePath));

            document.open();

            // TITLE
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);

            Paragraph title = new Paragraph(
                    "ONLINE QUIZ SYSTEM CERTIFICATE",
                    titleFont
            );
            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(new Paragraph("\n\n"));

            // BODY
            Font body = new Font(Font.FontFamily.HELVETICA, 14);

            document.add(new Paragraph("This is to certify that", body));
            document.add(new Paragraph("\n"));

            Font nameFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);

            document.add(new Paragraph(username, nameFont));

            document.add(new Paragraph("\nhas successfully completed the quiz:", body));

            Font quizFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);

            document.add(new Paragraph(quizName, quizFont));

            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Score: " + score, body));
            document.add(new Paragraph("Percentage: " + String.format("%.2f", percentage) + "%", body));

            document.add(new Paragraph("Date: " + LocalDateTime.now(), body));

            document.add(new Paragraph("\n\n"));

            Paragraph footer = new Paragraph("Congratulations!", body);
            footer.setAlignment(Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

            return filePath;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
