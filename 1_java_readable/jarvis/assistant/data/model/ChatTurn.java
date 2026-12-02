package com.jarvis.assistant.data.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* loaded from: classes.dex */
public final class ChatTurn {

    /* renamed from: id */
    private final String f4722id;
    private final String jarvisResponse;
    private final long timestamp;
    private final String userTranscript;

    public ChatTurn(String str, String str2, String str3, long j) {
        AbstractC1547i.m3505e("id", str);
        AbstractC1547i.m3505e("userTranscript", str2);
        AbstractC1547i.m3505e("jarvisResponse", str3);
        this.f4722id = str;
        this.userTranscript = str2;
        this.jarvisResponse = str3;
        this.timestamp = j;
    }

    public static /* synthetic */ ChatTurn copy$default(ChatTurn chatTurn, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatTurn.f4722id;
        }
        if ((i & 2) != 0) {
            str2 = chatTurn.userTranscript;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = chatTurn.jarvisResponse;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = chatTurn.timestamp;
        }
        return chatTurn.copy(str, str4, str5, j);
    }

    public final String component1() {
        return this.f4722id;
    }

    public final String component2() {
        return this.userTranscript;
    }

    public final String component3() {
        return this.jarvisResponse;
    }

    public final long component4() {
        return this.timestamp;
    }

    public final ChatTurn copy(String str, String str2, String str3, long j) {
        AbstractC1547i.m3505e("id", str);
        AbstractC1547i.m3505e("userTranscript", str2);
        AbstractC1547i.m3505e("jarvisResponse", str3);
        return new ChatTurn(str, str2, str3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatTurn)) {
            return false;
        }
        ChatTurn chatTurn = (ChatTurn) obj;
        return AbstractC1547i.m3501a(this.f4722id, chatTurn.f4722id) && AbstractC1547i.m3501a(this.userTranscript, chatTurn.userTranscript) && AbstractC1547i.m3501a(this.jarvisResponse, chatTurn.jarvisResponse) && this.timestamp == chatTurn.timestamp;
    }

    public final String getFormattedTime() {
        String format = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date(this.timestamp));
        AbstractC1547i.m3504d("format(...)", format);
        return format;
    }

    public final String getId() {
        return this.f4722id;
    }

    public final String getJarvisResponse() {
        return this.jarvisResponse;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUserTranscript() {
        return this.userTranscript;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + AbstractC0087a.m234g(this.jarvisResponse, AbstractC0087a.m234g(this.userTranscript, this.f4722id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "ChatTurn(id=" + this.f4722id + ", userTranscript=" + this.userTranscript + ", jarvisResponse=" + this.jarvisResponse + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ ChatTurn(String str, String str2, String str3, long j, int i, AbstractC1543e abstractC1543e) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i & 8) != 0 ? System.currentTimeMillis() : j);
    }
}
