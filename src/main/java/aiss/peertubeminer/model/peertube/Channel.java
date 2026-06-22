
package aiss.peertubeminer.model.peertube;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "url",
        "name",
        "host",
        "avatars",
        "id",
        "followingCount",
        "followersCount",
        "createdAt",
        "banners",
        "displayName",
        "description",
        "support",
        "isLocal",
        "updatedAt",
        "ownerAccount"
})
@Generated("jsonschema2pojo")
public class Channel {

    @JsonProperty("url")
    private String url;
    @JsonProperty("name")
    private String name;
    @JsonProperty("host")
    private String host;
    @JsonProperty("pictures")
    private List<Object> pictures;
    @JsonProperty("id")
    private Integer id;
    @JsonProperty("followingCount")
    private Integer followingCount;
    @JsonProperty("followersCount")
    private Integer followersCount;
    @JsonProperty("createdAt")
    private String createdAt;
    @JsonProperty("banners")
    private List<Object> banners;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("description")
    private Object description;
    @JsonProperty("support")
    private Object support;
    @JsonProperty("isLocal")
    private Boolean isLocal;
    @JsonProperty("updatedAt")
    private String updatedAt;
    @JsonProperty("ownerAccount")
    private User user;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    private List<Video> videos;
    public List<Video> getVideos() { return videos; }
    public void setVideos(List<Video> videos) { this.videos = videos; }

    @JsonProperty("url")
    public String getUrl() {
        return url;
    }

    @JsonProperty("url")
    public void setUrl(String url) {
        this.url = url;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("host")
    public String getHost() {
        return host;
    }

    @JsonProperty("host")
    public void setHost(String host) {
        this.host = host;
    }

    @JsonProperty("avatars")
    public List<Object> getPictures() {
        return pictures;
    }

    @JsonProperty("avatars")
    public void setPictures(List<Object> pictures) {
        this.pictures = pictures;
    }

    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    @JsonProperty("id")
    public void setId(Integer id) {
        this.id = id;
    }

    @JsonProperty("followingCount")
    public Integer getFollowingCount() {
        return followingCount;
    }

    @JsonProperty("followingCount")
    public void setFollowingCount(Integer followingCount) {
        this.followingCount = followingCount;
    }

    @JsonProperty("followersCount")
    public Integer getFollowersCount() {
        return followersCount;
    }

    @JsonProperty("followersCount")
    public void setFollowersCount(Integer followersCount) {
        this.followersCount = followersCount;
    }

    @JsonProperty("createdAt")
    public String getCreatedAt() {
        return createdAt;
    }

    @JsonProperty("createdAt")
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @JsonProperty("banners")
    public List<Object> getBanners() {
        return banners;
    }

    @JsonProperty("banners")
    public void setBanners(List<Object> banners) {
        this.banners = banners;
    }

    @JsonProperty("displayName")
    public String getDisplayName() {
        return displayName;
    }

    @JsonProperty("displayName")
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @JsonProperty("description")
    public Object getDescription() {
        return description;
    }

    @JsonProperty("description")
    public void setDescription(Object description) {
        this.description = description;
    }

    @JsonProperty("support")
    public Object getSupport() {
        return support;
    }

    @JsonProperty("support")
    public void setSupport(Object support) {
        this.support = support;
    }

    @JsonProperty("isLocal")
    public Boolean getIsLocal() {
        return isLocal;
    }

    @JsonProperty("isLocal")
    public void setIsLocal(Boolean isLocal) {
        this.isLocal = isLocal;
    }

    @JsonProperty("updatedAt")
    public String getUpdatedAt() {
        return updatedAt;
    }

    @JsonProperty("updatedAt")
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @JsonProperty("ownerAccount")
    public User getOwnerAccount() {
        return user;
    }

    @JsonProperty("ownerAccount")
    public void setOwnerAccount(User user) {
        this.user = user;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

}
