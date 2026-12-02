package androidx.lifecycle;

import kotlin.jvm.internal.C1542d;
import p040K2.AbstractC0415l;
import p117g0.C1402c;

/* renamed from: androidx.lifecycle.f0 */
/* loaded from: classes.dex */
public interface InterfaceC1036f0 {
    /* renamed from: a */
    default AbstractC1032d0 mo2222a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* renamed from: b */
    default AbstractC1032d0 mo2210b(Class cls, C1402c c1402c) {
        return mo2222a(cls);
    }

    /* renamed from: c */
    default AbstractC1032d0 mo2232c(C1542d c1542d, C1402c c1402c) {
        return mo2210b(AbstractC0415l.m963f0(c1542d), c1402c);
    }
}
