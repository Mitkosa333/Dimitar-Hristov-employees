package com.employees.be.repository;

import com.employees.be.dto.ColleagueCollaborationProjection;
import com.employees.be.model.Employment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ColleaguesRepository extends CrudRepository<Employment, Long> {
  @Query(
      value =
          """
            WITH colleague_pairs AS (
                SELECT
                    LEAST(e1.employee_id, e2.employee_id) as employee_id1,
                    GREATEST(e1.employee_id, e2.employee_id) as employee_id2,
                    e1.project_id,
                    GREATEST(e1.date_from, e2.date_from) as overlap_start,
                    LEAST(COALESCE(e1.date_to, CURRENT_DATE), COALESCE(e2.date_to, CURRENT_DATE)) as overlap_end
                FROM employment e1
                JOIN employment e2 ON e1.project_id = e2.project_id
                    AND e1.employee_id != e2.employee_id
                    AND e1.date_from <= COALESCE(e2.date_to, CURRENT_DATE)
                    AND e2.date_from <= COALESCE(e1.date_to, CURRENT_DATE)
            )
            SELECT
                employee_id1 as employeeId1,
                employee_id2 as employeeId2,
                project_id as projectId,
                (EXTRACT(EPOCH FROM (overlap_end::timestamp - overlap_start::timestamp)) / 86400 + 1)::integer as daysWorked
            FROM colleague_pairs
            WHERE overlap_start <= overlap_end
            ORDER BY employee_id1, employee_id2, project_id
            """,
      nativeQuery = true)
  List<ColleagueCollaborationProjection> findAllColleagueCollaborations();
}
