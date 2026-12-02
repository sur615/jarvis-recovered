package p023F2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p015D2.ThreadFactoryC0169b;
import p017E0.RunnableC0181h;
import p075U0.C0752e;

/* renamed from: F2.d */
/* loaded from: classes.dex */
public final class C0225d {

    /* renamed from: h */
    public static final C0752e f809h = new C0752e();

    /* renamed from: i */
    public static final C0225d f810i;

    /* renamed from: j */
    public static final Logger f811j;

    /* renamed from: a */
    public final C0031a f812a;

    /* renamed from: c */
    public boolean f814c;

    /* renamed from: d */
    public long f815d;

    /* renamed from: b */
    public int f813b = 10000;

    /* renamed from: e */
    public final ArrayList f816e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f817f = new ArrayList();

    /* renamed from: g */
    public final RunnableC0181h f818g = new RunnableC0181h(1, this);

    static {
        String str = AbstractC0170c.f646g + " TaskRunner";
        AbstractC1547i.m3505e("name", str);
        f810i = new C0225d(new C0031a(new ThreadFactoryC0169b(str, true)));
        Logger logger = Logger.getLogger(C0225d.class.getName());
        AbstractC1547i.m3504d("getLogger(TaskRunner::class.java.name)", logger);
        f811j = logger;
    }

    public C0225d(C0031a c0031a) {
        this.f812a = c0031a;
    }

    /* renamed from: a */
    public static final void m536a(C0225d c0225d, AbstractC0222a abstractC0222a) {
        c0225d.getClass();
        byte[] bArr = AbstractC0170c.f640a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(abstractC0222a.f797a);
        try {
            long mo530a = abstractC0222a.mo530a();
            synchronized (c0225d) {
                c0225d.m537b(abstractC0222a, mo530a);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (c0225d) {
                c0225d.m537b(abstractC0222a, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m537b(AbstractC0222a abstractC0222a, long j) {
        byte[] bArr = AbstractC0170c.f640a;
        C0224c c0224c = abstractC0222a.f799c;
        AbstractC1547i.m3502b(c0224c);
        if (c0224c.f806d != abstractC0222a) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z2 = c0224c.f808f;
        c0224c.f808f = false;
        c0224c.f806d = null;
        this.f816e.remove(c0224c);
        if (j != -1 && !z2 && !c0224c.f805c) {
            c0224c.m534d(abstractC0222a, j, true);
        }
        if (c0224c.f807e.isEmpty()) {
            return;
        }
        this.f817f.add(c0224c);
    }

    /* renamed from: c */
    public final AbstractC0222a m538c() {
        boolean z2;
        C0225d c0225d = this;
        byte[] bArr = AbstractC0170c.f640a;
        while (true) {
            ArrayList arrayList = c0225d.f817f;
            if (arrayList.isEmpty()) {
                return null;
            }
            C0031a c0031a = c0225d.f812a;
            long nanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long j = Long.MAX_VALUE;
            AbstractC0222a abstractC0222a = null;
            while (true) {
                if (!it.hasNext()) {
                    c0225d = this;
                    z2 = false;
                    break;
                }
                AbstractC0222a abstractC0222a2 = (AbstractC0222a) ((C0224c) it.next()).f807e.get(0);
                long max = Math.max(0L, abstractC0222a2.f800d - nanoTime);
                if (max > 0) {
                    j = Math.min(max, j);
                } else {
                    if (abstractC0222a != null) {
                        c0225d = this;
                        z2 = true;
                        break;
                    }
                    abstractC0222a = abstractC0222a2;
                }
            }
            ArrayList arrayList2 = c0225d.f816e;
            if (abstractC0222a != null) {
                byte[] bArr2 = AbstractC0170c.f640a;
                abstractC0222a.f800d = -1L;
                C0224c c0224c = abstractC0222a.f799c;
                AbstractC1547i.m3502b(c0224c);
                c0224c.f807e.remove(abstractC0222a);
                arrayList.remove(c0224c);
                c0224c.f806d = abstractC0222a;
                arrayList2.add(c0224c);
                if (z2 || (!c0225d.f814c && !arrayList.isEmpty())) {
                    RunnableC0181h runnableC0181h = c0225d.f818g;
                    AbstractC1547i.m3505e("runnable", runnableC0181h);
                    ((ThreadPoolExecutor) c0031a.f95c).execute(runnableC0181h);
                }
                return abstractC0222a;
            }
            if (c0225d.f814c) {
                if (j < c0225d.f815d - nanoTime) {
                    notify();
                }
                return null;
            }
            c0225d.f814c = true;
            c0225d.f815d = nanoTime + j;
            try {
                try {
                    long j3 = j / 1000000;
                    long j4 = j - (1000000 * j3);
                    if (j3 > 0 || j > 0) {
                        c0225d.wait(j3, (int) j4);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((C0224c) arrayList2.get(size)).m532b();
                    }
                    int i = -1;
                    for (int size2 = arrayList.size() - 1; i < size2; size2--) {
                        C0224c c0224c2 = (C0224c) arrayList.get(size2);
                        c0224c2.m532b();
                        if (c0224c2.f807e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                        i = -1;
                    }
                }
            } finally {
                c0225d.f814c = false;
            }
        }
    }

    /* renamed from: d */
    public final void m539d(C0224c c0224c) {
        AbstractC1547i.m3505e("taskQueue", c0224c);
        byte[] bArr = AbstractC0170c.f640a;
        if (c0224c.f806d == null) {
            boolean isEmpty = c0224c.f807e.isEmpty();
            ArrayList arrayList = this.f817f;
            if (isEmpty) {
                arrayList.remove(c0224c);
            } else {
                AbstractC1547i.m3505e("<this>", arrayList);
                if (!arrayList.contains(c0224c)) {
                    arrayList.add(c0224c);
                }
            }
        }
        boolean z2 = this.f814c;
        C0031a c0031a = this.f812a;
        if (z2) {
            notify();
            return;
        }
        RunnableC0181h runnableC0181h = this.f818g;
        AbstractC1547i.m3505e("runnable", runnableC0181h);
        ((ThreadPoolExecutor) c0031a.f95c).execute(runnableC0181h);
    }

    /* renamed from: e */
    public final C0224c m540e() {
        int i;
        synchronized (this) {
            i = this.f813b;
            this.f813b = i + 1;
        }
        return new C0224c(this, AbstractC0087a.m237j(i, "Q"));
    }
}
