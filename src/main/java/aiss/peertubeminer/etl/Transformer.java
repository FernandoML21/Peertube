package aiss.peertubeminer.etl;

import aiss.peertubeminer.model.peertube.*;
import aiss.peertubeminer.model.videominer.*;

import java.util.ArrayList;
import java.util.List;

public class Transformer {

    // --- 1. Transformar Canal ---
    public static VMChannel transformChannel(Channel ptChannel) {
        if (ptChannel == null) return null;

        VMChannel vmChannel = new VMChannel();
        // Convertimos el ID de Integer a String[cite: 23]
        vmChannel.setId(ptChannel.getId() != null ? String.valueOf(ptChannel.getId()) : null);
        vmChannel.setName(ptChannel.getName());

        // La descripción de PeerTube viene como Object[cite: 23], la pasamos a String
        vmChannel.setDescription(ptChannel.getDescription() != null ? ptChannel.getDescription().toString() : "");
        vmChannel.setCreatedTime(ptChannel.getCreatedAt());

        // Transformamos la lista de vídeos
        List<VMVideo> vmVideos = new ArrayList<>();
        if (ptChannel.getVideos() != null) {
            for (Video video : ptChannel.getVideos()) {
                vmVideos.add(transformVideo(video));
            }
        }
        vmChannel.setVideos(vmVideos);

        return vmChannel;
    }
    // --- Transformar Thumbnails de PeerTube ---
    public static List<VMThumbnail> transformThumbnails(Video ptVideo) {
        List<VMThumbnail> thumbnails = new ArrayList<>();

        if (ptVideo.getThumbnailPath() != null) {
            VMThumbnail thumbnail = new VMThumbnail();
            thumbnail.setUrl("https://peertube.tv" + ptVideo.getThumbnailPath());
            thumbnail.setSizeType("thumbnail");
            thumbnails.add(thumbnail);
        }

        if (ptVideo.getPreviewPath() != null) {
            VMThumbnail preview = new VMThumbnail();
            preview.setUrl("https://peertube.tv" + ptVideo.getPreviewPath());
            preview.setSizeType("preview");
            thumbnails.add(preview);
        }

        return thumbnails;
    }
    // --- 2. Transformar Vídeo ---
    public static VMVideo transformVideo(Video ptVideo) {
        if (ptVideo == null) return null;

        VMVideo vmVideo = new VMVideo();
        // El ID del video ya viene como String[cite: 15]
        vmVideo.setId(ptVideo.getId());
        vmVideo.setName(ptVideo.getName());
        vmVideo.setDescription(ptVideo.getDescription());
        vmVideo.setThumbnails(transformThumbnails(ptVideo));
        // Mapeamos publishedAt a nuestro releaseTime[cite: 15]
        vmVideo.setReleaseTime(ptVideo.getPublishedAt());

        // Transformamos el autor (User)[cite: 15]
        vmVideo.setAuthor(transformUser(ptVideo.getAccount()));

        // Transformamos los comentarios
        List<VMComment> vmComments = new ArrayList<>();
        if (ptVideo.getComments() != null) {
            for (Comment comment : ptVideo.getComments()) {
                vmComments.add(transformComment(comment));
            }
        }
        vmVideo.setComments(vmComments);

        // Transformamos los subtítulos
        List<VMCaption> vmCaptions = new ArrayList<>();
        if (ptVideo.getCaptions() != null) {
            for (Caption caption : ptVideo.getCaptions()) {
                vmCaptions.add(transformCaption(caption));
            }
        }
        vmVideo.setCaptions(vmCaptions);

        return vmVideo;

    }


    // --- 3. Transformar Usuario (Autor) ---
    public static VMUser transformUser(User ptUser) {
        if (ptUser == null) return null;

        VMUser vmUser = new VMUser();
        // Convertimos el ID de Integer a String[cite: 19]
        vmUser.setId(null);

        vmUser.setName(ptUser.getName());

        // El link del usuario es su URL[cite: 19]
        vmUser.setUser_link(ptUser.getUrl());

        // Extraemos la URL de la primera foto de perfil de la lista Pictures[cite: 18, 19]
        if (ptUser.getPictures() != null && !ptUser.getPictures().isEmpty()) {
            vmUser.setPicture_link(ptUser.getPictures().get(0).getFileUrl());
        }

        return vmUser;
    }

    // --- 4. Transformar Comentario ---
    public static VMComment transformComment(Comment ptComment) {
        if (ptComment == null) return null;

        VMComment vmComment = new VMComment();
        // Convertimos el ID de Integer a String[cite: 14]
        vmComment.setId(ptComment.getId() != null ? String.valueOf(ptComment.getId()) : null);
        vmComment.setText(ptComment.getText());

        // Mapeamos createdAt a nuestro createdOn[cite: 14]
        vmComment.setCreatedOn(ptComment.getCreatedAt());

        return vmComment;
    }

    // --- 5. Transformar Subtítulo ---
    public static VMCaption transformCaption(Caption ptCaption) {
        if (ptCaption == null) return null;

        VMCaption vmCaption = new VMCaption();
        // Usaremos el captionPath como ID único para nuestro UML[cite: 20]
        vmCaption.setId(ptCaption.getCaptionPath());

        if (ptCaption.getLanguage() != null) {
            // Mapeamos el id del idioma a "language" y el label a "name"[cite: 17, 20]
            vmCaption.setLanguage(ptCaption.getLanguage().getId());
            vmCaption.setName(ptCaption.getLanguage().getLabel());
        }

        return vmCaption;
    }
}
