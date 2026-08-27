package com.molat.jobtracker.controller;

import com.molat.jobtracker.dto.JobApplicationResponse;
import com.molat.jobtracker.model.JobApplication;
import com.molat.jobtracker.service.JobApplicationService;
import com.molat.jobtracker.dto.JobStatisticsResponse;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // عرض كل طلبات التوظيف
    @GetMapping
    public List<JobApplicationResponse> getAllJobs() {
        return service.getAllJobs();
    }

    // البحث حسب اسم الشركة
    @GetMapping("/search")
    public List<JobApplicationResponse> searchJobs(
            @RequestParam String company) {

        return service.searchByCompany(company);
    }

    // إنشاء طلب توظيف جديد
    @PostMapping
    public JobApplicationResponse createJob(
            @Valid @RequestBody JobApplication job) {

        return service.saveJob(job);
    }

    // تعديل طلب توظيف موجود
    @PutMapping("/{id}")
    public JobApplicationResponse updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobApplication job) {

        return service.updateJob(id, job);
    }

    // حذف طلب توظيف
    @DeleteMapping("/{id}")
    public void deleteJob(
            @PathVariable Long id) {

        service.deleteJob(id);
    }

    // فلترة حسب الحالة
    @GetMapping("/filter")
    public List<JobApplicationResponse> filterJobs(
            @RequestParam String status) {

        return service.filterByStatus(status);
    }

    // فلترة حسب الشركة والحالة
    @GetMapping("/filter/advanced")
    public List<JobApplicationResponse> filterAdvanced(
            @RequestParam String company,
            @RequestParam String status) {

        return service.filterByCompanyAndStatus(company, status);
    }

    // ترتيب النتائج
    @GetMapping("/sort")
    public List<JobApplicationResponse> sortJobs(
            @RequestParam String field,
            @RequestParam(defaultValue = "asc") String direction) {

        return service.getJobsSorted(field, direction);
    }

    // تقسيم النتائج إلى صفحات
    @GetMapping("/page")
    public Page<JobApplicationResponse> getJobsPage(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getJobsPage(page, size);
    }

    // بحث + فلترة + ترتيب + Pagination
    @GetMapping("/advanced")
    public Page<JobApplicationResponse> searchAdvanced(
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String country,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "company") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return service.searchJobs(
                company,
                status,
                country,
                page,
                size,
                sortBy,
                direction
        );
         }
        // إحصائيات طلبات التوظيف
@GetMapping("/stats")
public JobStatisticsResponse getStatistics() {
    return service.getStatistics();
}
   
}