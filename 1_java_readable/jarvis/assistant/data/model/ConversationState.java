package com.jarvis.assistant.data.model;

import p040K2.AbstractC0415l;
import p111e2.InterfaceC1390a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ConversationState {
    private static final /* synthetic */ InterfaceC1390a $ENTRIES;
    private static final /* synthetic */ ConversationState[] $VALUES;
    private final String displayName;
    private final String orbKey;
    public static final ConversationState IDLE = new ConversationState("IDLE", 0, "IDLE", "idle");
    public static final ConversationState LISTENING = new ConversationState("LISTENING", 1, "LISTENING", "listening");
    public static final ConversationState THINKING = new ConversationState("THINKING", 2, "THINKING", "thinking");
    public static final ConversationState SPEAKING = new ConversationState("SPEAKING", 3, "SPEAKING", "speaking");

    private static final /* synthetic */ ConversationState[] $values() {
        return new ConversationState[]{IDLE, LISTENING, THINKING, SPEAKING};
    }

    static {
        ConversationState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC0415l.m955Y($values);
    }

    private ConversationState(String str, int i, String str2, String str3) {
        this.displayName = str2;
        this.orbKey = str3;
    }

    public static InterfaceC1390a getEntries() {
        return $ENTRIES;
    }

    public static ConversationState valueOf(String str) {
        return (ConversationState) Enum.valueOf(ConversationState.class, str);
    }

    public static ConversationState[] values() {
        return (ConversationState[]) $VALUES.clone();
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getOrbKey() {
        return this.orbKey;
    }
}
