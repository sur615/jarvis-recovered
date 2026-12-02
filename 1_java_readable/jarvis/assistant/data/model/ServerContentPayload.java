package com.jarvis.assistant.data.model;

import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p155q1.InterfaceC1955b;

/* loaded from: classes.dex */
public final class ServerContentPayload {

    @InterfaceC1955b("interrupted")
    private final boolean interrupted;

    @InterfaceC1955b("modelTurn")
    private final ModelTurnPayload modelTurn;

    @InterfaceC1955b("turnComplete")
    private final boolean turnComplete;

    public ServerContentPayload() {
        this(null, false, false, 7, null);
    }

    public static /* synthetic */ ServerContentPayload copy$default(ServerContentPayload serverContentPayload, ModelTurnPayload modelTurnPayload, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            modelTurnPayload = serverContentPayload.modelTurn;
        }
        if ((i & 2) != 0) {
            z2 = serverContentPayload.turnComplete;
        }
        if ((i & 4) != 0) {
            z3 = serverContentPayload.interrupted;
        }
        return serverContentPayload.copy(modelTurnPayload, z2, z3);
    }

    public final ModelTurnPayload component1() {
        return this.modelTurn;
    }

    public final boolean component2() {
        return this.turnComplete;
    }

    public final boolean component3() {
        return this.interrupted;
    }

    public final ServerContentPayload copy(ModelTurnPayload modelTurnPayload, boolean z2, boolean z3) {
        return new ServerContentPayload(modelTurnPayload, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerContentPayload)) {
            return false;
        }
        ServerContentPayload serverContentPayload = (ServerContentPayload) obj;
        return AbstractC1547i.m3501a(this.modelTurn, serverContentPayload.modelTurn) && this.turnComplete == serverContentPayload.turnComplete && this.interrupted == serverContentPayload.interrupted;
    }

    public final boolean getInterrupted() {
        return this.interrupted;
    }

    public final ModelTurnPayload getModelTurn() {
        return this.modelTurn;
    }

    public final boolean getTurnComplete() {
        return this.turnComplete;
    }

    public int hashCode() {
        ModelTurnPayload modelTurnPayload = this.modelTurn;
        return Boolean.hashCode(this.interrupted) + ((Boolean.hashCode(this.turnComplete) + ((modelTurnPayload == null ? 0 : modelTurnPayload.hashCode()) * 31)) * 31);
    }

    public String toString() {
        return "ServerContentPayload(modelTurn=" + this.modelTurn + ", turnComplete=" + this.turnComplete + ", interrupted=" + this.interrupted + ")";
    }

    public ServerContentPayload(ModelTurnPayload modelTurnPayload, boolean z2, boolean z3) {
        this.modelTurn = modelTurnPayload;
        this.turnComplete = z2;
        this.interrupted = z3;
    }

    public /* synthetic */ ServerContentPayload(ModelTurnPayload modelTurnPayload, boolean z2, boolean z3, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? null : modelTurnPayload, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
