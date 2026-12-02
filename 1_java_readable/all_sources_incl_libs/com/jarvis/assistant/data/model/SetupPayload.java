package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class SetupPayload {

    @InterfaceC1955b("generationConfig")
    private final GenerationConfigPayload generationConfig;

    @InterfaceC1955b("inputAudioTranscription")
    private final EmptyConfig inputAudioTranscription;

    @InterfaceC1955b("model")
    private final String model;

    @InterfaceC1955b("outputAudioTranscription")
    private final EmptyConfig outputAudioTranscription;

    @InterfaceC1955b("systemInstruction")
    private final ContentPayload systemInstruction;

    public SetupPayload(String str, GenerationConfigPayload generationConfigPayload, EmptyConfig emptyConfig, EmptyConfig emptyConfig2, ContentPayload contentPayload) {
        AbstractC1547i.m3505e("model", str);
        AbstractC1547i.m3505e("generationConfig", generationConfigPayload);
        AbstractC1547i.m3505e("inputAudioTranscription", emptyConfig);
        AbstractC1547i.m3505e("outputAudioTranscription", emptyConfig2);
        this.model = str;
        this.generationConfig = generationConfigPayload;
        this.inputAudioTranscription = emptyConfig;
        this.outputAudioTranscription = emptyConfig2;
        this.systemInstruction = contentPayload;
    }

    public static /* synthetic */ SetupPayload copy$default(SetupPayload setupPayload, String str, GenerationConfigPayload generationConfigPayload, EmptyConfig emptyConfig, EmptyConfig emptyConfig2, ContentPayload contentPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            str = setupPayload.model;
        }
        if ((i & 2) != 0) {
            generationConfigPayload = setupPayload.generationConfig;
        }
        GenerationConfigPayload generationConfigPayload2 = generationConfigPayload;
        if ((i & 4) != 0) {
            emptyConfig = setupPayload.inputAudioTranscription;
        }
        EmptyConfig emptyConfig3 = emptyConfig;
        if ((i & 8) != 0) {
            emptyConfig2 = setupPayload.outputAudioTranscription;
        }
        EmptyConfig emptyConfig4 = emptyConfig2;
        if ((i & 16) != 0) {
            contentPayload = setupPayload.systemInstruction;
        }
        return setupPayload.copy(str, generationConfigPayload2, emptyConfig3, emptyConfig4, contentPayload);
    }

    public final String component1() {
        return this.model;
    }

    public final GenerationConfigPayload component2() {
        return this.generationConfig;
    }

    public final EmptyConfig component3() {
        return this.inputAudioTranscription;
    }

    public final EmptyConfig component4() {
        return this.outputAudioTranscription;
    }

    public final ContentPayload component5() {
        return this.systemInstruction;
    }

    public final SetupPayload copy(String str, GenerationConfigPayload generationConfigPayload, EmptyConfig emptyConfig, EmptyConfig emptyConfig2, ContentPayload contentPayload) {
        AbstractC1547i.m3505e("model", str);
        AbstractC1547i.m3505e("generationConfig", generationConfigPayload);
        AbstractC1547i.m3505e("inputAudioTranscription", emptyConfig);
        AbstractC1547i.m3505e("outputAudioTranscription", emptyConfig2);
        return new SetupPayload(str, generationConfigPayload, emptyConfig, emptyConfig2, contentPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetupPayload)) {
            return false;
        }
        SetupPayload setupPayload = (SetupPayload) obj;
        return AbstractC1547i.m3501a(this.model, setupPayload.model) && AbstractC1547i.m3501a(this.generationConfig, setupPayload.generationConfig) && AbstractC1547i.m3501a(this.inputAudioTranscription, setupPayload.inputAudioTranscription) && AbstractC1547i.m3501a(this.outputAudioTranscription, setupPayload.outputAudioTranscription) && AbstractC1547i.m3501a(this.systemInstruction, setupPayload.systemInstruction);
    }

    public final GenerationConfigPayload getGenerationConfig() {
        return this.generationConfig;
    }

    public final EmptyConfig getInputAudioTranscription() {
        return this.inputAudioTranscription;
    }

    public final String getModel() {
        return this.model;
    }

    public final EmptyConfig getOutputAudioTranscription() {
        return this.outputAudioTranscription;
    }

    public final ContentPayload getSystemInstruction() {
        return this.systemInstruction;
    }

    public int hashCode() {
        int hashCode = (this.outputAudioTranscription.hashCode() + ((this.inputAudioTranscription.hashCode() + ((this.generationConfig.hashCode() + (this.model.hashCode() * 31)) * 31)) * 31)) * 31;
        ContentPayload contentPayload = this.systemInstruction;
        return hashCode + (contentPayload == null ? 0 : contentPayload.hashCode());
    }

    public String toString() {
        return "SetupPayload(model=" + this.model + ", generationConfig=" + this.generationConfig + ", inputAudioTranscription=" + this.inputAudioTranscription + ", outputAudioTranscription=" + this.outputAudioTranscription + ", systemInstruction=" + this.systemInstruction + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SetupPayload(String str, GenerationConfigPayload generationConfigPayload, EmptyConfig emptyConfig, EmptyConfig emptyConfig2, ContentPayload contentPayload, int i, AbstractC1543e abstractC1543e) {
        this(str, generationConfigPayload, (i & 4) != 0 ? new EmptyConfig(null, r0, 0 == true ? 1 : 0) : emptyConfig, (i & 8) != 0 ? new EmptyConfig(0 == true ? 1 : 0, r0, 0 == true ? 1 : 0) : emptyConfig2, (i & 16) != 0 ? null : contentPayload);
        int i3 = 1;
    }
}
