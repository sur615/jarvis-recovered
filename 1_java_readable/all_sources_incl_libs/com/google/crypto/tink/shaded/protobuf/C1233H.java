package com.google.crypto.tink.shaded.protobuf;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p040K2.AbstractC0415l;

/* renamed from: com.google.crypto.tink.shaded.protobuf.H */
/* loaded from: classes.dex */
public final class C1233H extends AbstractC1253b implements InterfaceC1234I, RandomAccess {

    /* renamed from: c */
    public final ArrayList f4458c;

    static {
        new C1233H(10).f4491b = false;
    }

    public C1233H(int i) {
        this(new ArrayList(i));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: a */
    public final InterfaceC1234I mo2683a() {
        return this.f4491b ? new C1276m0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m2782f();
        this.f4458c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f4458c.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: b */
    public final Object mo2684b(int i) {
        return this.f4458c.get(i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1228C
    /* renamed from: c */
    public final InterfaceC1228C mo2673c(int i) {
        ArrayList arrayList = this.f4458c;
        if (i < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new C1233H(arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m2782f();
        this.f4458c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: d */
    public final List mo2685d() {
        return Collections.unmodifiableList(this.f4458c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1234I
    /* renamed from: e */
    public final void mo2686e(AbstractC1269j abstractC1269j) {
        m2782f();
        this.f4458c.add(abstractC1269j);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.f4458c;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1269j) {
            AbstractC1269j abstractC1269j = (AbstractC1269j) obj;
            abstractC1269j.getClass();
            Charset charset = AbstractC1229D.f4444a;
            if (abstractC1269j.size() == 0) {
                str = GeminiConstants.RELEASE_API_KEY;
            } else {
                C1267i c1267i = (C1267i) abstractC1269j;
                str = new String(c1267i.f4517e, c1267i.mo2841k(), c1267i.size(), charset);
            }
            C1267i c1267i2 = (C1267i) abstractC1269j;
            int mo2841k = c1267i2.mo2841k();
            if (AbstractC1292u0.f4575a.mo1005t0(mo2841k, c1267i2.size() + mo2841k, c1267i2.f4517e) == 0) {
                arrayList.set(i, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC1229D.f4444a);
            AbstractC0415l abstractC0415l = AbstractC1292u0.f4575a;
            if (AbstractC1292u0.f4575a.mo1005t0(0, bArr.length, bArr) == 0) {
                arrayList.set(i, str);
            }
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m2782f();
        Object remove = this.f4458c.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof AbstractC1269j)) {
            return new String((byte[]) remove, AbstractC1229D.f4444a);
        }
        AbstractC1269j abstractC1269j = (AbstractC1269j) remove;
        abstractC1269j.getClass();
        Charset charset = AbstractC1229D.f4444a;
        if (abstractC1269j.size() == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        C1267i c1267i = (C1267i) abstractC1269j;
        return new String(c1267i.f4517e, c1267i.mo2841k(), c1267i.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m2782f();
        Object obj2 = this.f4458c.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC1269j)) {
            return new String((byte[]) obj2, AbstractC1229D.f4444a);
        }
        AbstractC1269j abstractC1269j = (AbstractC1269j) obj2;
        abstractC1269j.getClass();
        Charset charset = AbstractC1229D.f4444a;
        if (abstractC1269j.size() == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        C1267i c1267i = (C1267i) abstractC1269j;
        return new String(c1267i.f4517e, c1267i.mo2841k(), c1267i.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4458c.size();
    }

    public C1233H(ArrayList arrayList) {
        this.f4458c = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m2782f();
        if (collection instanceof InterfaceC1234I) {
            collection = ((InterfaceC1234I) collection).mo2685d();
        }
        boolean addAll = this.f4458c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
