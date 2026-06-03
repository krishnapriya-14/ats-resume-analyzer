# ATS Resume Analyzer 🚀

A Spring Boot web application that analyzes a resume against a job description and provides an ATS-style match score, identifies missing skills, and suggests resume improvements.

## Live Demo

https://ats-resume-analyzer-production-eb7d.up.railway.app/

## GitHub Repository

https://github.com/krishnapriya-14/ats-resume-analyzer

---

## Overview

The ATS Resume Analyzer helps job seekers understand how well their resumes align with job descriptions. Users can paste their resume and a target job description into the application and instantly receive:

* ATS Match Score
* Matched Skills
* Missing Skills
* Resume Improvement Suggestions

This project was built to demonstrate Java backend development, Spring Boot MVC architecture, and cloud deployment.

---

## Features

### Resume Analysis

* Compare resume content against job descriptions
* Identify matching keywords and skills

### ATS Match Score

* Calculate compatibility percentage
* Provide quick insight into resume-job alignment

### Missing Skills Detection

* Highlight skills present in the job description but missing from the resume

### Resume Improvement Suggestions

* Generate actionable recommendations for improving the resume

### Responsive User Interface

* Built using Bootstrap for a clean and modern user experience

### Cloud Deployment

* Hosted and accessible online using Railway

---

## Technology Stack

### Backend

* Java 21
* Spring Boot 3.5
* Spring MVC

### Frontend

* Thymeleaf
* HTML5
* CSS3
* Bootstrap 5

### Build Tool

* Maven

### Version Control

* Git
* GitHub

### Deployment

* Railway

---

## Project Architecture

```text
User
  |
  v
Browser UI (Thymeleaf + Bootstrap)
  |
  v
Spring MVC Controller
  |
  v
Resume Analyzer Service
  |
  v
Skill Matching Logic
  |
  v
Analysis Results
```

---

## Application Workflow

1. User enters Resume content.
2. User enters Job Description content.
3. Application extracts predefined skills.
4. Matching skills are identified.
5. Missing skills are calculated.
6. ATS Match Score is generated.
7. Improvement suggestions are displayed.

---

## Sample Analysis

### Resume

```text
Java
Spring Boot
AWS
Kafka
```

### Job Description

```text
Java
Spring Boot
AWS
Docker
Kubernetes
Terraform
```

### Output

```text
Match Score: 50%

Matched Skills:
- Java
- Spring Boot
- AWS

Missing Skills:
- Docker
- Kubernetes
- Terraform

Suggestions:
- Add project experience using Docker
- Add project experience using Kubernetes
- Add project experience using Terraform
```

---

## Getting Started

### Prerequisites

* Java 21
* Maven
* Git

### Clone Repository

```bash
git clone https://github.com/krishnapriya-14/ats-resume-analyzer.git
```

### Navigate to Project

```bash
cd ats-resume-analyzer
```

### Run Application

```bash
./mvnw spring-boot:run
```

### Open Browser

```text
http://localhost:8080
```

---

## Future Enhancements

* PDF Resume Upload
* Resume Parsing
* AI-Powered Resume Suggestions
* Download Analysis Report as PDF
* Advanced ATS Scoring Algorithm
* User Authentication
* Resume History Tracking
* Skill Recommendation Engine

---

## Learning Outcomes

Through this project, I gained hands-on experience with:

* Java 21
* Spring Boot
* MVC Architecture
* Thymeleaf
* Maven
* Git & GitHub
* Cloud Deployment
* Web Application Development

---

## Author

Krishna Priya

LinkedIn: Add your LinkedIn profile URL

GitHub: https://github.com/krishnapriya-14

---

⭐ If you found this project useful, feel free to star the repository and share your feedback.
