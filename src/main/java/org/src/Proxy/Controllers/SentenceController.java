package org.src.Proxy.Controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.src.BusinessLogic.Boundaies.SentenceBoundary;
import org.src.BusinessLogic.DataInterfaces.SentenceDataInterface;
import org.src.BusinessLogic.javaObjects.ObjectID;

@RestController
public class SentenceController {
    private SentenceDataInterface sentenceDataInterface;

public SentenceController (SentenceDataInterface sentenceDataInterface)
{
    this.sentenceDataInterface = sentenceDataInterface;
}

    @PostMapping(path = { "/Sentence" },
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)

    public ObjectID store_command(@RequestBody SentenceBoundary msg) {
        return sentenceDataInterface.createNewSentence(msg);

    }

}
