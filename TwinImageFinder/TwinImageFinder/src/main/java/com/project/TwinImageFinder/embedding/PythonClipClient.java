package com.project.TwinImageFinder.embedding;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class PythonClipClient {

    private static final String CLIP_URL = "http://localhost:8000/embed";
    private final RestTemplate restTemplate = new RestTemplate();

    public float[] embed(MultipartFile file) throws Exception {

        ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", resource);

        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(CLIP_URL, request, Map.class);

        List<Double> vectorList = (List<Double>) response.getBody().get("vector");

        float[] vector = new float[vectorList.size()];
        for (int i = 0; i < vector.length; i++) {
            vector[i] = vectorList.get(i).floatValue();
        }

        return vector;
    }
}
