package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class SpeechConfigPayload {

    @InterfaceC1955b("voiceConfig")
    private final VoiceConfigPayload voiceConfig;

    public SpeechConfigPayload(VoiceConfigPayload voiceConfigPayload) {
        AbstractC1547i.m3505e("voiceConfig", voiceConfigPayload);
        this.voiceConfig = voiceConfigPayload;
    }

    public static /* synthetic */ SpeechConfigPayload copy$default(SpeechConfigPayload speechConfigPayload, VoiceConfigPayload voiceConfigPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceConfigPayload = speechConfigPayload.voiceConfig;
        }
        return speechConfigPayload.copy(voiceConfigPayload);
    }

    public final VoiceConfigPayload component1() {
        return this.voiceConfig;
    }

    public final SpeechConfigPayload copy(VoiceConfigPayload voiceConfigPayload) {
        AbstractC1547i.m3505e("voiceConfig", voiceConfigPayload);
        return new SpeechConfigPayload(voiceConfigPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SpeechConfigPayload) && AbstractC1547i.m3501a(this.voiceConfig, ((SpeechConfigPayload) obj).voiceConfig);
    }

    public final VoiceConfigPayload getVoiceConfig() {
        return this.voiceConfig;
    }

    public int hashCode() {
        return this.voiceConfig.hashCode();
    }

    public String toString() {
        return "SpeechConfigPayload(voiceConfig=" + this.voiceConfig + ")";
    }
}
