package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.crypto.tink.shaded.protobuf.P */
/* loaded from: classes.dex */
public final class C1241P extends LinkedHashMap {

    /* renamed from: c */
    public static final C1241P f4465c;

    /* renamed from: b */
    public boolean f4466b = true;

    static {
        C1241P c1241p = new C1241P();
        f4465c = c1241p;
        c1241p.f4466b = false;
    }

    /* renamed from: a */
    public static int m2712a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC1227B) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = AbstractC1229D.f4444a;
        int length = bArr.length;
        for (byte b3 : bArr) {
            length = (length * 31) + b3;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /* renamed from: b */
    public final void m2713b() {
        if (!this.f4466b) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final C1241P m2714c() {
        if (isEmpty()) {
            return new C1241P();
        }
        C1241P c1241p = new C1241P(this);
        c1241p.f4466b = true;
        return c1241p;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m2713b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005d  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z2;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this != map) {
            if (size() == map.size()) {
                for (Map.Entry entry : entrySet()) {
                    if (map.containsKey(entry.getKey())) {
                        Object value = entry.getValue();
                        Object obj2 = map.get(entry.getKey());
                        if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                        }
                    }
                }
            }
            z2 = false;
            return !z2;
        }
        z2 = true;
        if (!z2) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = 0;
        for (Map.Entry entry : entrySet()) {
            i += m2712a(entry.getValue()) ^ m2712a(entry.getKey());
        }
        return i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2713b();
        Charset charset = AbstractC1229D.f4444a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m2713b();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC1229D.f4444a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m2713b();
        return super.remove(obj);
    }
}
