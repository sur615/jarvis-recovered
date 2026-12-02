package p163s2;

import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p126i2.C1495g;

/* renamed from: s2.h */
/* loaded from: classes.dex */
public final class C2047h implements Serializable {

    /* renamed from: b */
    public final Pattern f6872b;

    public C2047h(String str) {
        Pattern compile = Pattern.compile(str);
        AbstractC1547i.m3504d("compile(...)", compile);
        this.f6872b = compile;
    }

    /* renamed from: a */
    public static C1495g m4275a(C2047h c2047h, String str) {
        AbstractC1547i.m3505e("input", str);
        if (str.length() >= 0) {
            return new C1495g(new C2045f(c2047h, str, 0), C2046g.f6871b);
        }
        StringBuilder m245r = AbstractC0087a.m245r(0, "Start index out of bounds: ", ", input length: ");
        m245r.append(str.length());
        throw new IndexOutOfBoundsException(m245r.toString());
    }

    public final String toString() {
        String pattern = this.f6872b.toString();
        AbstractC1547i.m3504d("toString(...)", pattern);
        return pattern;
    }

    public C2047h(String str, int i) {
        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
        Pattern compile = Pattern.compile(str, 66);
        AbstractC1547i.m3504d("compile(...)", compile);
        this.f6872b = compile;
    }
}
