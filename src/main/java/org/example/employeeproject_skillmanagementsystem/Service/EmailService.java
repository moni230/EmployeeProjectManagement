package org.example.employeeproject_skillmanagementsystem.Service;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.mail.internet.MimeMessage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

    @Service
    public class EmailService {

        @Autowired
        private AssignmentService assignmentService;

        @Autowired
        private JavaMailSender mailSender;

        @Value("${employee.report.recipient}")
        private String recipient;

        public void sendUnassignedEmployeeReport() throws Exception {

            List<Employees> employees = assignmentService.getUnassignedEmployees();

            byte[] pdf = generatePdf(employees);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(recipient);
            helper.setSubject("Unassigned Employee Report");
            helper.setText(
                    "Hello Administrator,\n\n"
                            + "Please find attached the latest unassigned employee report.\n"
                            + "Total unassigned employees: " + employees.size()
                            + "\n\nRegards,\n Project Management System"
            );

            helper.addAttachment(
                    "Unassigned_Employees_Report.pdf",
                    new ByteArrayResource(pdf)
            );

            mailSender.send(message);
        }

        private byte[] generatePdf(List<Employees> employees)
                throws IOException {
            try (PDDocument document = new PDDocument();
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {

                PDPage page = new PDPage();
                document.addPage(page);

                PDPageContentStream content = new PDPageContentStream(document, page);

                float y = 750;

                y = writeLine(content, 50, y,
                        "UNASSIGNED EMPLOYEE REPORT",
                        PDType1Font.HELVETICA_BOLD, 16);

                y -= 12;
                y = writeLine(content, 50, y,
                        "Generated: " + LocalDateTime.now(),
                        PDType1Font.HELVETICA, 10);

                y -= 12;
                y = writeLine(content, 50, y,
                        "Total unassigned employees: " + employees.size(),
                        PDType1Font.HELVETICA_BOLD, 11);

                y -= 20;

                if (employees.isEmpty()) {
                    writeLine(content, 50, y,
                            "No unassigned employees are available.",
                            PDType1Font.HELVETICA, 11);
                } else {
                    for (Employees employee : employees) {

                        if (y < 110) {
                            content.close();
                            page = new PDPage();
                            document.addPage(page);
                            content = new PDPageContentStream(document, page);
                            y = 750;
                        }

                        y = writeLine(content, 50, y, "Employee ID: " + employee.getEmpId(),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Name: " + (employee.getEmpName()),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Email: " + (employee.getEmail()),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Department: " + (employee.getDepartment()),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Designation: " + (employee.getDesignation()),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Experience: " + employee.getExperience(),
                                PDType1Font.HELVETICA, 10);
                        y = writeLine(content, 50, y, "Skills: " + (employee.getSkills()),
                                PDType1Font.HELVETICA, 10);

                        y -= 10;
                        y = writeLine(content, 50, y, "----------------------------------------------",
                                PDType1Font.HELVETICA, 10);
                        y -= 12;
                    }
                }

                content.close();
                document.save(output);
                return output.toByteArray();
            }
        }

        private float writeLine(PDPageContentStream content,
                                float x, float y,
                                String text,
                                PDType1Font font,
                                int fontSize) throws IOException {

            content.beginText();
            content.setFont(font, fontSize);
            content.newLineAtOffset(x, y);
            content.showText(text);
            content.endText();

            return y - (fontSize + 7);
        }
    }