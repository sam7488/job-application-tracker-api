package np.sumit.job_application_tracker_api.specification;

import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.entity.*;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;

public class JobApplicationSpecification {

    public static Specification<JobApplication> belongsToUser(User user){
        return (root, query, cb) ->
                cb.equal(root.get("user"), user);

    }

    public static Specification<JobApplication> hasStatus(
            ApplicationStatus status
    ){

        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }

    public static Specification<JobApplication> hasApplicationDateFrom(
            LocalDate applicationDateFrom
    ){

        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(
                        root.get("applicationDate"),
                        applicationDateFrom
                );
    }

    public static Specification<JobApplication> hasApplicationDateTo(
            LocalDate applicationDateTo
    ){

        return (root, query, cb) ->
                cb.lessThanOrEqualTo(
                        root.get("applicationDate"),
                        applicationDateTo
                );
    }

    public static Specification<JobApplication> hasJobTitle(
            String jobTitle
    ){

        return (root, query, cb) ->
                cb.like(
                        cb.lower(
                                root.get("job").get("title")
                        ),
                        "%" + jobTitle.toLowerCase() + "%");
    }

    public static Specification<JobApplication> hasLocation(
            String jobLocation
    ) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(
                                root.get("job").get("location")
                        ),
                        "%" + jobLocation.toLowerCase() + "%");
    }

    public static Specification<JobApplication> hasEmploymentType(
            EmploymentType employmentType
    ) {
        return (root, query, cb) ->
                cb.equal(
                        root.get("job").get("employmentType"),
                        employmentType
                );
    }

    public static Specification<JobApplication> hasWorkMode(
            WorkMode workMode
    ) {
        return (root, query, cb) ->
                cb.equal(
                        root.get("job").get("workMode"),
                        workMode
                );
    }

    public static Specification<JobApplication> hasMinSalary(BigDecimal minSalary) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(
                        root.get("job").get("minSalary"),
                        minSalary
                );
    }

    public static Specification<JobApplication> hasMaxSalary(BigDecimal maxSalary) {
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(
                        root.get("job").get("maxSalary"),
                        maxSalary
                );
    }

    public static Specification<JobApplication> hasCompanyName(String companyName) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(
                                root.get("job").get("company").get("name")
                        ),
                        "%" + companyName.toLowerCase() + "%"
                );
    }

    public static Specification<JobApplication> addFilters(
            JobApplicationFilter filter
    ) {
        Specification<JobApplication> spec = Specification.unrestricted();

        if(filter.getStatus() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasStatus(
                            filter.getStatus()
                    )
            );
        }

        if(filter.getApplicationDateFrom() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasApplicationDateFrom(
                            filter.getApplicationDateFrom()
                    )
            );
        }

        if(filter.getApplicationDateTo() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasApplicationDateTo(
                            filter.getApplicationDateTo()
                    )
            );
        }

        if(filter.getJobTitle() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasJobTitle(
                            filter.getJobTitle()
                    )
            );
        }

        if(filter.getLocation() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasLocation(
                            filter.getLocation()
                    )
            );
        }

        if(filter.getEmploymentType() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasEmploymentType(
                            filter.getEmploymentType()
                    )
            );
        }


        if(filter.getWorkMode() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasWorkMode(
                            filter.getWorkMode()
                    )
            );
        }

        if(filter.getMinSalary() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasMinSalary(
                            filter.getMinSalary()
                    )
            );
        }

        if(filter.getMaxSalary() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasMaxSalary(
                            filter.getMaxSalary()
                    )
            );
        }

        if(filter.getCompanyName() != null){
            spec = spec.and(
                    JobApplicationSpecification.hasCompanyName(
                            filter.getCompanyName()
                    )
            );
        }

        return spec;
    }
}
