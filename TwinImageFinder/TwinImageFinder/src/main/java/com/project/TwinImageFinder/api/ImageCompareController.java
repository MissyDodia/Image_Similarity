package com.project.TwinImageFinder.api;

import com.project.TwinImageFinder.embedding.PythonClipClient;
import com.project.TwinImageFinder.model.SimilarityResponse;
import com.project.TwinImageFinder.similarity.CosineSimilarityUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/compare")
public class ImageCompareController {

    private final PythonClipClient embeddingService;

    public ImageCompareController(PythonClipClient embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public SimilarityResponse compare(
            @RequestParam MultipartFile image1,
            @RequestParam MultipartFile image2) throws Exception {

        float[] v1 = embeddingService.embed(image1);
        float[] v2 = embeddingService.embed(image2);

        double score = CosineSimilarityUtil.cosine(v1, v2);
        double percent = score * 100;

        String label =
                percent >= 98 ? "Exact Similar" :
                percent >= 80 ? "Almost Similar" :
                percent >= 50 ? "Little Similar" :
                "Totally Different";

        return new SimilarityResponse(percent, label);
    }
}
