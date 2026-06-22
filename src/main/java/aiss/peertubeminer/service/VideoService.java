package aiss.peertubeminer.service;

import aiss.peertubeminer.model.peertube.Video;
import aiss.peertubeminer.model.peertube.VideoSearch;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class VideoService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${peertubeminer.baseuri}")
    private String peertubeBaseUri;

    public List<Video> getVideos(String channelId, int maxVideos) {
        String url = peertubeBaseUri + "/video-channels/" + channelId + "/videos?count=" + maxVideos;
        VideoSearch search = restTemplate.getForObject(url, VideoSearch.class);

        if (search != null && search.getData() != null) {
            return search.getData();
        }
        return new ArrayList<>();
    }
}
