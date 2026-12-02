package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class PartTextPayload {

    @InterfaceC1955b("text")
    private final String text;

    public PartTextPayload(String str) {
        AbstractC1547i.m3505e("text", str);
        this.text = str;
    }

    public static /* synthetic */ PartTextPayload copy$default(PartTextPayload partTextPayload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partTextPayload.text;
        }
        return partTextPayload.copy(str);
    }

    public final String component1() {
        return this.text;
    }

    public final PartTextPayload copy(String str) {
        AbstractC1547i.m3505e("text", str);
        return new PartTextPayload(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PartTextPayload) && AbstractC1547i.m3501a(this.text, ((PartTextPayload) obj).text);
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode();
    }

    public String toString() {
        return AbstractC0087a.m241n("PartTextPayload(text=", this.text, ")");
    }
}
