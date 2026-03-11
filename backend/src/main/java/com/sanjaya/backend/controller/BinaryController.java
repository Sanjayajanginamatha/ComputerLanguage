package com.sanjaya.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class BinaryController {

    // ── Number ──────────────────────────────────────────────
    @PostMapping("/convert/number")
    public Map<String, String> convertNumber(@RequestBody Map<String, String> body) {
        Map<String, String> result = new HashMap<>();
        try {
            int n = Integer.parseInt(body.get("value"));
            result.put("given", String.valueOf(n));
            result.put("binary", String.format("%8s",
                    Integer.toBinaryString(n)).replace(' ', '0'));
            result.put("success", "true");
        } catch (Exception e) {
            result.put("success", "false");
            result.put("error", e.getMessage());
        }
        return result;
    }

    // ── Text ─────────────────────────────────────────────────
    @PostMapping("/convert/text")
    public Map<String, Object> convertText(@RequestBody Map<String, String> body) {
        Map<String, Object> result = new HashMap<>();
        String text = body.get("value");
        List<Map<String, String>> chars = new ArrayList<>();
        StringBuilder fullBinary = new StringBuilder();

        for (char ch : text.toCharArray()) {
            Map<String, String> charData = new HashMap<>();
            String binary = String.format("%8s",
                    Integer.toBinaryString(ch)).replace(' ', '0');
            charData.put("char", String.valueOf(ch));
            charData.put("ascii", String.valueOf((int) ch));
            charData.put("binary", binary);
            chars.add(charData);
            fullBinary.append(binary).append(" ");
        }

        result.put("given", text);
        result.put("fullBinary", fullBinary.toString().trim());
        result.put("characters", chars);
        result.put("success", "true");
        return result;
    }

    // ── Audio ─────────────────────────────────────────────────
    @PostMapping("/convert/audio")
    public Map<String, Object> convertAudio(@RequestParam("file") MultipartFile file) {
        return processMediaFile(file);
    }

    // ── Video ─────────────────────────────────────────────────
    @PostMapping("/convert/video")
    public Map<String, Object> convertVideo(@RequestParam("file") MultipartFile file) {
        return processMediaFile(file);
    }

    // ── Shared media helper ───────────────────────────────────
    private Map<String, Object> processMediaFile(MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        try {
            byte[] bytes = file.getBytes();
            int sampleSize = Math.min(32, bytes.length);
            List<Map<String, String>> sample = new ArrayList<>();

            for (int i = 0; i < sampleSize; i++) {
                Map<String, String> byteData = new HashMap<>();
                int unsigned = bytes[i] & 0xFF;
                byteData.put("index", String.valueOf(i));
                byteData.put("decimal", String.valueOf(unsigned));
                byteData.put("binary", String.format("%8s",
                        Integer.toBinaryString(unsigned)).replace(' ', '0'));
                sample.add(byteData);
            }

            result.put("success", "true");
            result.put("filename", file.getOriginalFilename());
            result.put("totalBytes", bytes.length);
            result.put("totalBits", (long) bytes.length * 8);
            result.put("sample", sample);
        } catch (Exception e) {
            result.put("success", "false");
            result.put("error", e.getMessage());
        }
        return result;
    }
}