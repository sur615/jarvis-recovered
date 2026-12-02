package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class GeminiBidiServerResponse {

    @InterfaceC1955b("serverContent")
    private final ServerContentPayload serverContent;

    /* JADX WARN: Multi-variable type inference failed */
    public GeminiBidiServerResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GeminiBidiServerResponse copy$default(GeminiBidiServerResponse geminiBidiServerResponse, ServerContentPayload serverContentPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            serverContentPayload = geminiBidiServerResponse.serverContent;
        }
        return geminiBidiServerResponse.copy(serverContentPayload);
    }

    public final ServerContentPayload component1() {
        return this.serverContent;
    }

    public final GeminiBidiServerResponse copy(ServerContentPayload serverContentPayload) {
        return new GeminiBidiServerResponse(serverContentPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GeminiBidiServerResponse) && AbstractC1547i.m3501a(this.serverContent, ((GeminiBidiServerResponse) obj).serverContent);
    }

    public final ServerContentPayload getServerContent() {
        return this.serverContent;
    }

    public int hashCode() {
        ServerContentPayload serverContentPayload = this.serverContent;
        if (serverContentPayload == null) {
            return 0;
        }
        return serverContentPayload.hashCode();
    }

    public String toString() {
        return "GeminiBidiServerResponse(serverContent=" + this.serverContent + ")";
    }

    public GeminiBidiServerResponse(ServerContentPayload serverContentPayload) {
        this.serverContent = serverContentPayload;
    }

    public /* synthetic */ GeminiBidiServerResponse(ServerContentPayload serverContentPayload, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : serverContentPayload);
    }
}
