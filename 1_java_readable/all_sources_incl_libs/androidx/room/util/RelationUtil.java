package androidx.room.util;

import androidx.room.RoomDatabase;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1528l;
import p161s.C2012b;
import p161s.C2015e;

/* loaded from: classes.dex */
public final class RelationUtil {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void recursiveFetchArrayMap(C2012b c2012b, boolean z2, InterfaceC1528l interfaceC1528l) {
        AbstractC1547i.m3505e("map", c2012b);
        AbstractC1547i.m3505e("fetchBlock", interfaceC1528l);
        C2012b c2012b2 = new C2012b();
        c2012b2.m4250a(RoomDatabase.MAX_BIND_PARAMETER_CNT);
        c2012b2.f6769d = 0;
        int i = c2012b.f6769d;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (z2) {
                c2012b2.put(c2012b.m4256h(i3), c2012b.m4258j(i3));
            } else {
                c2012b2.put(c2012b.m4256h(i3), null);
            }
            i3++;
            i4++;
            if (i4 == 999) {
                interfaceC1528l.invoke(c2012b2);
                if (!z2) {
                    c2012b.putAll(c2012b2);
                }
                c2012b2.clear();
                i4 = 0;
            }
        }
        if (i4 > 0) {
            interfaceC1528l.invoke(c2012b2);
            if (z2) {
                return;
            }
            c2012b.putAll(c2012b2);
        }
    }

    public static final <K, V> void recursiveFetchHashMap(HashMap<K, V> hashMap, boolean z2, InterfaceC1528l interfaceC1528l) {
        int i;
        AbstractC1547i.m3505e("map", hashMap);
        AbstractC1547i.m3505e("fetchBlock", interfaceC1528l);
        HashMap hashMap2 = new HashMap(RoomDatabase.MAX_BIND_PARAMETER_CNT);
        loop0: while (true) {
            i = 0;
            for (K k3 : hashMap.keySet()) {
                if (z2) {
                    AbstractC1547i.m3504d("key", k3);
                    hashMap2.put(k3, hashMap.get(k3));
                } else {
                    AbstractC1547i.m3504d("key", k3);
                    hashMap2.put(k3, null);
                }
                i++;
                if (i == 999) {
                    interfaceC1528l.invoke(hashMap2);
                    if (!z2) {
                        hashMap.putAll(hashMap2);
                    }
                    hashMap2.clear();
                }
            }
            break loop0;
        }
        if (i > 0) {
            interfaceC1528l.invoke(hashMap2);
            if (z2) {
                return;
            }
            hashMap.putAll(hashMap2);
        }
    }

    public static final <V> void recursiveFetchLongSparseArray(C2015e c2015e, boolean z2, InterfaceC1528l interfaceC1528l) {
        AbstractC1547i.m3505e("map", c2015e);
        AbstractC1547i.m3505e("fetchBlock", interfaceC1528l);
        C2015e c2015e2 = new C2015e(RoomDatabase.MAX_BIND_PARAMETER_CNT);
        int m4245f = c2015e.m4245f();
        int i = 0;
        int i3 = 0;
        while (i < m4245f) {
            if (z2) {
                c2015e2.m4244e(c2015e.m4243d(i), c2015e.m4246g(i));
            } else {
                c2015e2.m4244e(c2015e.m4243d(i), null);
            }
            i++;
            i3++;
            if (i3 == 999) {
                interfaceC1528l.invoke(c2015e2);
                if (!z2) {
                    int m4245f2 = c2015e2.m4245f();
                    for (int i4 = 0; i4 < m4245f2; i4++) {
                        c2015e.m4244e(c2015e2.m4243d(i4), c2015e2.m4246g(i4));
                    }
                }
                c2015e2.m4240a();
                i3 = 0;
            }
        }
        if (i3 > 0) {
            interfaceC1528l.invoke(c2015e2);
            if (z2) {
                return;
            }
            int m4245f3 = c2015e2.m4245f();
            for (int i5 = 0; i5 < m4245f3; i5++) {
                c2015e.m4244e(c2015e2.m4243d(i5), c2015e2.m4246g(i5));
            }
        }
    }
}
