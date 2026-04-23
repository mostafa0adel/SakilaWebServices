package gov.iti.jets.dto;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.time.Instant;

public class InstantXmlAdapter extends XmlAdapter<String, Instant> {

    @Override
    public Instant unmarshal(String value) {
        return value == null || value.isBlank() ? null : Instant.parse(value);
    }

    @Override
    public String marshal(Instant value) {
        return value == null ? null : value.toString();
    }
}
