package com.eazybytes.jobportal.company;


import com.eazybytes.jobportal.entity.Company;
import com.eazybytes.jobportal.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("companies")
@RequiredArgsConstructor
public class CompanyController {

    final private ICompanyService companyService;


    @GetMapping(version = "1.0")
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> complanyList = companyService.getAllCompanies();
        return ResponseEntity.ok().body(complanyList);
    }


    @GetMapping(version = "2.0")
    public ResponseEntity<String> getAllCompaniesNew() {
        return ResponseEntity.ok().body("Update CompaniesList \n ahmed111");
    }


}