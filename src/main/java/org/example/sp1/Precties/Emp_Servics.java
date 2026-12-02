package org.example.sp1.Precties;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class Emp_Servics {
    private final ChatClient chatClient;
    private final BeanOutputConverter<Emp_Entity>converter;
    public Emp_Servics(ChatClient.Builder builder)
    {
        this.chatClient=builder.build();
        this.converter=new BeanOutputConverter<>(Emp_Entity.class);

        System.out.println("\n======FORMAT INSTRUCTION=====");
            System.out.println(converter.getFormat());
            System.out.println("\n ===================");
    }

    public Emp_Entity employee(String description) {
        String formateInstruction = converter.getFormat();
        System.out.println("description" + description);
        System.out.println("format" + formateInstruction);

        String airesponse = chatClient.prompt()
                .user(u -> u.text("""
                        You are an Employee Performance Analysis Expert.

                        Analyze the employee details provided below:

                       Employee Information:
                      {description}

                      Identify the following information:

                           1. Employee Name
                           2. Department
                           3. Performance Level
                           4. Skills
                           5. Strengths
                           6. Improvements

                      Instructions:
                        - Analyze only the information provided by the user.
                        - Do not invent employee details.
                        - Do not assume missing information.
                        - If any information is missing, return "Unknown".
                        - Performance Level should be Beginner, Average, Good, or Excellent,
                        only when supported by the provided information.
                        - Skills, Strengths, and Improvements should be returned as lists.
                       - Return the result strictly in the requested JSON format.

                          Output Format:
                               {format}
        """)
                        .param("description", description)
                        .param("format", formateInstruction))
                .call()
                .content();

        System.out.println("==============Raw Ai Response");
        System.out.println(airesponse);
        Emp_Entity empEntity=converter.convert(airesponse);
        System.out.println("=======converted java object===");
        System.out.println(empEntity.getEmployeeName());
        System.out.println(empEntity.getDepartment());
        System.out.println(empEntity.getImprovements());
        System.out.println(empEntity.getSkills());
        System.out.println(empEntity.getStrengths());
        System.out.println(empEntity.getPerformanceLevel());
        return empEntity;
    }
}
