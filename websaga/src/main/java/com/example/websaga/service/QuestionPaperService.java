package com.example.websaga.service;


import com.example.websaga.modals.QuestionPaper;
import com.example.websaga.repository.QuestionPaperRepository;
import com.example.websaga.utils.AcademicYearUtil;
import com.example.websaga.utils.PdfGeneratorUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class QuestionPaperService {

    private final QuestionPaperRepository qpRepository;

    public QuestionPaperService(QuestionPaperRepository qpRepository) {
        this.qpRepository = qpRepository;
    }

    // Generate QP
    public QuestionPaper generateQP(
            Long programId,
            Long courseId,
            String assessmentType,
            LocalDate examDate,
            String regulation,
            int year,
            int semester,
            List<String> questions) {

        QuestionPaper qp = new QuestionPaper();
        qp.setProgramId(programId);
        qp.setCourseId(courseId);
        qp.setAssessmentType(assessmentType);
        qp.setExamDate(examDate);
        qp.setRegulation(regulation);
        qp.setYear(year);
        qp.setSemester(semester);
        qp.setAcademicYear(AcademicYearUtil.getCurrentAcademicYear());

        String fileName = "QP_" + courseId + "_" + System.currentTimeMillis() + ".pdf";
        String header = "AUTOMATED QUESTION PAPER\nAcademic Year: " + qp.getAcademicYear();

        String pdfPath = PdfGeneratorUtil.generateQP(fileName, header, questions);
        qp.setPdfPath(pdfPath);

        return qpRepository.save(qp);
    }

    // Get QP
    public QuestionPaper getQP(Long id) {
        return qpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QP not found"));
    }
}
