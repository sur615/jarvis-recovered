package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: V1.v */
/* loaded from: classes.dex */
public final class C0830v {

    /* renamed from: a */
    public final String f2666a;

    /* renamed from: b */
    public final String f2667b;

    /* renamed from: c */
    public final String f2668c;

    /* renamed from: d */
    public final int f2669d;

    /* renamed from: e */
    public final String f2670e;

    public C0830v(String str, String str2, String str3, int i, String str4) {
        AbstractC1547i.m3505e("temperature", str);
        AbstractC1547i.m3505e("condition", str2);
        AbstractC1547i.m3505e("details", str3);
        this.f2666a = str;
        this.f2667b = str2;
        this.f2668c = str3;
        this.f2669d = i;
        this.f2670e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0830v)) {
            return false;
        }
        C0830v c0830v = (C0830v) obj;
        return AbstractC1547i.m3501a(this.f2666a, c0830v.f2666a) && AbstractC1547i.m3501a(this.f2667b, c0830v.f2667b) && AbstractC1547i.m3501a(this.f2668c, c0830v.f2668c) && this.f2669d == c0830v.f2669d && AbstractC1547i.m3501a(this.f2670e, c0830v.f2670e);
    }

    public final int hashCode() {
        return this.f2670e.hashCode() + ((Integer.hashCode(this.f2669d) + AbstractC0087a.m234g(this.f2668c, AbstractC0087a.m234g(this.f2667b, this.f2666a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WeatherData(temperature=");
        sb.append(this.f2666a);
        sb.append(", condition=");
        sb.append(this.f2667b);
        sb.append(", details=");
        sb.append(this.f2668c);
        sb.append(", iconResId=");
        sb.append(this.f2669d);
        sb.append(", cityName=");
        return AbstractC0087a.m243p(sb, this.f2670e, ")");
    }
}
