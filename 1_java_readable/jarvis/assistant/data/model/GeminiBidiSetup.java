package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class GeminiBidiSetup {

    @InterfaceC1955b("setup")
    private final SetupPayload setup;

    public GeminiBidiSetup(SetupPayload setupPayload) {
        AbstractC1547i.m3505e("setup", setupPayload);
        this.setup = setupPayload;
    }

    public static /* synthetic */ GeminiBidiSetup copy$default(GeminiBidiSetup geminiBidiSetup, SetupPayload setupPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            setupPayload = geminiBidiSetup.setup;
        }
        return geminiBidiSetup.copy(setupPayload);
    }

    public final SetupPayload component1() {
        return this.setup;
    }

    public final GeminiBidiSetup copy(SetupPayload setupPayload) {
        AbstractC1547i.m3505e("setup", setupPayload);
        return new GeminiBidiSetup(setupPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GeminiBidiSetup) && AbstractC1547i.m3501a(this.setup, ((GeminiBidiSetup) obj).setup);
    }

    public final SetupPayload getSetup() {
        return this.setup;
    }

    public int hashCode() {
        return this.setup.hashCode();
    }

    public String toString() {
        return "GeminiBidiSetup(setup=" + this.setup + ")";
    }
}
