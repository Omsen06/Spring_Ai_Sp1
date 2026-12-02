
package org.example.sp1.AI_Analysis;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DocumentService {

    private final ChatClient chatClient;
    private final MapOutputConverter converter;

    public DocumentService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
        this.converter = new MapOutputConverter();
    }

    public Map<String, Object> analyze(String document, String text) {

        Map<String, Object> result = chatClient.prompt()

                .system("""
                        You are an intelligent document analyzer.

                        Analyze the provided document carefully.

                        The output fields and structure must be
                        decided dynamically based on the document type.

                        For example:
                        - Resume: personal details, education, skills,
                          projects and experience.
                        - Invoice: invoice number, date, seller,
                          buyer, items and total amount.
                        - Employee Report: employee name, department,
                          performance and skills.
                        - Student Report: student name, subjects,
                          marks and result.

                        These are only examples.
                        Decide the most relevant fields for the
                        actual document.

                        Do not invent missing information.
                        Use null or empty lists when information
                        is unavailable.

                        Return structured JSON only.
                        """)

                .user(u -> u.text("""
                        Analyze this document.

                        Document Type:
                        {document}

                        Document Content:
                        {text}

                        Extract all relevant information and
                        create a suitable structured output.
                        """)
                        .param("document", document)
                        .param("text", text))

                .call()

                .entity(converter);

        System.out.println("\n========== AI EXTRACTED DATA ==========");

        for (Map.Entry<String, Object> entry : result.entrySet()) {
            System.out.println("Key   : " + entry.getKey());
            System.out.println("Value : " + entry.getValue());
            System.out.println("-----------------------------------");
        }

        return result;
    }
}
