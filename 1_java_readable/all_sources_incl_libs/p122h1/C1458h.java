package p122h1;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p019E2.C0197c;
import p094a1.InterfaceC0994m;

/* renamed from: h1.h */
/* loaded from: classes.dex */
public final class C1458h {

    /* renamed from: b */
    public static final C1458h f5381b = new C1458h();

    /* renamed from: a */
    public final AtomicReference f5382a = new AtomicReference(new C1464n(new C0197c(14)));

    /* renamed from: a */
    public final Class m3424a(Class cls) {
        HashMap hashMap = ((C1464n) this.f5382a.get()).f5392b;
        if (hashMap.containsKey(cls)) {
            return ((InterfaceC0994m) hashMap.get(cls)).mo2081a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    /* renamed from: b */
    public final synchronized void m3425b(C1462l c1462l) {
        C0197c c0197c = new C0197c((C1464n) this.f5382a.get());
        c0197c.m466K(c1462l);
        this.f5382a.set(new C1464n(c0197c));
    }
}
