package com.Dhriti.Joblisting.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.Dhriti.Joblisting.model.JobPost;
public interface JobRepository extends MongoRepository<JobPost,String> {

}
