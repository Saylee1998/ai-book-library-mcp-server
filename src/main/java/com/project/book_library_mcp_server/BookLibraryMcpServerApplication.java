package com.project.book_library_mcp_server;

import com.project.book_library_mcp_server.tools.BookTool;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class BookLibraryMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookLibraryMcpServerApplication.class, args);
	}


	@Bean
	public List<ToolCallback> bookToolCallbacks(BookTool bookTool) {

		return List.of(ToolCallbacks.from(bookTool));
	}

}
