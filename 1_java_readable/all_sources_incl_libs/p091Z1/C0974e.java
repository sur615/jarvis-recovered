package p091Z1;

import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p137l2.InterfaceC1649a;

/* renamed from: Z1.e */
/* loaded from: classes.dex */
public final class C0974e implements Map.Entry, InterfaceC1649a {

    /* renamed from: b */
    public final C0975f f3206b;

    /* renamed from: c */
    public final int f3207c;

    public C0974e(C0975f c0975f, int i) {
        AbstractC1547i.m3505e("map", c0975f);
        this.f3206b = c0975f;
        this.f3207c = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC1547i.m3501a(entry.getKey(), getKey()) && AbstractC1547i.m3501a(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3206b.f3209b[this.f3207c];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f3206b.f3210c;
        AbstractC1547i.m3502b(objArr);
        return objArr[this.f3207c];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0975f c0975f = this.f3206b;
        c0975f.m2008c();
        Object[] objArr = c0975f.f3210c;
        if (objArr == null) {
            int length = c0975f.f3209b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            c0975f.f3210c = objArr;
        }
        int i = this.f3207c;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
