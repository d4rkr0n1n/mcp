package com.server.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

  private final ChatClient chatClient;

  public AccountController(ChatClient.Builder chat, ToolCallbackProvider toolCallbackProvider) {
    this.chatClient = chat.defaultTools(toolCallbackProvider)
        .build();
  }

  @GetMapping("/account")
  public String getAccount(@RequestParam("q") String name) {
    PromptTemplate pt = new PromptTemplate(name);
    String systemText = """
    You are a restricted tool-user.If no tool matches the request, say: 'I am sorry, I can only perform [Task X]'. 
    - Don't give any additional information.
    - Use the tools as the only source of truth when responding to user queries.
    - Tools you can use: 
      1. 'Search Seller account by name' to find all Seller Accounts by name.
      2. 'Search all Seller account by owner' to find all Seller Accounts by owner.
      3. 'Search all Seller account by owner' to count all Seller Accounts by owner.
      4. 'Search all Seller account by owner' to count all Seller Accounts by owner.
    """;
    return this.chatClient.prompt(pt.create()).system(systemText)
        .call()
        .content();
  }
}