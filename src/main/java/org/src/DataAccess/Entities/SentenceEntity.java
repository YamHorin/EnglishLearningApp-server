package org.src.DataAccess.Entities;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.src.BusinessLogic.Enums.difficult;
import org.src.DataAccess.ConverterEnumToStr;

@Entity(name = "SENTENCE_TBL")
public class SentenceEntity {
    @Id
    private Long id;
    private String sentenceHebrew;
    private String sentenceEnglish;
    @Convert(converter = ConverterEnumToStr.class)
    private difficult difficult;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getSentenceHebrew() {
        return sentenceHebrew;
    }

    public String getSentenceEnglish() {
        return sentenceEnglish;
    }

    public difficult getdifficult() {
        return difficult;
    }

    public void setSentenceEnglish(String sentenceEnglish) {
        this.sentenceEnglish = sentenceEnglish;
    }

    public void setSentenceHebrew(String sentenceHebrew) {
        this.sentenceHebrew = sentenceHebrew;
    }

    public void setdifficult(difficult difficult) {
        this.difficult = difficult;
    }

    @Override
    public String toString() {
        return "\n" +
                "difficult=" + difficult +
                ", id=" + id +
                ", sentenceHebrew='" + sentenceHebrew + '\'' +
                ", sentenceEnglish='" + sentenceEnglish + '\'' ;
    }
}
