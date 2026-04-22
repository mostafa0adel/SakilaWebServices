package gov.iti.jets.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class FilmRatingConverter implements AttributeConverter<FilmRating, String> {

    @Override
    public String convertToDatabaseColumn(FilmRating attribute) {
        if (attribute == null) {
            return null;
        }

        return switch (attribute) {
            case G -> "G";
            case PG -> "PG";
            case PG_13 -> "PG-13";
            case R -> "R";
            case NC_17 -> "NC-17";
        };
    }

    @Override
    public FilmRating convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        return switch (dbData) {
            case "G" -> FilmRating.G;
            case "PG" -> FilmRating.PG;
            case "PG-13" -> FilmRating.PG_13;
            case "R" -> FilmRating.R;
            case "NC-17" -> FilmRating.NC_17;
            default -> throw new IllegalArgumentException("Unknown film rating: " + dbData);
        };
    }
}
