package p030H1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: H1.O */
/* loaded from: classes.dex */
public final class C0293O {

    /* renamed from: a */
    public final String f1045a;

    /* renamed from: b */
    public final String f1046b;

    /* renamed from: c */
    public final String f1047c;

    /* renamed from: d */
    public final String f1048d;

    public C0293O(String str, String str2, String str3, String str4) {
        AbstractC1547i.m3505e("message", str2);
        this.f1045a = str;
        this.f1046b = str2;
        this.f1047c = str3;
        this.f1048d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0293O)) {
            return false;
        }
        C0293O c0293o = (C0293O) obj;
        return AbstractC1547i.m3501a(this.f1045a, c0293o.f1045a) && AbstractC1547i.m3501a(this.f1046b, c0293o.f1046b) && AbstractC1547i.m3501a(this.f1047c, c0293o.f1047c) && AbstractC1547i.m3501a(this.f1048d, c0293o.f1048d);
    }

    public final int hashCode() {
        return this.f1048d.hashCode() + AbstractC0087a.m234g(this.f1047c, AbstractC0087a.m234g(this.f1046b, this.f1045a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JarvisLiveError(title=");
        sb.append(this.f1045a);
        sb.append(", message=");
        sb.append(this.f1046b);
        sb.append(", errorCode=");
        sb.append(this.f1047c);
        sb.append(", actionText=");
        return AbstractC0087a.m243p(sb, this.f1048d, ")");
    }
}
