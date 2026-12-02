package androidx.lifecycle;

import java.util.HashMap;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1542d;
import p026G1.C0247h;
import p117g0.AbstractC1401b;
import p117g0.C1400a;

/* renamed from: androidx.lifecycle.J */
/* loaded from: classes.dex */
public final class C1009J {

    /* renamed from: a */
    public final Object f3573a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1009J(C1040h0 c1040h0, InterfaceC1036f0 interfaceC1036f0) {
        this(c1040h0, interfaceC1036f0, C1400a.f5129b);
        AbstractC1547i.m3505e("store", c1040h0);
    }

    /* renamed from: a */
    public AbstractC1032d0 m2201a(C1542d c1542d) {
        String str;
        Class cls = c1542d.f5530b;
        AbstractC1547i.m3505e("jClass", cls);
        String str2 = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean isArray = cls.isArray();
            HashMap hashMap = C1542d.f5528d;
            if (isArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                    str2 = str.concat("Array");
                }
                if (str2 == null) {
                    str2 = "kotlin.Array";
                }
            } else {
                str2 = (String) hashMap.get(cls.getName());
                if (str2 == null) {
                    str2 = cls.getCanonicalName();
                }
            }
        }
        if (str2 != null) {
            return ((C0247h) this.f3573a).m606q(c1542d, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str2));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public C1009J(C1040h0 c1040h0, InterfaceC1036f0 interfaceC1036f0, AbstractC1401b abstractC1401b) {
        AbstractC1547i.m3505e("store", c1040h0);
        AbstractC1547i.m3505e("defaultCreationExtras", abstractC1401b);
        this.f3573a = new C0247h(c1040h0, interfaceC1036f0, abstractC1401b);
    }

    public C1009J(C1010K c1010k) {
        this.f3573a = c1010k;
    }
}
