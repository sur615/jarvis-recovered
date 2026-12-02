package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class RealtimeAudioPayload {

    @InterfaceC1955b("data")
    private final String data;

    @InterfaceC1955b("mimeType")
    private final String mimeType;

    public RealtimeAudioPayload(String str, String str2) {
        AbstractC1547i.m3505e("mimeType", str);
        AbstractC1547i.m3505e("data", str2);
        this.mimeType = str;
        this.data = str2;
    }

    public static /* synthetic */ RealtimeAudioPayload copy$default(RealtimeAudioPayload realtimeAudioPayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = realtimeAudioPayload.mimeType;
        }
        if ((i & 2) != 0) {
            str2 = realtimeAudioPayload.data;
        }
        return realtimeAudioPayload.copy(str, str2);
    }

    public final String component1() {
        return this.mimeType;
    }

    public final String component2() {
        return this.data;
    }

    public final RealtimeAudioPayload copy(String str, String str2) {
        AbstractC1547i.m3505e("mimeType", str);
        AbstractC1547i.m3505e("data", str2);
        return new RealtimeAudioPayload(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealtimeAudioPayload)) {
            return false;
        }
        RealtimeAudioPayload realtimeAudioPayload = (RealtimeAudioPayload) obj;
        return AbstractC1547i.m3501a(this.mimeType, realtimeAudioPayload.mimeType) && AbstractC1547i.m3501a(this.data, realtimeAudioPayload.data);
    }

    public final String getData() {
        return this.data;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.mimeType.hashCode() * 31);
    }

    public String toString() {
        return AbstractC0087a.m225C("RealtimeAudioPayload(mimeType=", this.mimeType, ", data=", this.data, ")");
    }

    public /* synthetic */ RealtimeAudioPayload(String str, String str2, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? "audio/pcm;rate=16000" : str, str2);
    }
}
