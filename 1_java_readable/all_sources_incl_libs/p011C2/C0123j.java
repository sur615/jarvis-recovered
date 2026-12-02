package p011C2;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p031H2.AbstractC0323d;

/* renamed from: C2.j */
/* loaded from: classes.dex */
public final class C0123j {

    /* renamed from: j */
    public static final Pattern f451j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f452k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f453l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f454m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    public final String f455a;

    /* renamed from: b */
    public final String f456b;

    /* renamed from: c */
    public final long f457c;

    /* renamed from: d */
    public final String f458d;

    /* renamed from: e */
    public final String f459e;

    /* renamed from: f */
    public final boolean f460f;

    /* renamed from: g */
    public final boolean f461g;

    /* renamed from: h */
    public final boolean f462h;

    /* renamed from: i */
    public final boolean f463i;

    public C0123j(String str, String str2, long j, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f455a = str;
        this.f456b = str2;
        this.f457c = j;
        this.f458d = str3;
        this.f459e = str4;
        this.f460f = z2;
        this.f461g = z3;
        this.f462h = z4;
        this.f463i = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0123j) {
            C0123j c0123j = (C0123j) obj;
            if (AbstractC1547i.m3501a(c0123j.f455a, this.f455a) && AbstractC1547i.m3501a(c0123j.f456b, this.f456b) && c0123j.f457c == this.f457c && AbstractC1547i.m3501a(c0123j.f458d, this.f458d) && AbstractC1547i.m3501a(c0123j.f459e, this.f459e) && c0123j.f460f == this.f460f && c0123j.f461g == this.f461g && c0123j.f462h == this.f462h && c0123j.f463i == this.f463i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f463i) + ((Boolean.hashCode(this.f462h) + ((Boolean.hashCode(this.f461g) + ((Boolean.hashCode(this.f460f) + AbstractC0087a.m234g(this.f459e, AbstractC0087a.m234g(this.f458d, (Long.hashCode(this.f457c) + AbstractC0087a.m234g(this.f456b, AbstractC0087a.m234g(this.f455a, 527, 31), 31)) * 31, 31), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f455a);
        sb.append('=');
        sb.append(this.f456b);
        if (this.f462h) {
            long j = this.f457c;
            if (j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String format = ((DateFormat) AbstractC0323d.f1122a.get()).format(new Date(j));
                AbstractC1547i.m3504d("STANDARD_DATE_FORMAT.get().format(this)", format);
                sb.append(format);
            }
        }
        if (!this.f463i) {
            sb.append("; domain=");
            sb.append(this.f458d);
        }
        sb.append("; path=");
        sb.append(this.f459e);
        if (this.f460f) {
            sb.append("; secure");
        }
        if (this.f461g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString()", sb2);
        return sb2;
    }
}
