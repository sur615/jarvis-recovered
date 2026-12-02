package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.crypto.tink.shaded.protobuf.J */
/* loaded from: classes.dex */
public final class C1235J extends AbstractC1237L {

    /* renamed from: c */
    public static final Class f4459c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static List m2687d(int i, long j, Object obj) {
        C1233H c1233h;
        List list = (List) AbstractC1286r0.f4562c.m2948i(j, obj);
        if (list.isEmpty()) {
            List c1233h2 = list instanceof InterfaceC1234I ? new C1233H(i) : ((list instanceof InterfaceC1254b0) && (list instanceof InterfaceC1228C)) ? ((InterfaceC1228C) list).mo2673c(i) : new ArrayList(i);
            AbstractC1286r0.m2975v(j, obj, c1233h2);
            return c1233h2;
        }
        if (f4459c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            AbstractC1286r0.m2975v(j, obj, arrayList);
            c1233h = arrayList;
        } else {
            if (!(list instanceof C1276m0)) {
                if (!(list instanceof InterfaceC1254b0) || !(list instanceof InterfaceC1228C)) {
                    return list;
                }
                InterfaceC1228C interfaceC1228C = (InterfaceC1228C) list;
                if (((AbstractC1253b) interfaceC1228C).f4491b) {
                    return list;
                }
                InterfaceC1228C mo2673c = interfaceC1228C.mo2673c(list.size() + i);
                AbstractC1286r0.m2975v(j, obj, mo2673c);
                return mo2673c;
            }
            C1233H c1233h3 = new C1233H(list.size() + i);
            c1233h3.addAll((C1276m0) list);
            AbstractC1286r0.m2975v(j, obj, c1233h3);
            c1233h = c1233h3;
        }
        return c1233h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: a */
    public final void mo2688a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) AbstractC1286r0.f4562c.m2948i(j, obj);
        if (list instanceof InterfaceC1234I) {
            unmodifiableList = ((InterfaceC1234I) list).mo2683a();
        } else {
            if (f4459c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC1254b0) && (list instanceof InterfaceC1228C)) {
                AbstractC1253b abstractC1253b = (AbstractC1253b) ((InterfaceC1228C) list);
                if (abstractC1253b.f4491b) {
                    abstractC1253b.f4491b = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC1286r0.m2975v(j, obj, unmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: b */
    public final void mo2689b(long j, Object obj, Object obj2) {
        List list = (List) AbstractC1286r0.f4562c.m2948i(j, obj2);
        List m2687d = m2687d(list.size(), j, obj);
        int size = m2687d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            m2687d.addAll(list);
        }
        if (size > 0) {
            list = m2687d;
        }
        AbstractC1286r0.m2975v(j, obj, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: c */
    public final List mo2690c(long j, Object obj) {
        return m2687d(10, j, obj);
    }
}
