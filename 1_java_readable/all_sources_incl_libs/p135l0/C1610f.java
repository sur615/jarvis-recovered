package p135l0;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import p004B.C0031a;
import p019E2.C0197c;
import p020F.RunnableC0211n;
import p041L.ExecutorC0422e;

/* renamed from: l0.f */
/* loaded from: classes.dex */
public final class C1610f {

    /* renamed from: h */
    public static final ExecutorC0422e f5734h = new ExecutorC0422e();

    /* renamed from: a */
    public final C0031a f5735a;

    /* renamed from: b */
    public final C0197c f5736b;

    /* renamed from: e */
    public List f5739e;

    /* renamed from: g */
    public int f5741g;

    /* renamed from: d */
    public final CopyOnWriteArrayList f5738d = new CopyOnWriteArrayList();

    /* renamed from: f */
    public List f5740f = Collections.emptyList();

    /* renamed from: c */
    public final ExecutorC0422e f5737c = f5734h;

    public C1610f(C0031a c0031a, C0197c c0197c) {
        this.f5735a = c0031a;
        this.f5736b = c0197c;
    }

    /* renamed from: a */
    public final void m3650a(RunnableC0211n runnableC0211n) {
        Iterator it = this.f5738d.iterator();
        while (it.hasNext()) {
            ((C1581G) it.next()).f5653a.getClass();
        }
        if (runnableC0211n != null) {
            runnableC0211n.run();
        }
    }

    /* renamed from: b */
    public final void m3651b(List list, RunnableC0211n runnableC0211n) {
        int i = this.f5741g + 1;
        this.f5741g = i;
        List list2 = this.f5739e;
        if (list == list2) {
            if (runnableC0211n != null) {
                runnableC0211n.run();
                return;
            }
            return;
        }
        C0031a c0031a = this.f5735a;
        if (list == null) {
            int size = list2.size();
            this.f5739e = null;
            this.f5740f = Collections.emptyList();
            c0031a.m106u(0, size);
            m3650a(runnableC0211n);
            return;
        }
        if (list2 != null) {
            ((ExecutorService) this.f5736b.f709c).execute(new RunnableC1608e(this, list2, list, i, runnableC0211n));
            return;
        }
        this.f5739e = list;
        this.f5740f = Collections.unmodifiableList(list);
        c0031a.m104s(0, list.size());
        m3650a(runnableC0211n);
    }
}
