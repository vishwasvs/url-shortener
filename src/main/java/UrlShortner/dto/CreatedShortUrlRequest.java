package UrlShortner.dto;

import java.sql.Timestamp;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CreatedShortUrlRequest 
{
    private String longUrl;
    private Timestamp expirationTime;

}
