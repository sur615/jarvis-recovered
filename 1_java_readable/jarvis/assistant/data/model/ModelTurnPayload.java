package com.jarvis.assistant.data.model;

import java.util.List;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class ModelTurnPayload {

    @InterfaceC1955b("parts")
    private final List<ModelPartPayload> parts;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelTurnPayload() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelTurnPayload copy$default(ModelTurnPayload modelTurnPayload, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modelTurnPayload.parts;
        }
        return modelTurnPayload.copy(list);
    }

    public final List<ModelPartPayload> component1() {
        return this.parts;
    }

    public final ModelTurnPayload copy(List<ModelPartPayload> list) {
        return new ModelTurnPayload(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ModelTurnPayload) && AbstractC1547i.m3501a(this.parts, ((ModelTurnPayload) obj).parts);
    }

    public final List<ModelPartPayload> getParts() {
        return this.parts;
    }

    public int hashCode() {
        List<ModelPartPayload> list = this.parts;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "ModelTurnPayload(parts=" + this.parts + ")";
    }

    public ModelTurnPayload(List<ModelPartPayload> list) {
        this.parts = list;
    }

    public /* synthetic */ ModelTurnPayload(List list, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : list);
    }
}
