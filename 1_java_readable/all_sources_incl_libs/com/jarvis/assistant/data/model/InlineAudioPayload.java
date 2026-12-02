package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class InlineAudioPayload {

    @InterfaceC1955b("data")
    private final String data;

    @InterfaceC1955b("mimeType")
    private final String mimeType;

    /* JADX WARN: Multi-variable type inference failed */
    public InlineAudioPayload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ InlineAudioPayload copy$default(InlineAudioPayload inlineAudioPayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inlineAudioPayload.mimeType;
        }
        if ((i & 2) != 0) {
            str2 = inlineAudioPayload.data;
        }
        return inlineAudioPayload.copy(str, str2);
    }

    public final String component1() {
        return this.mimeType;
    }

    public final String component2() {
        return this.data;
    }

    public final InlineAudioPayload copy(String str, String str2) {
        return new InlineAudioPayload(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InlineAudioPayload)) {
            return false;
        }
        InlineAudioPayload inlineAudioPayload = (InlineAudioPayload) obj;
        return AbstractC1547i.m3501a(this.mimeType, inlineAudioPayload.mimeType) && AbstractC1547i.m3501a(this.data, inlineAudioPayload.data);
    }

    public final String getData() {
        return this.data;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        String str = this.mimeType;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return AbstractC0087a.m225C("InlineAudioPayload(mimeType=", this.mimeType, ", data=", this.data, ")");
    }

    public InlineAudioPayload(String str, String str2) {
        this.mimeType = str;
        this.data = str2;
    }

    public /* synthetic */ InlineAudioPayload(String str, String str2, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
