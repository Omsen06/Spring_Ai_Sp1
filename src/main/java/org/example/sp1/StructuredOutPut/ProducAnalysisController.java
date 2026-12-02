
package org.example.sp1.StructuredOutPut;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProducAnalysisController {

    private final ProductAnalysis_Service productAnalysisService;

    public ProducAnalysisController(
            ProductAnalysis_Service productAnalysisService) {
        this.productAnalysisService = productAnalysisService;
    }

    @PostMapping("/analysis")
    public ProductAnalysis analysis(
            @RequestBody ProductRequest request) {

            System.out.println("Received request: " + request);

        if (request == null || request.description() == null) {
                throw new IllegalStateException(
                    "Request body must contain a description field");
        }

        return productAnalysisService.analysisproduct(
                request.description());
    }

    public record ProductRequest(String description) {}
}
