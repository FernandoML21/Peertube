package aiss.peertubeminer.controller;

import aiss.peertubeminer.etl.Transformer;
import aiss.peertubeminer.model.peertube.Channel;
import aiss.peertubeminer.model.peertube.Video;
import aiss.peertubeminer.model.videominer.VMChannel;
import aiss.peertubeminer.service.CaptionService;
import aiss.peertubeminer.service.ChannelService;
import aiss.peertubeminer.service.CommentService;
import aiss.peertubeminer.service.VideoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Tag(name = "PeerTubeMiner", description = "API para extraer datos de PeerTube y enviarlos a VideoMiner")
@RestController
@RequestMapping("/peertube") // <- Cambiado para que funcione con /peertube/tv
public class ChannelController {

    @Autowired
    private ChannelService channelService;

    @Autowired
    private VideoService videoService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private CaptionService captionService;

    @Autowired
    private RestTemplate restTemplate;

    // Cogemos los límites de application.properties
    @Value("${peertubeminer.maxVideos}")
    private int maxVideos;

    @Value("${peertubeminer.maxComments}")
    private int maxComments;

    // La URL de destino de VideoMiner
    @Value("${videominer.uri}")
    private String videominerUri;

    @Value("${videominer.api.key}")
    private String apiKey;



    @Operation(
            summary = "Previsualizar canal de PeerTube",
            description = "Extrae y transforma los datos de un canal de PeerTube " +
                    "sin enviarlos a VideoMiner. Útil para verificar el mapeo " +
                    "de datos antes de almacenarlos"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Canal obtenido y transformado correctamente"),
            @ApiResponse(responseCode = "404", description = "Canal no encontrado en PeerTube")
    })
    @GetMapping("/{id}")
    public ResponseEntity<VMChannel> getChannel(@PathVariable String id) {

        // --- FASE 1: EXTRACCIÓN ---
        Channel ptChannel = channelService.getChannel(id);
        if (ptChannel == null) {
            return ResponseEntity.notFound().build();
        }

        List<Video> ptVideos = videoService.getVideos(id, maxVideos);
        for (Video video : ptVideos) {
            video.setComments(commentService.getComments(video.getId(), maxComments));
            video.setCaptions(captionService.getCaptions(video.getId()));
        }
        ptChannel.setVideos(ptVideos);

        // --- FASE 2: TRANSFORMACIÓN ---
        VMChannel vmChannel = Transformer.transformChannel(ptChannel);

        // --- FASE 3 (SIN CARGA): Devolvemos el resultado por pantalla ---
        return ResponseEntity.ok(vmChannel);
    }




    @Operation(
            summary = "Extraer canal de PeerTube y enviarlo a VideoMiner",
            description = "Extrae los datos de un canal de PeerTube con sus vídeos, " +
                    "captions y comentarios, los transforma al modelo común " +
                    "y los almacena en VideoMiner"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Canal extraído y enviado correctamente a VideoMiner"),
            @ApiResponse(responseCode = "404", description = "Canal no encontrado en PeerTube")
    })
    @PostMapping("/{id}")
    public ResponseEntity<VMChannel> createChannel(@PathVariable String id) {

        // --- FASE 1: EXTRACCIÓN ---
        Channel ptChannel = channelService.getChannel(id);
        if (ptChannel == null) {
            return ResponseEntity.notFound().build();
        }

        List<Video> ptVideos = videoService.getVideos(id, maxVideos);
        for (Video video : ptVideos) {
            video.setComments(commentService.getComments(video.getId(), maxComments));
            video.setCaptions(captionService.getCaptions(video.getId()));
        }
        ptChannel.setVideos(ptVideos);

        // --- FASE 2: TRANSFORMACIÓN ---
        VMChannel vmChannel = Transformer.transformChannel(ptChannel);


        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);
        headers.set("X-API-KEY", apiKey);


        org.springframework.http.HttpEntity<VMChannel> requestEntity = new org.springframework.http.HttpEntity<>(vmChannel, headers);

        ResponseEntity<VMChannel> response = restTemplate.exchange(
                videominerUri,
                org.springframework.http.HttpMethod.POST,
                requestEntity,
                VMChannel.class
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
    }
}