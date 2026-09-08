package com.pr_reviewer.activityservice.Repository;

import com.pr_reviewer.activityservice.Model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepository extends MongoRepository<Activity, String> {
}
