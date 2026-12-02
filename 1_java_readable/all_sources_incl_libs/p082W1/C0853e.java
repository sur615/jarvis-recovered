package p082W1;

import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: W1.e */
/* loaded from: classes.dex */
public final class C0853e {

    /* renamed from: a */
    public final boolean f2769a;

    /* renamed from: b */
    public final String f2770b;

    /* renamed from: c */
    public final String f2771c;

    /* renamed from: d */
    public final boolean f2772d;

    /* renamed from: e */
    public final Boolean f2773e;

    public C0853e(boolean z2, String str, String str2, boolean z3, Boolean bool, int i) {
        str2 = (i & 4) != 0 ? GeminiConstants.RELEASE_API_KEY : str2;
        z3 = (i & 8) != 0 ? false : z3;
        bool = (i & 16) != 0 ? null : bool;
        AbstractC1547i.m3505e("message", str);
        AbstractC1547i.m3505e("currentStateSummary", str2);
        this.f2769a = z2;
        this.f2770b = str;
        this.f2771c = str2;
        this.f2772d = z3;
        this.f2773e = bool;
    }

    /* renamed from: a */
    public final String m1765a() {
        return this.f2771c;
    }

    /* renamed from: b */
    public final String m1766b() {
        return this.f2770b;
    }

    /* renamed from: c */
    public final boolean m1767c() {
        return this.f2772d;
    }

    /* renamed from: d */
    public final boolean m1768d() {
        return this.f2769a;
    }

    /* renamed from: e */
    public final Boolean m1769e() {
        return this.f2773e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0853e)) {
            return false;
        }
        C0853e c0853e = (C0853e) obj;
        return this.f2769a == c0853e.f2769a && AbstractC1547i.m3501a(this.f2770b, c0853e.f2770b) && AbstractC1547i.m3501a(this.f2771c, c0853e.f2771c) && this.f2772d == c0853e.f2772d && AbstractC1547i.m3501a(this.f2773e, c0853e.f2773e);
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.f2772d) + AbstractC0087a.m234g(this.f2771c, AbstractC0087a.m234g(this.f2770b, Boolean.hashCode(this.f2769a) * 31, 31), 31)) * 31;
        Boolean bool = this.f2773e;
        return hashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "TaskActionResult(success=" + this.f2769a + ", message=" + this.f2770b + ", currentStateSummary=" + this.f2771c + ", requiresUserConfirmation=" + this.f2772d + ", verified=" + this.f2773e + ")";
    }
}
