package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1542d;
import p040K2.AbstractC0415l;
import p117g0.C1402c;

/* renamed from: androidx.lifecycle.g0 */
/* loaded from: classes.dex */
public class C1038g0 implements InterfaceC1036f0 {

    /* renamed from: a */
    public static C1038g0 f3655a;

    @Override // androidx.lifecycle.InterfaceC1036f0
    /* renamed from: a */
    public AbstractC1032d0 mo2222a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            AbstractC1547i.m3504d("{\n            modelClass…).newInstance()\n        }", newInstance);
            return (AbstractC1032d0) newInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1036f0
    /* renamed from: b */
    public AbstractC1032d0 mo2210b(Class cls, C1402c c1402c) {
        return mo2222a(cls);
    }

    @Override // androidx.lifecycle.InterfaceC1036f0
    /* renamed from: c */
    public final AbstractC1032d0 mo2232c(C1542d c1542d, C1402c c1402c) {
        return mo2210b(AbstractC0415l.m963f0(c1542d), c1402c);
    }
}
