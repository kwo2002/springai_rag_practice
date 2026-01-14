/*
 * Copyright 2012-2024 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package kr.co.kyobobook.aidemo2.genai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
public class DemoChatController {

	private final ChatClient chatClient;

	public DemoChatController(ChatClient chatClient) {
		this.chatClient = chatClient;
	}

	@GetMapping("/chat")
	public String exchange(@RequestParam("q") String query) {
		return this.chatClient.prompt().user(u -> u.text(query)).call().content();
	}

}
