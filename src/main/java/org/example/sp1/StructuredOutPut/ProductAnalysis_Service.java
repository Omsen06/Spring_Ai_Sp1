package org.example.sp1.StructuredOutPut;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class    ProductAnalysis_Service {
    private final ChatClient chatClient;
    private final BeanOutputConverter<ProductAnalysis> converter;

    public ProductAnalysis_Service(
            ChatClient.Builder builder){
        this.chatClient=builder.build();
        this.converter=new BeanOutputConverter<>(ProductAnalysis.class);


        System.out.println("\n ======== FORMAT INSTRUTION======");
                System.out.println(converter.getFormat());
                System.out.println("\n =========================");
    }
    public ProductAnalysis analysisproduct(String description){
        String formateInstruction=converter.getFormat();
        System.out.println("Description ="+description);
        System.out.println("Formate: ="+formateInstruction);
        String aiResponse=chatClient.prompt()
                .user(u->u.text("""
                        you are an expert product analysis. Analysis the following product description.
                        Product Description 
                        {description}
                        
                        Identity
                        1. product category
                        2.key features 
                        3.Target auideance
                        4.pros
                        5.cons
                        Base your analysis on the provided description .
                        do not invent specification that are not provided.
                        In information is uncleared ,unclearance, clear indicate that in the relevant fields formate.
                        {formate}
                        """)
                        .param("description",description)
                        .param("formate",formateInstruction))
                .call()
                .content();

        System.out.println("==============Raw Ai Response");
        System.out.println(aiResponse);
        ProductAnalysis analysis=converter.convert(aiResponse);
        System.out.println("==========Converted Java object");
        System.out.println(analysis.getCategory());
        System.out.println(analysis.getTargetAudience());
        System.out.println(analysis.getFeatures());
        System.out.println(analysis.getPros());
        System.out.println(analysis.getCons());
        return analysis;

    }



















}
