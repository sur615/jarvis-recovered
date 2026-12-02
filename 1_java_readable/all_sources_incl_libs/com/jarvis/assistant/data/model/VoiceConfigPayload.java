package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class VoiceConfigPayload {

    @InterfaceC1955b("prebuiltVoiceConfig")
    private final PrebuiltVoiceConfigPayload prebuiltVoiceConfig;

    public VoiceConfigPayload(PrebuiltVoiceConfigPayload prebuiltVoiceConfigPayload) {
        AbstractC1547i.m3505e("prebuiltVoiceConfig", prebuiltVoiceConfigPayload);
        this.prebuiltVoiceConfig = prebuiltVoiceConfigPayload;
    }

    public static /* synthetic */ VoiceConfigPayload copy$default(VoiceConfigPayload voiceConfigPayload, PrebuiltVoiceConfigPayload prebuiltVoiceConfigPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            prebuiltVoiceConfigPayload = voiceConfigPayload.prebuiltVoiceConfig;
        }
        return voiceConfigPayload.copy(prebuiltVoiceConfigPayload);
    }

    public final PrebuiltVoiceConfigPayload component1() {
        return this.prebuiltVoiceConfig;
    }

    public final VoiceConfigPayload copy(PrebuiltVoiceConfigPayload prebuiltVoiceConfigPayload) {
        AbstractC1547i.m3505e("prebuiltVoiceConfig", prebuiltVoiceConfigPayload);
        return new VoiceConfigPayload(prebuiltVoiceConfigPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VoiceConfigPayload) && AbstractC1547i.m3501a(this.prebuiltVoiceConfig, ((VoiceConfigPayload) obj).prebuiltVoiceConfig);
    }

    public final PrebuiltVoiceConfigPayload getPrebuiltVoiceConfig() {
        return this.prebuiltVoiceConfig;
    }

    public int hashCode() {
        return this.prebuiltVoiceConfig.hashCode();
    }

    public String toString() {
        return "VoiceConfigPayload(prebuiltVoiceConfig=" + this.prebuiltVoiceConfig + ")";
    }
}
