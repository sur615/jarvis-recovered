package p027G2;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0114a;
import p015D2.AbstractC0170c;
import p023F2.C0223b;
import p023F2.C0224c;
import p023F2.C0225d;
import p040K2.C0417n;

/* renamed from: G2.n */
/* loaded from: classes.dex */
public final class C0262n {

    /* renamed from: a */
    public final long f965a;

    /* renamed from: b */
    public final C0224c f966b;

    /* renamed from: c */
    public final C0223b f967c;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f968d;

    public C0262n(C0225d c0225d, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("taskRunner", c0225d);
        this.f965a = timeUnit.toNanos(5L);
        this.f966b = c0225d.m540e();
        this.f967c = new C0223b(this, AbstractC0087a.m243p(new StringBuilder(), AbstractC0170c.f646g, " ConnectionPool"));
        this.f968d = new ConcurrentLinkedQueue();
    }

    /* renamed from: a */
    public final boolean m655a(C0114a c0114a, C0258j c0258j, ArrayList arrayList, boolean z2) {
        AbstractC1547i.m3505e("call", c0258j);
        Iterator it = this.f968d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            C0261m c0261m = (C0261m) it.next();
            AbstractC1547i.m3504d("connection", c0261m);
            synchronized (c0261m) {
                if (z2) {
                    if (!(c0261m.f954g != null)) {
                        continue;
                    }
                }
                if (c0261m.m650h(c0114a, arrayList)) {
                    c0258j.m634b(c0261m);
                    return true;
                }
            }
        }
    }

    /* renamed from: b */
    public final int m656b(C0261m c0261m, long j) {
        byte[] bArr = AbstractC0170c.f640a;
        ArrayList arrayList = c0261m.f963p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + c0261m.f949b.f588a.f394h + " was leaked. Did you forget to close a response body?";
                C0417n c0417n = C0417n.f1487a;
                C0417n.f1487a.mo857j(str, ((C0256h) reference).f926a);
                arrayList.remove(i);
                c0261m.f957j = true;
                if (arrayList.isEmpty()) {
                    c0261m.f964q = j - this.f965a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
