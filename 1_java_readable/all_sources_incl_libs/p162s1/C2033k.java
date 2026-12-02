package p162s1;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import p151p1.C1938g;
import p159r1.InterfaceC1988n;
import p164t.AbstractC2059a;
import p170u1.AbstractC2200d;
import p181x1.C2293a;

/* renamed from: s1.k */
/* loaded from: classes.dex */
public final class C2033k extends AbstractC2032j {

    /* renamed from: b */
    public final InterfaceC1988n f6807b;

    public C2033k(InterfaceC1988n interfaceC1988n, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f6807b = interfaceC1988n;
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: c */
    public final Object mo4267c() {
        return this.f6807b.mo1972i();
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: d */
    public final Object mo4268d(Object obj) {
        return obj;
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: e */
    public final void mo4269e(Object obj, C2293a c2293a, C2031i c2031i) {
        Object mo4183a = c2031i.f6801i.mo4183a(c2293a);
        if (mo4183a == null && c2031i.f6804l) {
            return;
        }
        Field field = c2031i.f6794b;
        if (c2031i.f6798f) {
            C2035m.m4270b(obj, field);
        } else if (c2031i.f6805m) {
            throw new C1938g(AbstractC2059a.m4321e("Cannot set value of 'static final' ", AbstractC2200d.m4586d(field, false)));
        }
        field.set(obj, mo4183a);
    }
}
