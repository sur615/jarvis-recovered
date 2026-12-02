package com.jarvis.assistant.data.model;

import java.util.List;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class GenerationConfigPayload {

    @InterfaceC1955b("responseModalities")
    private final List<String> responseModalities;

    @InterfaceC1955b("speechConfig")
    private final SpeechConfigPayload speechConfig;

    public GenerationConfigPayload(List<String> list, SpeechConfigPayload speechConfigPayload) {
        AbstractC1547i.m3505e("responseModalities", list);
        AbstractC1547i.m3505e("speechConfig", speechConfigPayload);
        this.responseModalities = list;
        this.speechConfig = speechConfigPayload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerationConfigPayload copy$default(GenerationConfigPayload generationConfigPayload, List list, SpeechConfigPayload speechConfigPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            list = generationConfigPayload.responseModalities;
        }
        if ((i & 2) != 0) {
            speechConfigPayload = generationConfigPayload.speechConfig;
        }
        return generationConfigPayload.copy(list, speechConfigPayload);
    }

    public final List<String> component1() {
        return this.responseModalities;
    }

    public final SpeechConfigPayload component2() {
        return this.speechConfig;
    }

    public final GenerationConfigPayload copy(List<String> list, SpeechConfigPayload speechConfigPayload) {
        AbstractC1547i.m3505e("responseModalities", list);
        AbstractC1547i.m3505e("speechConfig", speechConfigPayload);
        return new GenerationConfigPayload(list, speechConfigPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenerationConfigPayload)) {
            return false;
        }
        GenerationConfigPayload generationConfigPayload = (GenerationConfigPayload) obj;
        return AbstractC1547i.m3501a(this.responseModalities, generationConfigPayload.responseModalities) && AbstractC1547i.m3501a(this.speechConfig, generationConfigPayload.speechConfig);
    }

    public final List<String> getResponseModalities() {
        return this.responseModalities;
    }

    public final SpeechConfigPayload getSpeechConfig() {
        return this.speechConfig;
    }

    public int hashCode() {
        return this.speechConfig.hashCode() + (this.responseModalities.hashCode() * 31);
    }

    public String toString() {
        return "GenerationConfigPayload(responseModalities=" + this.responseModalities + ", speechConfig=" + this.speechConfig + ")";
    }

    public /* synthetic */ GenerationConfigPayload(List list, SpeechConfigPayload speechConfigPayload, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? AbstractC0979a.m2020C("AUDIO") : list, speechConfigPayload);
    }
}
