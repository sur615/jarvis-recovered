package com.google.crypto.tink.shaded.protobuf;

import java.util.ListIterator;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k0 */
/* loaded from: classes.dex */
public final class C1272k0 implements ListIterator {

    /* renamed from: b */
    public ListIterator f4534b;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4534b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4534b.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f4534b.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4534b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f4534b.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4534b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
