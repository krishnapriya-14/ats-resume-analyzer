package com.resume.resume.analyzer.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.resume.resume.analyzer.model.AnalysisResult;

@Service
public class ResumeAnalyzerService {

    private static final Set<String> SKILLS = Set.of(

"java",
"spring",
"spring boot",
"microservices",
"hibernate",
"jpa",
"rest api",
"soap",
"kafka",
"aws",
"azure",
"gcp",
"docker",
"kubernetes",
"jenkins",
"git",
"github",
"terraform",
"ansible",
"redis",
"mongodb",
"oracle",
"mysql",
"postgresql",
"angular",
"react",
"typescript",
"javascript",
"python",
"linux",
"splunk",
"elk",
"rabbitmq"
);

    public AnalysisResult analyze(
            String resume,
            String jobDescription) {

        resume = resume.toLowerCase();
        jobDescription = jobDescription.toLowerCase();

        Set<String> resumeSkills =
                extractSkills(resume);

        Set<String> jdSkills =
                extractSkills(jobDescription);

        Set<String> matched =
                new HashSet<>(resumeSkills);

        matched.retainAll(jdSkills);

        Set<String> missing =
                new HashSet<>(jdSkills);

        missing.removeAll(resumeSkills);

        double score = 0;

        if(!jdSkills.isEmpty()) {
            score =
                    (matched.size() * 100.0)
                            / jdSkills.size();
        }

        AnalysisResult result =
                new AnalysisResult();

        result.setMatchScore(score);
        result.setMatchedSkills(
                new ArrayList<>(matched));

        result.setMissingSkills(
                new ArrayList<>(missing));

List<String> suggestions = new ArrayList<>();

for(String skill : missing) {

    suggestions.add(
        "Add project experience using "
        + skill);
}

result.setSuggestions(
        suggestions);
        return result;
    }

    private Set<String> extractSkills(
            String text) {

        Set<String> found =
                new HashSet<>();

        for(String skill : SKILLS) {

            if(text.contains(skill)) {
                found.add(skill);
            }
        }

        return found;
    }
}