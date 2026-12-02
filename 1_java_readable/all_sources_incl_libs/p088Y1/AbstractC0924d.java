package p088Y1;

import java.util.AbstractList;
import java.util.List;
import p137l2.InterfaceC1649a;

/* renamed from: Y1.d */
/* loaded from: classes.dex */
public abstract class AbstractC0924d extends AbstractList implements List, InterfaceC1649a {
    /* renamed from: f */
    public abstract int mo1887f();

    /* renamed from: g */
    public abstract Object mo1888g(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return mo1888g(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo1887f();
    }
}
