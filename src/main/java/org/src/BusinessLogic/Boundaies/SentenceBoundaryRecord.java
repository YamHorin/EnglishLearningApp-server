package org.src.BusinessLogic.Boundaies;

import org.src.BusinessLogic.Enums.difficult;

public record SentenceBoundaryRecord(
    String sentenceHebrew,
    String sentenceEnglish,
    difficult difficult
)
{ }
