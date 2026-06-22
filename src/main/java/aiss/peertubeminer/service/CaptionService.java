package aiss.peertubeminer.service;

import aiss.peertubeminer.model.peertube.Caption;
import aiss.peertubeminer.model.peertube.CaptionSearch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CaptionService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${peertubeminer.baseuri}")
    private String peertubeBaseUri;

    public List<Caption> getCaptions(String videoId) {
        String url = peertubeBaseUri + "/videos/" + videoId + "/captions";
        CaptionSearch search = restTemplate.getForObject(url, CaptionSearch.class);

        if (search != null && search.getData() != null) {
            return search.getData();
        }
        return new ArrayList<>();
    }
}

