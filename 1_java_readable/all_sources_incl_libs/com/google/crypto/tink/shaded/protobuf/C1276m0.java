package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* loaded from: classes.dex */
public final class C1276m0 extends AbstractList implements InterfaceC1234I, RandomAccess {

    /* renamed from: b */
    public final C1233H f4548b;

    public C1276m0(C1233H c1233h) {
        this.f4548b = c1233h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: a */
    public final InterfaceC1234I mo2683a() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: b */
    public final Object mo2684b(int i) {
        return this.f4548b.f4458c.get(i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: d */
    public final List mo2685d() {
        return Collections.unmodifiableList(this.f4548b.f4458c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: e */
    public final void mo2686e(AbstractC1269j abstractC1269j) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f4548b.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C1274l0 c1274l0 = new C1274l0();
        c1274l0.f4543b = this.f4548b.iterator();
        return c1274l0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C1272k0 c1272k0 = new C1272k0();
        c1272k0.f4534b = this.f4548b.listIterator(i);
        return c1272k0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4548b.size();
    }
}
