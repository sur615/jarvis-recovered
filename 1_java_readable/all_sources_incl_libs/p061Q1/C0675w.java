package p061Q1;

import com.jarvis.assistant.data.model.ConversationState;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q1.w */
/* loaded from: classes.dex */
public final class C0675w {

    /* renamed from: a */
    public final boolean f2273a;

    /* renamed from: b */
    public final boolean f2274b;

    /* renamed from: c */
    public final ConversationState f2275c;

    /* renamed from: d */
    public final boolean f2276d;

    public C0675w(boolean z2, boolean z3, ConversationState conversationState, boolean z4) {
        AbstractC1547i.m3505e("state", conversationState);
        this.f2273a = z2;
        this.f2274b = z3;
        this.f2275c = conversationState;
        this.f2276d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0675w)) {
            return false;
        }
        C0675w c0675w = (C0675w) obj;
        return this.f2273a == c0675w.f2273a && this.f2274b == c0675w.f2274b && this.f2275c == c0675w.f2275c && this.f2276d == c0675w.f2276d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2276d) + ((this.f2275c.hashCode() + ((Boolean.hashCode(this.f2274b) + (Boolean.hashCode(this.f2273a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HomeStatusState(isOn=" + this.f2273a + ", isMuted=" + this.f2274b + ", state=" + this.f2275c + ", isStandby=" + this.f2276d + ")";
    }
}
