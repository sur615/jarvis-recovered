package p022F1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: F1.a */
/* loaded from: classes.dex */
public final class C0221a {

    /* renamed from: a */
    public final String f793a;

    /* renamed from: b */
    public final String f794b;

    /* renamed from: c */
    public final String f795c;

    /* renamed from: d */
    public final long f796d;

    public C0221a(String str, String str2, String str3) {
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC1547i.m3505e("message", str3);
        this.f793a = str;
        this.f794b = str2;
        this.f795c = str3;
        this.f796d = currentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0221a)) {
            return false;
        }
        C0221a c0221a = (C0221a) obj;
        return AbstractC1547i.m3501a(this.f793a, c0221a.f793a) && AbstractC1547i.m3501a(this.f794b, c0221a.f794b) && AbstractC1547i.m3501a(this.f795c, c0221a.f795c) && this.f796d == c0221a.f796d;
    }

    public final int hashCode() {
        int hashCode = this.f793a.hashCode() * 31;
        String str = this.f794b;
        return Long.hashCode(this.f796d) + AbstractC0087a.m234g(this.f795c, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "PendingWhatsAppDraft(contactName=" + this.f793a + ", phoneNumber=" + this.f794b + ", message=" + this.f795c + ", timestamp=" + this.f796d + ")";
    }
}
