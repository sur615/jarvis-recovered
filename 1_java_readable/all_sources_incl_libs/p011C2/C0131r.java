package p011C2;

import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: C2.r */
/* loaded from: classes.dex */
public final class C0131r {

    /* renamed from: c */
    public static final Pattern f490c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d */
    public static final Pattern f491d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    public final String f492a;

    /* renamed from: b */
    public final String[] f493b;

    public C0131r(String str, String[] strArr) {
        this.f492a = str;
        this.f493b = strArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0131r) && AbstractC1547i.m3501a(((C0131r) obj).f492a, this.f492a);
    }

    public final int hashCode() {
        return this.f492a.hashCode();
    }

    public final String toString() {
        return this.f492a;
    }
}
