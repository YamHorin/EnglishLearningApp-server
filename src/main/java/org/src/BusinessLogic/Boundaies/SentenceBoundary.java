package org.src.BusinessLogic.Boundaies;

import org.src.BusinessLogic.Enums.difficult;

public class SentenceBoundary {
    String sentenceHebrew;
    String sentenceEnglish;
    difficult difficult;


    public SentenceBoundary(){}


    @Override
    public String toString() {
        return "\n" +
                "sentenceHebrew='" + sentenceHebrew + '\'' +
                ", sentenceEnglish='" + sentenceEnglish + '\'' +
                ", difficult=" + difficult +
                '}';
    }


}
