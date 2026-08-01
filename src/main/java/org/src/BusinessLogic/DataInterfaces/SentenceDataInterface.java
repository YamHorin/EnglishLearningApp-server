package org.src.BusinessLogic.DataInterfaces;

import org.src.BusinessLogic.Boundaies.SentenceBoundary;
import org.src.BusinessLogic.Boundaies.SentenceBoundaryRecord;
import org.src.BusinessLogic.javaObjects.ObjectID;

public interface SentenceDataInterface {

    ObjectID createNewSentence(SentenceBoundary sentenceBoundary);
    ObjectID createNewSentence(SentenceBoundaryRecord sentenceBoundary);

}
