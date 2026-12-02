package p162s1;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p010C1.AbstractC0087a;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.C1938g;
import p170u1.AbstractC2200d;
import p177w1.C2247a;
import p181x1.C2294b;

/* renamed from: s1.i */
/* loaded from: classes.dex */
public final class C2031i {

    /* renamed from: a */
    public final String f6793a;

    /* renamed from: b */
    public final Field f6794b;

    /* renamed from: c */
    public final String f6795c;

    /* renamed from: d */
    public final boolean f6796d;

    /* renamed from: e */
    public final boolean f6797e;

    /* renamed from: f */
    public final /* synthetic */ boolean f6798f;

    /* renamed from: g */
    public final /* synthetic */ Method f6799g;

    /* renamed from: h */
    public final /* synthetic */ boolean f6800h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1947p f6801i;

    /* renamed from: j */
    public final /* synthetic */ C1935d f6802j;

    /* renamed from: k */
    public final /* synthetic */ C2247a f6803k;

    /* renamed from: l */
    public final /* synthetic */ boolean f6804l;

    /* renamed from: m */
    public final /* synthetic */ boolean f6805m;

    public C2031i(String str, Field field, boolean z2, boolean z3, boolean z4, Method method, boolean z5, AbstractC1947p abstractC1947p, C1935d c1935d, C2247a c2247a, boolean z6, boolean z7) {
        this.f6798f = z4;
        this.f6799g = method;
        this.f6800h = z5;
        this.f6801i = abstractC1947p;
        this.f6802j = c1935d;
        this.f6803k = c2247a;
        this.f6804l = z6;
        this.f6805m = z7;
        this.f6793a = str;
        this.f6794b = field;
        this.f6795c = field.getName();
        this.f6796d = z2;
        this.f6797e = z3;
    }

    /* renamed from: a */
    public final void m4266a(C2294b c2294b, Object obj) {
        Object obj2;
        if (this.f6796d) {
            Field field = this.f6794b;
            boolean z2 = this.f6798f;
            Method method = this.f6799g;
            if (z2) {
                if (method == null) {
                    C2035m.m4270b(obj, field);
                } else {
                    C2035m.m4270b(obj, method);
                }
            }
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new C1938g(AbstractC0087a.m241n("Accessor ", AbstractC2200d.m4586d(method, false), " threw exception"), e.getCause());
                }
            } else {
                obj2 = field.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            c2294b.m4830m(this.f6793a);
            boolean z3 = this.f6800h;
            AbstractC1947p abstractC1947p = this.f6801i;
            if (!z3) {
                abstractC1947p = new C2036n(this.f6802j, abstractC1947p, this.f6803k.f7514b);
            }
            abstractC1947p.mo4184b(c2294b, obj2);
        }
    }
}
