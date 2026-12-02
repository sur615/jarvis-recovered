package p023F2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p015D2.AbstractC0170c;
import p075U0.C0752e;
import p092a.AbstractC0979a;

/* renamed from: F2.c */
/* loaded from: classes.dex */
public final class C0224c {

    /* renamed from: a */
    public final C0225d f803a;

    /* renamed from: b */
    public final String f804b;

    /* renamed from: c */
    public boolean f805c;

    /* renamed from: d */
    public AbstractC0222a f806d;

    /* renamed from: e */
    public final ArrayList f807e;

    /* renamed from: f */
    public boolean f808f;

    public C0224c(C0225d c0225d, String str) {
        AbstractC1547i.m3505e("taskRunner", c0225d);
        AbstractC1547i.m3505e("name", str);
        this.f803a = c0225d;
        this.f804b = str;
        this.f807e = new ArrayList();
    }

    /* renamed from: a */
    public final void m531a() {
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (this.f803a) {
            if (m532b()) {
                this.f803a.m539d(this);
            }
        }
    }

    /* renamed from: b */
    public final boolean m532b() {
        AbstractC0222a abstractC0222a = this.f806d;
        if (abstractC0222a != null && abstractC0222a.f798b) {
            this.f808f = true;
        }
        ArrayList arrayList = this.f807e;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC0222a) arrayList.get(size)).f798b) {
                AbstractC0222a abstractC0222a2 = (AbstractC0222a) arrayList.get(size);
                C0752e c0752e = C0225d.f809h;
                if (C0225d.f811j.isLoggable(Level.FINE)) {
                    AbstractC0979a.m2043f(abstractC0222a2, this, "canceled");
                }
                arrayList.remove(size);
                z2 = true;
            }
        }
        return z2;
    }

    /* renamed from: c */
    public final void m533c(AbstractC0222a abstractC0222a, long j) {
        AbstractC1547i.m3505e("task", abstractC0222a);
        synchronized (this.f803a) {
            if (!this.f805c) {
                if (m534d(abstractC0222a, j, false)) {
                    this.f803a.m539d(this);
                }
            } else if (abstractC0222a.f798b) {
                C0752e c0752e = C0225d.f809h;
                if (C0225d.f811j.isLoggable(Level.FINE)) {
                    AbstractC0979a.m2043f(abstractC0222a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                C0752e c0752e2 = C0225d.f809h;
                if (C0225d.f811j.isLoggable(Level.FINE)) {
                    AbstractC0979a.m2043f(abstractC0222a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: d */
    public final boolean m534d(AbstractC0222a abstractC0222a, long j, boolean z2) {
        AbstractC1547i.m3505e("task", abstractC0222a);
        C0224c c0224c = abstractC0222a.f799c;
        if (c0224c != this) {
            if (c0224c != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            abstractC0222a.f799c = this;
        }
        C0031a c0031a = this.f803a.f812a;
        long nanoTime = System.nanoTime();
        long j3 = nanoTime + j;
        ArrayList arrayList = this.f807e;
        int indexOf = arrayList.indexOf(abstractC0222a);
        if (indexOf != -1) {
            if (abstractC0222a.f800d <= j3) {
                C0752e c0752e = C0225d.f809h;
                if (C0225d.f811j.isLoggable(Level.FINE)) {
                    AbstractC0979a.m2043f(abstractC0222a, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        abstractC0222a.f800d = j3;
        C0752e c0752e2 = C0225d.f809h;
        if (C0225d.f811j.isLoggable(Level.FINE)) {
            AbstractC0979a.m2043f(abstractC0222a, this, z2 ? "run again after ".concat(AbstractC0979a.m2059v(j3 - nanoTime)) : "scheduled after ".concat(AbstractC0979a.m2059v(j3 - nanoTime)));
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((AbstractC0222a) it.next()).f800d - nanoTime > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = arrayList.size();
        }
        arrayList.add(i, abstractC0222a);
        return i == 0;
    }

    /* renamed from: e */
    public final void m535e() {
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (this.f803a) {
            this.f805c = true;
            if (m532b()) {
                this.f803a.m539d(this);
            }
        }
    }

    public final String toString() {
        return this.f804b;
    }
}
