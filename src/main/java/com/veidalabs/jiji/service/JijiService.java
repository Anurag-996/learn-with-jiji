package com.veidalabs.jiji.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.veidalabs.jiji.dto.AskJijiRequest;
import com.veidalabs.jiji.dto.AskJijiResponse;
import com.veidalabs.jiji.entity.Profile;
import com.veidalabs.jiji.entity.Query;
import com.veidalabs.jiji.entity.Resource;
import com.veidalabs.jiji.repository.ProfileRepository;
import com.veidalabs.jiji.repository.QueryRepository;
import com.veidalabs.jiji.repository.ResourceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JijiService {

    private final ProfileRepository profileRepository;
    private final QueryRepository queryRepository;
    private final ResourceRepository resourceRepository;

    public AskJijiResponse askJiji(AskJijiRequest request) {

        // Mocked user
        Profile user = profileRepository
                .findByEmail("demo@learnwithjiji.com")
                .orElseThrow();

        // Save query
        Query query = new Query();
        query.setUserId(user.getId());
        query.setQueryText(request.getQuery());

        queryRepository.save(query);

        // Mocked AI response
        String answer = generateMockAnswer(request.getQuery());

        // Fetch resources
        List<Resource> resources = resourceRepository.findAll();

        return new AskJijiResponse(answer, resources);
    }

    private String generateMockAnswer(String q) {
        q = q.toLowerCase();

        if (q.contains("rag")) {
            return """
                    Retrieval-Augmented Generation (RAG) combines information retrieval with language models.
                    Instead of relying only on training data, the model retrieves relevant documents
                    and uses them as context to generate more accurate and up-to-date answers.
                    """;
        }

        if (q.contains("llm") || q.contains("large language model")) {
            return """
                    Large Language Models (LLMs) are AI models trained on massive text datasets.
                    They learn patterns in language to understand questions and generate
                    human-like responses, enabling tasks such as summarization, translation,
                    and question answering.
                    """;
        }

        if (q.contains("ai")) {
            return """
                    Artificial Intelligence (AI) refers to systems that can perform tasks
                    requiring human-like intelligence, such as learning, reasoning,
                    and problem-solving, by analyzing data and patterns.
                    """;
        }

        if (q.contains("machine learning")) {
            return """
                    Machine Learning is a subset of AI where models learn from data
                    rather than being explicitly programmed. It enables systems to
                    improve their performance as they are exposed to more data.
                    """;
        }

        return """
                This is a mocked AI response generated using predefined logic.
                In a production system, this would be replaced by a real
                large language model integrated with relevant learning resources.
                """;
    }

}
