package p125i1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p026G1.C0247h;
import p094a1.AbstractC0983b;
import p094a1.C0992k;
import p094a1.InterfaceC0991j;
import p094a1.InterfaceC0994m;
import p147o1.C1907a;

/* renamed from: i1.p */
/* loaded from: classes.dex */
public final class C1488p implements InterfaceC0994m {

    /* renamed from: a */
    public static final Logger f5453a = Logger.getLogger(C1488p.class.getName());

    /* renamed from: b */
    public static final byte[] f5454b = {0};

    /* renamed from: c */
    public static final C1488p f5455c = new C1488p();

    @Override // p094a1.InterfaceC0994m
    /* renamed from: a */
    public final Class mo2081a() {
        return InterfaceC0991j.class;
    }

    @Override // p094a1.InterfaceC0994m
    /* renamed from: b */
    public final Object mo2082b(C0247h c0247h) {
        Iterator it = ((ConcurrentHashMap) c0247h.f885b).values().iterator();
        while (it.hasNext()) {
            for (C0992k c0992k : (List) it.next()) {
                AbstractC0983b abstractC0983b = c0992k.f3251h;
                if (abstractC0983b instanceof AbstractC1486n) {
                    AbstractC1486n abstractC1486n = (AbstractC1486n) abstractC0983b;
                    byte[] bArr = c0992k.f3246c;
                    C1907a m4156a = C1907a.m4156a(bArr == null ? null : Arrays.copyOf(bArr, bArr.length));
                    if (!m4156a.equals(abstractC1486n.mo3450b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + abstractC1486n.mo3451c() + " has wrong output prefix (" + abstractC1486n.mo3450b() + ") instead of (" + m4156a + ")");
                    }
                }
            }
        }
        return new C1487o(c0247h);
    }

    @Override // p094a1.InterfaceC0994m
    /* renamed from: c */
    public final Class mo2083c() {
        return InterfaceC0991j.class;
    }
}
