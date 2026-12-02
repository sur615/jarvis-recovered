package com.jarvis.assistant.data.model;

import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class ContentPayload {

    @InterfaceC1955b("parts")
    private final List<PartTextPayload> parts;

    public ContentPayload(List<PartTextPayload> list) {
        AbstractC1547i.m3505e("parts", list);
        this.parts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentPayload copy$default(ContentPayload contentPayload, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = contentPayload.parts;
        }
        return contentPayload.copy(list);
    }

    public final List<PartTextPayload> component1() {
        return this.parts;
    }

    public final ContentPayload copy(List<PartTextPayload> list) {
        AbstractC1547i.m3505e("parts", list);
        return new ContentPayload(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ContentPayload) && AbstractC1547i.m3501a(this.parts, ((ContentPayload) obj).parts);
    }

    public final List<PartTextPayload> getParts() {
        return this.parts;
    }

    public int hashCode() {
        return this.parts.hashCode();
    }

    public String toString() {
        return "ContentPayload(parts=" + this.parts + ")";
    }
}
