
package org.example.sp1.Postgres;

import org.example.sp1.PromptConfig;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class Order_Controller {

    private final ChatClient chatClient;
    private final Order_Repo orderRepo;

    public Order_Controller(ChatClient.Builder builder,
                            Order_Repo orderRepo) {

        this.chatClient = builder.build();
        this.orderRepo = orderRepo;
    }

    @GetMapping("/order")
    public String orderPage() {
        return "order";
    }

    @PostMapping("/ask-order")
    public String orderAssistance(
            @RequestParam String orderId,
            @RequestParam String question,
            Model model) {

        Optional<Order_Entity> orderEntity =
                orderRepo.findByOrderId(orderId);

        if (orderEntity.isEmpty()) {
            model.addAttribute("response",
                    "No order record found for Order ID: " + orderId);
            return "order";
        }

        Order_Entity order = orderEntity.get();

        String context = """
                Customer Name: %s
                Order ID: %s
                Product: %s
                Order Status: %s
                Expected Delivery: %s
                """.formatted(
                order.getCustomer_name(),
                order.getOrderId(),
                order.getProduct_name(),
                order.getOrder_status(),
                order.getExpected_delivery()
        );

        String prompt = """
                Order Information:
                %s

                Customer Question:
                %s

                Return only a valid JSON object containing:
                - orderStatus
                - expectedDelivery
                - customerName
                - message

                Do not invent any information.
                Answer in simple English.
                """.formatted(context, question);

        String response = chatClient.prompt()
                .system(PromptConfig.Customer_Surpport)
                .user(prompt)
                .options(GoogleGenAiChatOptions.builder()
                        .temperature(0.1)
                        )
                .call()
                .content();

        model.addAttribute("response", response);

        return "order";
    }
}
