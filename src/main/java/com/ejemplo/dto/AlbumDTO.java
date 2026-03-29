package com.ejemplo.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlbumDTO {
    private Long id;
    private String title;
    private Integer releaseYear;
    private Long artistId;
    private String artistName;
}
