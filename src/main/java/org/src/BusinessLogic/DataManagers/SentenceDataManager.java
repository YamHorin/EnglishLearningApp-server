package org.src.BusinessLogic.DataManagers;

import org.springframework.stereotype.Service;
import org.src.BusinessLogic.Boundaies.SentenceBoundary;
import org.src.BusinessLogic.Boundaies.SentenceBoundaryRecord;
import org.src.BusinessLogic.DataInterfaces.SentenceDataInterface;
import org.src.BusinessLogic.javaObjects.ObjectID;
import org.src.DataAccess.ConverterEnumToStr;
import org.src.DataAccess.Dao.Sentence_dao;

@Service


public class SentenceDataManager implements SentenceDataInterface {
private Sentence_dao dao;
private ConverterEnumToStr convertion;


    @Override
    public ObjectID createNewSentence(SentenceBoundary sentenceBoundary) {
        ObjectID objectID = new ObjectID();
        return objectID;

    }
//TODO finish the function
    @Override
    public ObjectID createNewSentence(SentenceBoundaryRecord sentenceBoundary) {
        return null;
    }
}
