package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class PrebuiltVoiceConfigPayload {

    @InterfaceC1955b("voiceName")
    private final String voiceName;

    public PrebuiltVoiceConfigPayload(String str) {
        AbstractC1547i.m3505e("voiceName", str);
        this.voiceName = str;
    }

    public static /* synthetic */ PrebuiltVoiceConfigPayload copy$default(PrebuiltVoiceConfigPayload prebuiltVoiceConfigPayload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = prebuiltVoiceConfigPayload.voiceName;
        }
        return prebuiltVoiceConfigPayload.copy(str);
    }

    public final String component1() {
        return this.voiceName;
    }

    public final PrebuiltVoiceConfigPayload copy(String str) {
        AbstractC1547i.m3505e("voiceName", str);
        return new PrebuiltVoiceConfigPayload(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrebuiltVoiceConfigPayload) && AbstractC1547i.m3501a(this.voiceName, ((PrebuiltVoiceConfigPayload) obj).voiceName);
    }

    public final String getVoiceName() {
        return this.voiceName;
    }

    public int hashCode() {
        return this.voiceName.hashCode();
    }

    public String toString() {
        return AbstractC0087a.m241n("PrebuiltVoiceConfigPayload(voiceName=", this.voiceName, ")");
    }
}
