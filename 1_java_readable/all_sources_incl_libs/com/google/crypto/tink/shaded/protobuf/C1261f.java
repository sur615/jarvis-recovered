package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.f */
/* loaded from: classes.dex */
public final class C1261f implements Iterator {

    /* renamed from: b */
    public int f4507b = 0;

    /* renamed from: c */
    public final int f4508c;

    /* renamed from: d */
    public final /* synthetic */ C1267i f4509d;

    public C1261f(C1267i c1267i) {
        this.f4509d = c1267i;
        this.f4508c = c1267i.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4507b < this.f4508c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f4507b;
        if (i >= this.f4508c) {
            throw new NoSuchElementException();
        }
        this.f4507b = i + 1;
        return Byte.valueOf(this.f4509d.mo2842l(i));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
