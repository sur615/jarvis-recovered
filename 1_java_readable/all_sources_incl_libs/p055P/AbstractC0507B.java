package p055P;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import p075U0.C0752e;
import p091Z1.C0975f;

/* renamed from: P.B */
/* loaded from: classes.dex */
public abstract class AbstractC0507B {

    /* renamed from: b */
    public int f1904b;

    /* renamed from: c */
    public int f1905c;

    /* renamed from: d */
    public int f1906d;

    /* renamed from: e */
    public Object f1907e;

    public AbstractC0507B() {
        if (C0752e.f2462b == null) {
            C0752e.f2462b = new C0752e();
        }
    }

    /* renamed from: a */
    public int m1132a(int i) {
        if (i < this.f1906d) {
            return ((ByteBuffer) this.f1907e).getShort(this.f1905c + i);
        }
        return 0;
    }

    /* renamed from: b */
    public void m1133b() {
        if (((C0975f) this.f1907e).f3216i != this.f1906d) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public abstract Object mo1134c(View view);

    /* renamed from: d */
    public abstract void mo1135d(View view, Object obj);

    /* renamed from: e */
    public void m1136e() {
        while (true) {
            int i = this.f1904b;
            C0975f c0975f = (C0975f) this.f1907e;
            if (i >= c0975f.f3214g || c0975f.f3211d[i] >= 0) {
                return;
            } else {
                this.f1904b = i + 1;
            }
        }
    }

    /* renamed from: f */
    public void m1137f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f1905c) {
            mo1135d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f1905c) {
            tag = mo1134c(view);
        } else {
            tag = view.getTag(this.f1904b);
            if (!((Class) this.f1907e).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo1138g(tag, obj)) {
            View.AccessibilityDelegate m1215c = AbstractC0521P.m1215c(view);
            C0533b c0533b = m1215c == null ? null : m1215c instanceof C0531a ? ((C0531a) m1215c).f1931a : new C0533b(m1215c);
            if (c0533b == null) {
                c0533b = new C0533b();
            }
            AbstractC0521P.m1224l(view, c0533b);
            view.setTag(this.f1904b, obj);
            AbstractC0521P.m1219g(view, this.f1906d);
        }
    }

    /* renamed from: g */
    public abstract boolean mo1138g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f1904b < ((C0975f) this.f1907e).f3214g;
    }

    public void remove() {
        m1133b();
        if (this.f1905c == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        C0975f c0975f = (C0975f) this.f1907e;
        c0975f.m2008c();
        c0975f.m2017l(this.f1905c);
        this.f1905c = -1;
        this.f1906d = c0975f.f3216i;
    }
}
