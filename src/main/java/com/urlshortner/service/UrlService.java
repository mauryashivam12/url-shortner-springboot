package com.urlshortner.service;

import com.urlshortner.dto.ShortenRequest;
import com.urlshortner.dto.ShortenResponse;
import com.urlshortner.entity.UrlMapping;
import com.urlshortner.exception.UrlNotFoundException;
import com.urlshortner.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
@RequiredArgsConstructor
@Service
public class UrlService {

    //M-1--> method for code generation of 6 digit
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int code_length=6;
    private String generateRandomCode(){
        Random random = new Random();
        StringBuilder sb= new StringBuilder(code_length);
        for(int i=0;i<code_length;i++) {
            sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }
   //M-2--> method for checking whether generated code is unique or not + It will keep generating code until unique code is formed
   // --> Will check from the db (shortCode)

    private final UrlRepository urlRepository;
    private String generateUniqueCode(){
        String code;
        do{
            // generating a random code without till while conditions become false .
            code=generateRandomCode();
        } while(urlRepository.existsByShortCode(code));

        return code;

    }


    // Method-3---> To get all object of entity class(UrlMapping) & converting it to ShoretnReponse object & returning list of ShortenResponse object
  /* getAllUrls()
    → asks repository for all records    [UrlMapping1, UrlMapping2, UrlMapping3]
    → for EACH record calls toResponse()
            toResponse(UrlMapping1) → ShortenResponse1
            toResponse(UrlMapping2) → ShortenResponse2
            toResponse(UrlMapping3) → ShortenResponse3
    → returns [ShortenResponse1, ShortenResponse2, ShortenResponse3]*/
    public List<ShortenResponse> getAllUrls() {
        return urlRepository.findAll()
                .stream()
                .map(this::convertToShortenResponse) //
                // here convertToshortenResponse is a method that actually does the conversion
                .collect(Collectors.toList());
    }

    // M-4 --> Method that actually converts the obejct


    @Value("${app.base-url}")
    private String baseUrl;
    private ShortenResponse convertToShortenResponse(UrlMapping mapping){
        return ShortenResponse.builder()
                .shortCode(mapping.getShortCode())
                .shortUrl(baseUrl + "/" + mapping.getShortCode())
                .originalUrl(mapping.getOriginalUrl())
                .createdAt(mapping.getCreatedAt())
                .build();

    }

    //M- 5 --> Getting all info about url using shortcode
    public ShortenResponse getStats(String shortCode){
        UrlMapping mapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(()-> new UrlNotFoundException( ("No URL found for short code: " + shortCode)));
                return convertToShortenResponse(mapping);
    }

    //M- 6 to delete any exisitng URL in db
    public void deleteUrl(String shortCode){
        UrlMapping mapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(()-> new UrlNotFoundException("No URL found for short code: " + shortCode));
        urlRepository.delete(mapping);
    }
    //M-7 Saving URL into db if it does not exist and getting the original URL (ie. converting shorcode into url)
    public String resolveUrl(String shortCode){
        UrlMapping mapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(()-> new UrlNotFoundException("No URL found for short code: " + shortCode));


        urlRepository.save(mapping);
        return mapping.getOriginalUrl();
    }

    //M-8 --> To create a custom code demanded by user

   public ShortenResponse createShortUrl(ShortenRequest request){
        String shortCode;
        if(request.getCustomCode() != null && ! request.getCustomCode().isBlank()){
            if (urlRepository.existsByShortCode(request.getCustomCode())){
                throw new IllegalArgumentException(
                        "Custom code '" + request.getCustomCode() + "' is already taken"
                );
            }
            shortCode = request.getCustomCode();
        }
        else{
            shortCode=generateUniqueCode();
        }
       UrlMapping mapping = UrlMapping.builder()
               .shortCode(shortCode)
               .originalUrl(request.getOriginalUrl())
               .createdAt(LocalDateTime.now())
               .build();

       urlRepository.save(mapping);
       return convertToShortenResponse(mapping);

   }





}
