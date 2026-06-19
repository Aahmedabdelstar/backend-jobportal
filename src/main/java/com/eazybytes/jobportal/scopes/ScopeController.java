package com.eazybytes.jobportal.scopes;


import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/scope")
@RequiredArgsConstructor
public class ScopeController {

    private final RequestScopeBean requestScopeBean;
    private final SessionScopeBean sessionScopeBean;


    @GetMapping("/session")
    public ResponseEntity<String> testSessionScope (){
        sessionScopeBean.setUsername("Session ahmed");
        return ResponseEntity.ok().body(sessionScopeBean.getUsername());
    }


    @GetMapping("/test")
    public ResponseEntity<String> executeRequestScope (){
        requestScopeBean.setUsername("ahmed ali");
        return ResponseEntity.ok().body(requestScopeBean.getUsername());
    }





}
