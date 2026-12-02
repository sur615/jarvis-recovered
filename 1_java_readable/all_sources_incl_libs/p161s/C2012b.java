package p161s;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: s.b */
/* loaded from: classes.dex */
public final class C2012b extends C2021k implements Map {

    /* renamed from: i */
    public C2011a f6727i;

    public C2012b(C2021k c2021k) {
        int i = c2021k.f6769d;
        m4251b(i);
        if (this.f6769d != 0) {
            for (int i3 = 0; i3 < i; i3++) {
                put(c2021k.m4256h(i3), c2021k.m4258j(i3));
            }
        } else if (i > 0) {
            System.arraycopy(c2021k.f6767b, 0, this.f6767b, 0, i);
            System.arraycopy(c2021k.f6768c, 0, this.f6768c, 0, i << 1);
            this.f6769d = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f6727i == null) {
            this.f6727i = new C2011a(0, this);
        }
        C2011a c2011a = this.f6727i;
        if (((C2018h) c2011a.f5375a) == null) {
            c2011a.f5375a = new C2018h(c2011a, 0);
        }
        return (C2018h) c2011a.f5375a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f6727i == null) {
            this.f6727i = new C2011a(0, this);
        }
        C2011a c2011a = this.f6727i;
        if (((C2018h) c2011a.f5376b) == null) {
            c2011a.f5376b = new C2018h(c2011a, 1);
        }
        return (C2018h) c2011a.f5376b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m4251b(map.size() + this.f6769d);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f6727i == null) {
            this.f6727i = new C2011a(0, this);
        }
        C2011a c2011a = this.f6727i;
        if (((C2020j) c2011a.f5377c) == null) {
            c2011a.f5377c = new C2020j(c2011a);
        }
        return (C2020j) c2011a.f5377c;
    }
}
