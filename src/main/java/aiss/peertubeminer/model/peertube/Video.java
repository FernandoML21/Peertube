package aiss.peertubeminer.model.peertube;

import java.util.List;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonIgnore; // <-- NUEVO IMPORT AQUÍ

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({
        "id",
        "name",
        "description",
        "publishedAt",
        "account","tags"
})
@Generated("jsonschema2pojo")
public class Video {

    @JsonProperty("id") private String id;
    @JsonProperty("uuid") private String uuid;

    @JsonProperty("name") private String name;
    @JsonProperty("description") private String description;
    @JsonProperty("publishedAt") private String publishedAt;
    @JsonProperty("account") private User account;
    @JsonProperty("thumbnailPath") private String thumbnailPath;
    @JsonProperty("previewPath") private String previewPath;


    @JsonIgnore
    private List<Comment> comments;

    @JsonIgnore
    private List<Caption> captions;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPublishedAt() { return publishedAt; }
    public void setPublishedAt(String publishedAt) { this.publishedAt = publishedAt; }
    public User getAccount() { return account; }
    public void setAccount(User account) { this.account = account; }
    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }
    public List<Caption> getCaptions() { return captions; }
    public void setCaptions(List<Caption> captions) { this.captions = captions; }
    public String getThumbnailPath() { return thumbnailPath; }
    public void setThumbnailPath(String thumbnailPath) { this.thumbnailPath = thumbnailPath; }
    public String getPreviewPath() { return previewPath; }
    public void setPreviewPath(String previewPath) { this.previewPath = previewPath; }
}