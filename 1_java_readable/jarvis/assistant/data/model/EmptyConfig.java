package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* loaded from: classes.dex */
public final class EmptyConfig {
    private final String unused;

    /* JADX WARN: Multi-variable type inference failed */
    public EmptyConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EmptyConfig copy$default(EmptyConfig emptyConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emptyConfig.unused;
        }
        return emptyConfig.copy(str);
    }

    public final String component1() {
        return this.unused;
    }

    public final EmptyConfig copy(String str) {
        return new EmptyConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EmptyConfig) && AbstractC1547i.m3501a(this.unused, ((EmptyConfig) obj).unused);
    }

    public final String getUnused() {
        return this.unused;
    }

    public int hashCode() {
        String str = this.unused;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC0087a.m241n("EmptyConfig(unused=", this.unused, ")");
    }

    public EmptyConfig(String str) {
        this.unused = str;
    }

    public /* synthetic */ EmptyConfig(String str, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : str);
    }
}
