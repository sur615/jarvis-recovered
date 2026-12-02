package p006B1;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p007B2.AbstractC0071e;
import p007B2.C0070d;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1528l;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;

/* renamed from: B1.s */
/* loaded from: classes.dex */
public final class C0062s {

    /* renamed from: a */
    public static final C0070d f273a = AbstractC0071e.m210a();

    /* renamed from: b */
    public static final AtomicBoolean f274b = new AtomicBoolean(false);

    /* renamed from: c */
    public static final AtomicLong f275c = new AtomicLong(0);

    /* renamed from: a */
    public static void m197a() {
        Log.w("SerializedActionExec", "Cancelling all active/pending UI actions");
        f274b.set(true);
        f275c.incrementAndGet();
    }

    /* renamed from: b */
    public static Object m198b(String str, Long l3, InterfaceC1528l interfaceC1528l, AbstractC1379c abstractC1379c) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0061r(l3 != null ? l3.longValue() : f275c.get(), str, 15000L, interfaceC1528l, null), abstractC1379c);
    }
}
