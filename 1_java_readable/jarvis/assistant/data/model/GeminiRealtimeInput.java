package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class GeminiRealtimeInput {

    @InterfaceC1955b("realtimeInput")
    private final RealtimeAudioInput realtimeInput;

    public GeminiRealtimeInput(RealtimeAudioInput realtimeAudioInput) {
        AbstractC1547i.m3505e("realtimeInput", realtimeAudioInput);
        this.realtimeInput = realtimeAudioInput;
    }

    public static /* synthetic */ GeminiRealtimeInput copy$default(GeminiRealtimeInput geminiRealtimeInput, RealtimeAudioInput realtimeAudioInput, int i, Object obj) {
        if ((i & 1) != 0) {
            realtimeAudioInput = geminiRealtimeInput.realtimeInput;
        }
        return geminiRealtimeInput.copy(realtimeAudioInput);
    }

    public final RealtimeAudioInput component1() {
        return this.realtimeInput;
    }

    public final GeminiRealtimeInput copy(RealtimeAudioInput realtimeAudioInput) {
        AbstractC1547i.m3505e("realtimeInput", realtimeAudioInput);
        return new GeminiRealtimeInput(realtimeAudioInput);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GeminiRealtimeInput) && AbstractC1547i.m3501a(this.realtimeInput, ((GeminiRealtimeInput) obj).realtimeInput);
    }

    public final RealtimeAudioInput getRealtimeInput() {
        return this.realtimeInput;
    }

    public int hashCode() {
        return this.realtimeInput.hashCode();
    }

    public String toString() {
        return "GeminiRealtimeInput(realtimeInput=" + this.realtimeInput + ")";
    }
}
