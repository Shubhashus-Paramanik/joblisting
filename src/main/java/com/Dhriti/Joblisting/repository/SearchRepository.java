package com.Dhriti.Joblisting.repository;

import com.Dhriti.Joblisting.model.JobPost;


import java.util.List;


public interface SearchRepository {
  List<JobPost> findByText(String text);

}
