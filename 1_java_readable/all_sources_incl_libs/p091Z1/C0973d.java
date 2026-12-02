package p091Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p055P.AbstractC0507B;
import p137l2.InterfaceC1649a;

/* renamed from: Z1.d */
/* loaded from: classes.dex */
public final class C0973d extends AbstractC0507B implements Iterator, InterfaceC1649a {

    /* renamed from: f */
    public final /* synthetic */ int f3205f;

    public C0973d(C0975f c0975f, int i) {
        this.f3205f = i;
        AbstractC1547i.m3505e("map", c0975f);
        this.f1907e = c0975f;
        this.f1905c = -1;
        this.f1906d = c0975f.f3216i;
        m1136e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3205f) {
            case 0:
                m1133b();
                int i = this.f1904b;
                C0975f c0975f = (C0975f) this.f1907e;
                if (i >= c0975f.f3214g) {
                    throw new NoSuchElementException();
                }
                this.f1904b = i + 1;
                this.f1905c = i;
                C0974e c0974e = new C0974e(c0975f, i);
                m1136e();
                return c0974e;
            case 1:
                m1133b();
                int i3 = this.f1904b;
                C0975f c0975f2 = (C0975f) this.f1907e;
                if (i3 >= c0975f2.f3214g) {
                    throw new NoSuchElementException();
                }
                this.f1904b = i3 + 1;
                this.f1905c = i3;
                Object obj = c0975f2.f3209b[i3];
                m1136e();
                return obj;
            default:
                m1133b();
                int i4 = this.f1904b;
                C0975f c0975f3 = (C0975f) this.f1907e;
                if (i4 >= c0975f3.f3214g) {
                    throw new NoSuchElementException();
                }
                this.f1904b = i4 + 1;
                this.f1905c = i4;
                Object[] objArr = c0975f3.f3210c;
                AbstractC1547i.m3502b(objArr);
                Object obj2 = objArr[this.f1905c];
                m1136e();
                return obj2;
        }
    }
}
