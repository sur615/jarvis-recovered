package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class ModelPartPayload {

    @InterfaceC1955b("inlineData")
    private final InlineAudioPayload inlineData;

    @InterfaceC1955b("text")
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelPartPayload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ModelPartPayload copy$default(ModelPartPayload modelPartPayload, String str, InlineAudioPayload inlineAudioPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelPartPayload.text;
        }
        if ((i & 2) != 0) {
            inlineAudioPayload = modelPartPayload.inlineData;
        }
        return modelPartPayload.copy(str, inlineAudioPayload);
    }

    public final String component1() {
        return this.text;
    }

    public final InlineAudioPayload component2() {
        return this.inlineData;
    }

    public final ModelPartPayload copy(String str, InlineAudioPayload inlineAudioPayload) {
        return new ModelPartPayload(str, inlineAudioPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelPartPayload)) {
            return false;
        }
        ModelPartPayload modelPartPayload = (ModelPartPayload) obj;
        return AbstractC1547i.m3501a(this.text, modelPartPayload.text) && AbstractC1547i.m3501a(this.inlineData, modelPartPayload.inlineData);
    }

    public final InlineAudioPayload getInlineData() {
        return this.inlineData;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        InlineAudioPayload inlineAudioPayload = this.inlineData;
        return hashCode + (inlineAudioPayload != null ? inlineAudioPayload.hashCode() : 0);
    }

    public String toString() {
        return "ModelPartPayload(text=" + this.text + ", inlineData=" + this.inlineData + ")";
    }

    public ModelPartPayload(String str, InlineAudioPayload inlineAudioPayload) {
        this.text = str;
        this.inlineData = inlineAudioPayload;
    }

    public /* synthetic */ ModelPartPayload(String str, InlineAudioPayload inlineAudioPayload, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : inlineAudioPayload);
    }
}
