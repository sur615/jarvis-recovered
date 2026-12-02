package com.jarvis.assistant.data.model;

import java.util.List;
import p088Y1.AbstractC0930j;

/* loaded from: classes.dex */
public final class GeminiConstants {
    public static final String DEFAULT_MODEL = "models/gemini-3.1-flash-live-preview";
    public static final String MODEL_2_0_FLASH = "models/gemini-3.1-flash-live-preview";
    public static final String MODEL_2_0_FLASH_REALTIME = "models/gemini-3.1-flash-live-preview";
    public static final String MODEL_3_1_FLASH = "models/gemini-3.1-flash-live-preview";
    public static final String RELEASE_API_KEY = "";
    public static final long SESSION_RENEWAL_MS = 540000;
    public static final String WS_BASE_URL = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent";
    public static final GeminiConstants INSTANCE = new GeminiConstants();
    public static final String MODEL_3_8_LIVE = "models/gemini-3.8-live";
    public static final String MODEL_3_1_FLASH_AGENT = "models/gemini-3.1-flash-agent";
    private static final List<String> SUPPORTED_MODELS = AbstractC0930j.m1931g0("models/gemini-3.1-flash-live-preview", MODEL_3_8_LIVE, MODEL_3_1_FLASH_AGENT);
    public static final String DEFAULT_LANGUAGE = "Auto";
    private static final List<String> SUPPORTED_LANGUAGES = AbstractC0930j.m1931g0(DEFAULT_LANGUAGE, "English", "Hindi", "Hinglish", "Telugu", "Tamil", "Kannada", "Malayalam", "Bengali", "Marathi", "Gujarati", "Bhojpuri", "Punjabi", "Odia", "Urdu");
    public static final String DEFAULT_VOICE = "Puck";
    private static final List<String> SUPPORTED_VOICES = AbstractC0930j.m1931g0("Aoede", "Charon", "Kore", "Fenrir", DEFAULT_VOICE, "Leda", "Orus", "Zephyr");
    public static final String PERSONALITY_ASSISTANT = "Jarvis Pro";
    public static final String PERSONALITY_GIRLFRIEND = "Girlfriend Mode";
    public static final String PERSONALITY_BOYFRIEND = "Boyfriend Mode";
    public static final String PERSONALITY_TECHGPT_X = "jarvisxali Mode";
    public static final String PERSONALITY_COMPANION = "Companion Mode";
    public static final String PERSONALITY_FOCUS = "Focus Mode";
    public static final String PERSONALITY_PROFESSIONAL = "Professional Mode";
    private static final List<String> SUPPORTED_PERSONALITIES = AbstractC0930j.m1931g0(PERSONALITY_ASSISTANT, PERSONALITY_GIRLFRIEND, PERSONALITY_BOYFRIEND, PERSONALITY_TECHGPT_X, PERSONALITY_COMPANION, PERSONALITY_FOCUS, PERSONALITY_PROFESSIONAL);

    private GeminiConstants() {
    }

    public final List<String> getSUPPORTED_LANGUAGES() {
        return SUPPORTED_LANGUAGES;
    }

    public final List<String> getSUPPORTED_MODELS() {
        return SUPPORTED_MODELS;
    }

    public final List<String> getSUPPORTED_PERSONALITIES() {
        return SUPPORTED_PERSONALITIES;
    }

    public final List<String> getSUPPORTED_VOICES() {
        return SUPPORTED_VOICES;
    }
}
