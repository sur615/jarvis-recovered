package p023F2;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p027G2.C0261m;
import p027G2.C0262n;
import p039J2.C0388k;
import p039J2.C0393p;

/* renamed from: F2.b */
/* loaded from: classes.dex */
public final class C0223b extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f801e;

    /* renamed from: f */
    public final /* synthetic */ Object f802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0223b(String str, Object obj, int i) {
        super(str, true);
        this.f801e = i;
        this.f802f = obj;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        switch (this.f801e) {
            case 0:
                ((C0388k) this.f802f).invoke();
                return -1L;
            case 1:
                C0262n c0262n = (C0262n) this.f802f;
                long nanoTime = System.nanoTime();
                Iterator it = c0262n.f968d.iterator();
                int i = 0;
                long j = Long.MIN_VALUE;
                C0261m c0261m = null;
                int i3 = 0;
                while (it.hasNext()) {
                    C0261m c0261m2 = (C0261m) it.next();
                    AbstractC1547i.m3504d("connection", c0261m2);
                    synchronized (c0261m2) {
                        if (c0262n.m656b(c0261m2, nanoTime) > 0) {
                            i3++;
                        } else {
                            i++;
                            long j3 = nanoTime - c0261m2.f964q;
                            if (j3 > j) {
                                c0261m = c0261m2;
                                j = j3;
                            }
                        }
                    }
                }
                long j4 = c0262n.f965a;
                if (j < j4 && i <= 5) {
                    if (i > 0) {
                        return j4 - j;
                    }
                    if (i3 > 0) {
                        return j4;
                    }
                    return -1L;
                }
                AbstractC1547i.m3502b(c0261m);
                synchronized (c0261m) {
                    if (!c0261m.f963p.isEmpty()) {
                        return 0L;
                    }
                    if (c0261m.f964q + j != nanoTime) {
                        return 0L;
                    }
                    c0261m.f957j = true;
                    c0262n.f968d.remove(c0261m);
                    Socket socket = c0261m.f951d;
                    AbstractC1547i.m3502b(socket);
                    AbstractC0170c.m367d(socket);
                    if (!c0262n.f968d.isEmpty()) {
                        return 0L;
                    }
                    c0262n.f966b.m531a();
                    return 0L;
                }
            default:
                C0393p c0393p = (C0393p) this.f802f;
                c0393p.getClass();
                try {
                    c0393p.f1403y.m846l(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    c0393p.m814a(2, 2, e);
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223b(C0262n c0262n, String str) {
        super(str, true);
        this.f801e = 1;
        this.f802f = c0262n;
    }
}
