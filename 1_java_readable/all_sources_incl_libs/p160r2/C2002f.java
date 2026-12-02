package p160r2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p126i2.C1495g;
import p137l2.InterfaceC1649a;

/* renamed from: r2.f */
/* loaded from: classes.dex */
public final class C2002f implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f6712b;

    /* renamed from: c */
    public int f6713c;

    /* renamed from: d */
    public Object f6714d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2003g f6715e;

    public C2002f(C2009m c2009m) {
        this.f6712b = 1;
        this.f6715e = c2009m;
        this.f6714d = c2009m.f6721a.iterator();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, k2.l] */
    /* JADX WARN: Type inference failed for: r0v8, types: [k2.a, kotlin.jvm.internal.j] */
    /* renamed from: a */
    public void m4229a() {
        Object invoke;
        int i = this.f6713c;
        C1495g c1495g = (C1495g) this.f6715e;
        if (i == -2) {
            invoke = ((AbstractC1548j) c1495g.f5473b).invoke();
        } else {
            ?? r02 = c1495g.f5474c;
            Object obj = this.f6714d;
            AbstractC1547i.m3502b(obj);
            invoke = r02.invoke(obj);
        }
        this.f6714d = invoke;
        this.f6713c = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2009m c2009m;
        Iterator it;
        switch (this.f6712b) {
            case 0:
                if (this.f6713c < 0) {
                    m4229a();
                }
                return this.f6713c == 1;
        }
        while (true) {
            int i = this.f6713c;
            c2009m = (C2009m) this.f6715e;
            int i3 = c2009m.f6722b;
            it = (Iterator) this.f6714d;
            if (i < i3 && it.hasNext()) {
                it.next();
                this.f6713c++;
            }
        }
        return this.f6713c < c2009m.f6723c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C2009m c2009m;
        Iterator it;
        switch (this.f6712b) {
            case 0:
                if (this.f6713c < 0) {
                    m4229a();
                }
                if (this.f6713c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f6714d;
                AbstractC1547i.m3503c("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj);
                this.f6713c = -1;
                return obj;
        }
        while (true) {
            int i = this.f6713c;
            c2009m = (C2009m) this.f6715e;
            int i3 = c2009m.f6722b;
            it = (Iterator) this.f6714d;
            if (i < i3 && it.hasNext()) {
                it.next();
                this.f6713c++;
            }
        }
        int i4 = this.f6713c;
        if (i4 >= c2009m.f6723c) {
            throw new NoSuchElementException();
        }
        this.f6713c = i4 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6712b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C2002f(C1495g c1495g) {
        this.f6712b = 0;
        this.f6715e = c1495g;
        this.f6713c = -2;
    }
}
