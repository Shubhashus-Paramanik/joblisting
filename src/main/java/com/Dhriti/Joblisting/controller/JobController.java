package com.Dhriti.Joblisting.controller;

import com.Dhriti.Joblisting.model.JobPost;
import com.Dhriti.Joblisting.repository.Implementation;
import com.Dhriti.Joblisting.repository.JobRepository;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController

public class JobController {
    @Autowired
  JobRepository jobRepository;
    @Autowired
  Implementation implementation;

    //for any type of client request first open the index page of swagger
    @RequestMapping(value = "/")
    public void redirect(HttpServletResponse response)throws IOException{
        response.sendRedirect("/swagger-ui/index.html");
    }

    @GetMapping("/posts")
    public  List<JobPost> getAllPost(){
  return jobRepository.findAll();

    }
    @PostMapping("/posts")
    public JobPost postData(@RequestBody JobPost jobPost){
      return  jobRepository.save(jobPost);
    }

    @GetMapping("/posts/{text}")
    public List<JobPost> search(@PathVariable String text){
      return implementation.findByText(text);
    }


}
