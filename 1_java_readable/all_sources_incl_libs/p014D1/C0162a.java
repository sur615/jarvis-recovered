package p014D1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: D1.a */
/* loaded from: classes.dex */
public final class C0162a {

    /* renamed from: a */
    public final String f627a;

    /* renamed from: b */
    public final String f628b;

    /* renamed from: c */
    public final String f629c;

    /* renamed from: d */
    public final String f630d;

    public C0162a(String str, String str2, String str3, String str4) {
        AbstractC1547i.m3505e("phoneNumber", str3);
        this.f627a = str;
        this.f628b = str2;
        this.f629c = str3;
        this.f630d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0162a)) {
            return false;
        }
        C0162a c0162a = (C0162a) obj;
        return AbstractC1547i.m3501a(this.f627a, c0162a.f627a) && AbstractC1547i.m3501a(this.f628b, c0162a.f628b) && AbstractC1547i.m3501a(this.f629c, c0162a.f629c) && AbstractC1547i.m3501a(this.f630d, c0162a.f630d);
    }

    public final int hashCode() {
        return this.f630d.hashCode() + AbstractC0087a.m234g(this.f629c, AbstractC0087a.m234g(this.f628b, this.f627a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContactInfo(id=");
        sb.append(this.f627a);
        sb.append(", name=");
        sb.append(this.f628b);
        sb.append(", phoneNumber=");
        sb.append(this.f629c);
        sb.append(", lookupKey=");
        return AbstractC0087a.m243p(sb, this.f630d, ")");
    }
}
