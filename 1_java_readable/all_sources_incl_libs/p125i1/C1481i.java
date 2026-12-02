package p125i1;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p026G1.C0247h;
import p094a1.C0992k;
import p094a1.InterfaceC0994m;

/* renamed from: i1.i */
/* loaded from: classes.dex */
public final class C1481i implements InterfaceC0994m {

    /* renamed from: a */
    public static final C1481i f5439a = new C1481i();

    @Override // p094a1.InterfaceC0994m
    /* renamed from: a */
    public final Class mo2081a() {
        return InterfaceC1479g.class;
    }

    @Override // p094a1.InterfaceC0994m
    /* renamed from: b */
    public final Object mo2082b(C0247h c0247h) {
        if (((C0992k) c0247h.f886c) == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = ((ConcurrentHashMap) c0247h.f885b).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new C1480h();
    }

    @Override // p094a1.InterfaceC0994m
    /* renamed from: c */
    public final Class mo2083c() {
        return InterfaceC1479g.class;
    }
}
