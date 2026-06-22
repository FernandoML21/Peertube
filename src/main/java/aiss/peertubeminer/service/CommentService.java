package aiss.peertubeminer.service;

import aiss.peertubeminer.model.peertube.Comment;
import aiss.peertubeminer.model.peertube.CommentSearch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${peertubeminer.baseuri}")
    private String peertubeBaseUri;

    public List<Comment> getComments(String videoId, int maxComments) {
        String url = peertubeBaseUri + "/videos/" + videoId + "/comment-threads?count=" + maxComments;
        CommentSearch search = restTemplate.getForObject(url, CommentSearch.class);

        if (search != null && search.getComment() != null) {
            return search.getComment();
        }
        return new ArrayList<>();
    }
}
