package p088Y1;

import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;

/* renamed from: Y1.b */
/* loaded from: classes.dex */
public final class C0922b extends AbstractC0923c implements RandomAccess {

    /* renamed from: b */
    public final AbstractC0923c f3112b;

    /* renamed from: c */
    public final int f3113c;

    /* renamed from: d */
    public final int f3114d;

    public C0922b(AbstractC0923c abstractC0923c, int i, int i3) {
        AbstractC1547i.m3505e("list", abstractC0923c);
        this.f3112b = abstractC0923c;
        this.f3113c = i;
        AbstractC0415l.m964g(i, i3, abstractC0923c.mo1509f());
        this.f3114d = i3 - i;
    }

    @Override // p088Y1.AbstractC0923c
    /* renamed from: f */
    public final int mo1509f() {
        return this.f3114d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i3 = this.f3114d;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return this.f3112b.get(this.f3113c + i);
    }
}
