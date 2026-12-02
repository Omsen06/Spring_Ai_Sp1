package org.example.sp1.AI_Analysis;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/aii")
public class Document_Controller {
    private final DocumentService documentService;
    public Document_Controller(DocumentService documentService){
        this.documentService=documentService;
    }
    @PostMapping("/analyze")
    public Map<String, Object>analyze(
            @RequestBody DocumentRequest_DTO requestDto
    ){
        return documentService.analyze(
                requestDto.document(),
                requestDto.text()
        );
    }
}
