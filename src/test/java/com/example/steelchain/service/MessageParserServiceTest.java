package com.example.steelchain.service;

import com.example.steelchain.model.FieldParseResult;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MessageParserServiceTest {

    private final MessageParserService service = new MessageParserService();

    @Test
    void parseLayoutSpecIgnoresInvalidLines() {
        String spec = "필드A, 10\n# comment\n잘못된라인\n필드B, 5";
        assertEquals(2, service.parseLayoutSpec(spec).size());
    }

    @Test
    void parseMessageHandlesShortPayloads() {
        String spec = "필드A, 4\n필드B, 4";
        List<FieldParseResult> results = service.parseMessage(spec, "1234");
        assertEquals(2, results.size());
        assertTrue(results.get(1).isTruncated());
    }
}
