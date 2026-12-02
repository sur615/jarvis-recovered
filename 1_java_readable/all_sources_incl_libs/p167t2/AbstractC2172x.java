package p167t2;

import p003A2.C0021e;
import p171u2.C2204d;
import p186y2.AbstractC2365o;
import p186y2.AbstractC2373w;

/* renamed from: t2.x */
/* loaded from: classes.dex */
public abstract class AbstractC2172x {

    /* renamed from: a */
    public static final InterfaceC2173y f7105a;

    static {
        String str;
        C2204d c2204d;
        int i = AbstractC2373w.f7823a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            C0021e c0021e = AbstractC2103C.f7000a;
            C2204d c2204d2 = AbstractC2365o.f7814a;
            C2204d c2204d3 = c2204d2.f7249g;
            c2204d = !(c2204d2 instanceof InterfaceC2173y) ? RunnableC2170w.f7102k : c2204d2;
        } else {
            c2204d = RunnableC2170w.f7102k;
        }
        f7105a = c2204d;
    }
}
