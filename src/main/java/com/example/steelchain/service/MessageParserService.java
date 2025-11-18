package com.example.steelchain.service;

import com.example.steelchain.model.FieldParseResult;
import com.example.steelchain.model.FieldSpec;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

@Service
public class MessageParserService {

    private static final Pattern DELIMITER = Pattern.compile(",");

    public List<FieldSpec> parseLayoutSpec(String spec) {
        List<FieldSpec> fields = new ArrayList<>();
        if (spec == null || spec.isBlank()) {
            return fields;
        }

        String[] lines = spec.split("\\r?\\n");
        for (String rawLine : lines) {
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] tokens = DELIMITER.split(line);
            if (tokens.length < 2) {
                continue;
            }
            String name = tokens[0].trim();
            String lengthToken = tokens[1].trim();
            try {
                int length = Integer.parseInt(lengthToken);
                if (length <= 0) {
                    continue;
                }
                fields.add(new FieldSpec(name, length));
            } catch (NumberFormatException ignored) {
            }
        }
        return fields;
    }

    public List<FieldParseResult> parseMessage(String spec, String rawData) {
        List<FieldSpec> fields = parseLayoutSpec(spec);
        List<FieldParseResult> results = new ArrayList<>();
        if (fields.isEmpty()) {
            return results;
        }

        String payload = sanitizeRawData(rawData);
        int cursor = 0;
        for (int i = 0; i < fields.size(); i++) {
            FieldSpec field = fields.get(i);
            int end = Math.min(cursor + field.length(), payload.length());
            String value = payload.substring(cursor, end);
            boolean truncated = (end - cursor) < field.length();
            String message = null;
            if (truncated) {
                message = String.format(Locale.getDefault(), "필드 길이 %d에 비해 데이터가 부족합니다.", field.length());
            }
            results.add(new FieldParseResult(i + 1, field, value, truncated, message));
            cursor += field.length();
            if (cursor >= payload.length()) {
                cursor = payload.length();
            }
        }
        return results;
    }

    private String sanitizeRawData(String rawData) {
        if (rawData == null) {
            return "";
        }
        return rawData.replace("\r", "");
    }
}
