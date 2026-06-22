package aiss.peertubeminer.model.peertube;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import javax.annotation.processing.Generated;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({"thumbnailPath", "previewPath"})
@Generated("jsonschema2pojo")
public class Thumbnail {

    @JsonProperty("thumbnailPath")
    private String thumbnailPath;

    @JsonProperty("previewPath")
    private String previewPath;

    public String getThumbnailPath() { return thumbnailPath; }
    public void setThumbnailPath(String thumbnailPath) { this.thumbnailPath = thumbnailPath; }
    public String getPreviewPath() { return previewPath; }
    public void setPreviewPath(String previewPath) { this.previewPath = previewPath; }
}