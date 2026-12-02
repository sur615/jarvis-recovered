package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class RealtimeAudioInput {

    @InterfaceC1955b("audio")
    private final RealtimeAudioPayload audio;

    @InterfaceC1955b("audioStreamEnd")
    private final Boolean audioStreamEnd;

    /* JADX WARN: Multi-variable type inference failed */
    public RealtimeAudioInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RealtimeAudioInput copy$default(RealtimeAudioInput realtimeAudioInput, RealtimeAudioPayload realtimeAudioPayload, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            realtimeAudioPayload = realtimeAudioInput.audio;
        }
        if ((i & 2) != 0) {
            bool = realtimeAudioInput.audioStreamEnd;
        }
        return realtimeAudioInput.copy(realtimeAudioPayload, bool);
    }

    public final RealtimeAudioPayload component1() {
        return this.audio;
    }

    public final Boolean component2() {
        return this.audioStreamEnd;
    }

    public final RealtimeAudioInput copy(RealtimeAudioPayload realtimeAudioPayload, Boolean bool) {
        return new RealtimeAudioInput(realtimeAudioPayload, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealtimeAudioInput)) {
            return false;
        }
        RealtimeAudioInput realtimeAudioInput = (RealtimeAudioInput) obj;
        return AbstractC1547i.m3501a(this.audio, realtimeAudioInput.audio) && AbstractC1547i.m3501a(this.audioStreamEnd, realtimeAudioInput.audioStreamEnd);
    }

    public final RealtimeAudioPayload getAudio() {
        return this.audio;
    }

    public final Boolean getAudioStreamEnd() {
        return this.audioStreamEnd;
    }

    public int hashCode() {
        RealtimeAudioPayload realtimeAudioPayload = this.audio;
        int hashCode = (realtimeAudioPayload == null ? 0 : realtimeAudioPayload.hashCode()) * 31;
        Boolean bool = this.audioStreamEnd;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "RealtimeAudioInput(audio=" + this.audio + ", audioStreamEnd=" + this.audioStreamEnd + ")";
    }

    public RealtimeAudioInput(RealtimeAudioPayload realtimeAudioPayload, Boolean bool) {
        this.audio = realtimeAudioPayload;
        this.audioStreamEnd = bool;
    }

    public /* synthetic */ RealtimeAudioInput(RealtimeAudioPayload realtimeAudioPayload, Boolean bool, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : realtimeAudioPayload, (i & 2) != 0 ? null : bool);
    }
}
