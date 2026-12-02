package p030H1;

import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONObject;
import p010C1.AbstractC0087a;

/* renamed from: H1.e */
/* loaded from: classes.dex */
public final class C0298e {

    /* renamed from: a */
    public final String f1056a;

    /* renamed from: b */
    public final String f1057b;

    /* renamed from: c */
    public final JSONObject f1058c;

    public C0298e(String str, String str2, JSONObject jSONObject) {
        this.f1056a = str;
        this.f1057b = str2;
        this.f1058c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0298e)) {
            return false;
        }
        C0298e c0298e = (C0298e) obj;
        return AbstractC1547i.m3501a(this.f1056a, c0298e.f1056a) && AbstractC1547i.m3501a(this.f1057b, c0298e.f1057b) && AbstractC1547i.m3501a(this.f1058c, c0298e.f1058c);
    }

    public final int hashCode() {
        return this.f1058c.hashCode() + AbstractC0087a.m234g(this.f1057b, this.f1056a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PendingToolCall(callId=" + this.f1056a + ", name=" + this.f1057b + ", args=" + this.f1058c + ")";
    }
}
