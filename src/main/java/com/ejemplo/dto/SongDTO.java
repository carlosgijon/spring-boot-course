package com.ejemplo.dto;

import lombok.*;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SongDTO {
    private Long id;
    private String title;
    private Integer durationSeconds;
    private String durationFormatted; // "4:17"
    private Long albumId;
    private String albumTitle;
    private String artistName;
    private Set<String> genres;
}
