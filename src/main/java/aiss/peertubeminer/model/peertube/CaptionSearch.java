package aiss.peertubeminer.model.peertube;

import java.util.List;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({
        "data"
})
@Generated("jsonschema2pojo")
public class CaptionSearch {

    @JsonProperty("data")
    private List<Caption> data;

    public List<Caption> getData() { return data; }
    public void setData(List<Caption> data) { this.data = data; }
}