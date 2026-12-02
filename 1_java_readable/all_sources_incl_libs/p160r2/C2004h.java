package p160r2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p137l2.InterfaceC1649a;

/* renamed from: r2.h */
/* loaded from: classes.dex */
public final class C2004h implements Iterator, InterfaceC1170d, InterfaceC1649a {

    /* renamed from: b */
    public int f6716b;

    /* renamed from: c */
    public Object f6717c;

    /* renamed from: d */
    public Iterator f6718d;

    /* renamed from: e */
    public InterfaceC1170d f6719e;

    /* renamed from: a */
    public final RuntimeException m4230a() {
        int i = this.f6716b;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f6716b);
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return C1176j.f4007b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.f6716b;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw m4230a();
                }
                Iterator it = this.f6718d;
                AbstractC1547i.m3502b(it);
                if (it.hasNext()) {
                    this.f6716b = 2;
                    return true;
                }
                this.f6718d = null;
            }
            this.f6716b = 5;
            InterfaceC1170d interfaceC1170d = this.f6719e;
            AbstractC1547i.m3502b(interfaceC1170d);
            this.f6719e = null;
            interfaceC1170d.resumeWith(C0914j.f3069a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f6716b;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.f6716b = 1;
            Iterator it = this.f6718d;
            AbstractC1547i.m3502b(it);
            return it.next();
        }
        if (i != 3) {
            throw m4230a();
        }
        this.f6716b = 0;
        Object obj = this.f6717c;
        this.f6717c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        AbstractC0730a.m1569P(obj);
        this.f6716b = 4;
    }
}
