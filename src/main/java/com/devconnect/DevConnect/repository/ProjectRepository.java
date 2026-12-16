package com.devconnect.DevConnect.repository;
import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ProjectRepository extends JpaRepository<Project,Long> {
 @Query("select distinct p from Project p left join p.members m where p.owner.developerId=:id or m.developer.developerId=:id")
 List<Project> findProjectsByDeveloperId(@Param("id") Long id);
 @Query("select distinct p from Project p join p.skills s where lower(s.name)=lower(:skill)")
 List<Project> findProjectsBySkill(@Param("skill") String skill);
}
