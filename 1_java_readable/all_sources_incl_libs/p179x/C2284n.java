package p179x;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p127j0.C1501d;
import p164t.AbstractC2059a;
import p168u.C2177c;
import p176w.AbstractC2246j;
import p176w.C2240d;
import p176w.C2241e;

/* renamed from: x.n */
/* loaded from: classes.dex */
public final class C2284n {

    /* renamed from: f */
    public static int f7628f;

    /* renamed from: a */
    public ArrayList f7629a;

    /* renamed from: b */
    public int f7630b;

    /* renamed from: c */
    public int f7631c;

    /* renamed from: d */
    public ArrayList f7632d;

    /* renamed from: e */
    public int f7633e;

    /* renamed from: a */
    public final void m4786a(ArrayList arrayList) {
        int size = this.f7629a.size();
        if (this.f7633e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C2284n c2284n = (C2284n) arrayList.get(i);
                if (this.f7633e == c2284n.f7630b) {
                    m4788c(this.f7631c, c2284n);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: b */
    public final int m4787b(C2177c c2177c, int i) {
        int m4542n;
        int m4542n2;
        ArrayList arrayList = this.f7629a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C2241e c2241e = (C2241e) ((C2240d) arrayList.get(0)).f7379T;
        c2177c.m4561t();
        c2241e.mo4653b(c2177c, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((C2240d) arrayList.get(i3)).mo4653b(c2177c, false);
        }
        if (i == 0 && c2241e.f7449z0 > 0) {
            AbstractC2246j.m4725a(c2241e, c2177c, arrayList, 0);
        }
        if (i == 1 && c2241e.f7428A0 > 0) {
            AbstractC2246j.m4725a(c2241e, c2177c, arrayList, 1);
        }
        try {
            c2177c.m4557p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f7632d = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            C2240d c2240d = (C2240d) arrayList.get(i4);
            C1501d c1501d = new C1501d(23);
            new WeakReference(c2240d);
            C2177c.m4542n(c2240d.f7368I);
            C2177c.m4542n(c2240d.f7369J);
            C2177c.m4542n(c2240d.f7370K);
            C2177c.m4542n(c2240d.f7371L);
            C2177c.m4542n(c2240d.f7372M);
            this.f7632d.add(c1501d);
        }
        if (i == 0) {
            m4542n = C2177c.m4542n(c2241e.f7368I);
            m4542n2 = C2177c.m4542n(c2241e.f7370K);
            c2177c.m4561t();
        } else {
            m4542n = C2177c.m4542n(c2241e.f7369J);
            m4542n2 = C2177c.m4542n(c2241e.f7371L);
            c2177c.m4561t();
        }
        return m4542n2 - m4542n;
    }

    /* renamed from: c */
    public final void m4788c(int i, C2284n c2284n) {
        Iterator it = this.f7629a.iterator();
        while (it.hasNext()) {
            C2240d c2240d = (C2240d) it.next();
            ArrayList arrayList = c2284n.f7629a;
            if (!arrayList.contains(c2240d)) {
                arrayList.add(c2240d);
            }
            int i3 = c2284n.f7630b;
            if (i == 0) {
                c2240d.f7413n0 = i3;
            } else {
                c2240d.f7415o0 = i3;
            }
        }
        this.f7633e = c2284n.f7630b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f7631c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f7630b);
        sb.append("] <");
        String sb2 = sb.toString();
        Iterator it = this.f7629a.iterator();
        while (it.hasNext()) {
            sb2 = sb2 + " " + ((C2240d) it.next()).f7401h0;
        }
        return AbstractC2059a.m4317a(sb2, " >");
    }
}
