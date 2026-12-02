package p178w2;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C1558t;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p089Z.C0958p;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1532p;
import p175v2.C2213b;
import p175v2.EnumC2212a;
import p175v2.InterfaceC2220i;
import p182x2.AbstractC2302c;
import p182x2.C2300a;

/* renamed from: w2.r */
/* loaded from: classes.dex */
public abstract class AbstractC2265r {

    /* renamed from: a */
    public static final C0958p f7573a = new C0958p("NO_VALUE", 4);

    /* renamed from: b */
    public static final C0958p f7574b = new C0958p("NONE", 4);

    /* renamed from: c */
    public static final C0958p f7575c = new C0958p("PENDING", 4);

    /* renamed from: a */
    public static C2264q m4743a(int i, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        EnumC2212a enumC2212a = EnumC2212a.f7271b;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i < 0) {
            i = Integer.MAX_VALUE;
        }
        return new C2264q(0, i, enumC2212a);
    }

    /* renamed from: b */
    public static final C2269v m4744b(Object obj) {
        if (obj == null) {
            obj = AbstractC2302c.f7691b;
        }
        return new C2269v(obj);
    }

    /* renamed from: c */
    public static final void m4745c(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0052, B:19:0x0067, B:21:0x006f, B:32:0x0047, B:34:0x004e), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r8v5, types: [v2.w] */
    /* JADX WARN: Type inference failed for: r8v7, types: [v2.w] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0081 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4746d(InterfaceC2252e interfaceC2252e, InterfaceC2220i interfaceC2220i, boolean z2, AbstractC1379c abstractC1379c) {
        C2253f c2253f;
        int i;
        C2213b it;
        InterfaceC2220i interfaceC2220i2;
        C2213b c2213b;
        InterfaceC2252e interfaceC2252e2;
        Object m4601b;
        try {
            if (abstractC1379c instanceof C2253f) {
                c2253f = (C2253f) abstractC1379c;
                int i3 = c2253f.f7530g;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c2253f.f7530g = i3 - Integer.MIN_VALUE;
                    Object obj = c2253f.f7529f;
                    EnumC1187a enumC1187a = EnumC1187a.f4024b;
                    i = c2253f.f7530g;
                    CancellationException cancellationException = null;
                    if (i != 0) {
                        AbstractC0730a.m1569P(obj);
                        it = interfaceC2220i.iterator();
                        interfaceC2220i = interfaceC2220i;
                        c2253f.f7525b = interfaceC2252e;
                        c2253f.f7526c = interfaceC2220i;
                        c2253f.f7527d = it;
                        c2253f.f7528e = z2;
                        c2253f.f7530g = 1;
                        m4601b = it.m4601b(c2253f);
                        if (m4601b == enumC1187a) {
                        }
                    } else if (i == 1) {
                        z2 = c2253f.f7528e;
                        c2213b = c2253f.f7527d;
                        ?? r8 = c2253f.f7526c;
                        interfaceC2252e2 = c2253f.f7525b;
                        AbstractC0730a.m1569P(obj);
                        interfaceC2220i2 = r8;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z2 = c2253f.f7528e;
                        c2213b = c2253f.f7527d;
                        ?? r82 = c2253f.f7526c;
                        interfaceC2252e2 = c2253f.f7525b;
                        AbstractC0730a.m1569P(obj);
                        InterfaceC2220i interfaceC2220i3 = r82;
                        it = c2213b;
                        interfaceC2252e = interfaceC2252e2;
                        interfaceC2220i = interfaceC2220i3;
                        c2253f.f7525b = interfaceC2252e;
                        c2253f.f7526c = interfaceC2220i;
                        c2253f.f7527d = it;
                        c2253f.f7528e = z2;
                        c2253f.f7530g = 1;
                        m4601b = it.m4601b(c2253f);
                        if (m4601b == enumC1187a) {
                            return enumC1187a;
                        }
                        interfaceC2252e2 = interfaceC2252e;
                        c2213b = it;
                        obj = m4601b;
                        interfaceC2220i2 = interfaceC2220i;
                        if (((Boolean) obj).booleanValue()) {
                            if (z2) {
                                interfaceC2220i2.mo4614a(null);
                            }
                            return C0914j.f3069a;
                        }
                        Object m4602c = c2213b.m4602c();
                        c2253f.f7525b = interfaceC2252e2;
                        c2253f.f7526c = interfaceC2220i2;
                        c2253f.f7527d = c2213b;
                        c2253f.f7528e = z2;
                        c2253f.f7530g = 2;
                        interfaceC2220i3 = interfaceC2220i2;
                        if (interfaceC2252e2.mo698a(m4602c, c2253f) == enumC1187a) {
                            return enumC1187a;
                        }
                        it = c2213b;
                        interfaceC2252e = interfaceC2252e2;
                        interfaceC2220i = interfaceC2220i3;
                        c2253f.f7525b = interfaceC2252e;
                        c2253f.f7526c = interfaceC2220i;
                        c2253f.f7527d = it;
                        c2253f.f7528e = z2;
                        c2253f.f7530g = 1;
                        m4601b = it.m4601b(c2253f);
                        if (m4601b == enumC1187a) {
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        c2253f = new C2253f(abstractC1379c);
        Object obj2 = c2253f.f7529f;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2253f.f7530g;
        CancellationException cancellationException2 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4747e(InterfaceC2267t interfaceC2267t, InterfaceC1532p interfaceC1532p, AbstractC1379c abstractC1379c) {
        C2258k c2258k;
        Object obj;
        int i;
        Object obj2;
        InterfaceC1532p interfaceC1532p2;
        C1558t c1558t;
        C2300a e;
        C2257j c2257j;
        if (abstractC1379c instanceof C2258k) {
            c2258k = (C2258k) abstractC1379c;
            int i3 = c2258k.f7548f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2258k.f7548f = i3 - Integer.MIN_VALUE;
                Object obj3 = c2258k.f7547e;
                obj = EnumC1187a.f4024b;
                i = c2258k.f7548f;
                obj2 = AbstractC2302c.f7691b;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj3);
                    C1558t c1558t2 = new C1558t();
                    c1558t2.f5536b = obj2;
                    C2257j c2257j2 = new C2257j(interfaceC1532p, c1558t2);
                    try {
                        c2258k.f7544b = interfaceC1532p;
                        c2258k.f7545c = c1558t2;
                        c2258k.f7546d = c2257j2;
                        c2258k.f7548f = 1;
                        if (interfaceC2267t.mo1952h(c2257j2, c2258k) != obj) {
                            interfaceC1532p2 = interfaceC1532p;
                            c1558t = c1558t2;
                        }
                    } catch (C2300a e3) {
                        interfaceC1532p2 = interfaceC1532p;
                        c1558t = c1558t2;
                        e = e3;
                        c2257j = c2257j2;
                        if (e.f7686b != c2257j) {
                        }
                        obj = c1558t.f5536b;
                        if (obj == obj2) {
                        }
                        return obj;
                    }
                    return obj;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2257j = c2258k.f7546d;
                c1558t = c2258k.f7545c;
                interfaceC1532p2 = c2258k.f7544b;
                try {
                    AbstractC0730a.m1569P(obj3);
                } catch (C2300a e4) {
                    e = e4;
                    if (e.f7686b != c2257j) {
                        throw e;
                    }
                    obj = c1558t.f5536b;
                    if (obj == obj2) {
                    }
                    return obj;
                }
                obj = c1558t.f5536b;
                if (obj == obj2) {
                    throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC1532p2);
                }
                return obj;
            }
        }
        c2258k = new C2258k(abstractC1379c);
        Object obj32 = c2258k.f7547e;
        obj = EnumC1187a.f4024b;
        i = c2258k.f7548f;
        obj2 = AbstractC2302c.f7691b;
        if (i != 0) {
        }
        obj = c1558t.f5536b;
        if (obj == obj2) {
        }
        return obj;
    }
}
