package org.src.DataAccess;

import jakarta.persistence.AttributeConverter;
import org.src.BusinessLogic.Enums.difficult;

public class ConverterEnumToStr implements AttributeConverter<difficult, String> {
    @Override
    public String convertToDatabaseColumn(difficult attribute) {
        return attribute.toString();
    }

    @Override
    public difficult convertToEntityAttribute(String dbData) {
        try {
            return difficult.valueOf(dbData);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
}
