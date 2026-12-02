package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c0 */
/* loaded from: classes.dex */
public final class C1256c0 {

    /* renamed from: c */
    public static final C1256c0 f4494c = new C1256c0();

    /* renamed from: b */
    public final ConcurrentHashMap f4496b = new ConcurrentHashMap();

    /* renamed from: a */
    public final C1240O f4495a = new C1240O();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.crypto.tink.shaded.protobuf.X] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.crypto.tink.shaded.protobuf.X] */
    /* renamed from: a */
    public final InterfaceC1262f0 m2785a(Class cls) {
        C1247W m2725C;
        C1247W c1247w;
        Class cls2;
        AbstractC1229D.m2674a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.f4496b;
        InterfaceC1262f0 interfaceC1262f0 = (InterfaceC1262f0) concurrentHashMap.get(cls);
        if (interfaceC1262f0 != null) {
            return interfaceC1262f0;
        }
        C1240O c1240o = this.f4495a;
        c1240o.getClass();
        Class cls3 = AbstractC1264g0.f4511a;
        if (!AbstractC1297z.class.isAssignableFrom(cls) && (cls2 = AbstractC1264g0.f4511a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C1260e0 mo2694b = ((C1239N) c1240o.f4464a).mo2694b(cls);
        if ((mo2694b.f4506d & 2) == 2) {
            boolean isAssignableFrom = AbstractC1297z.class.isAssignableFrom(cls);
            AbstractC1251a abstractC1251a = mo2694b.f4503a;
            if (isAssignableFrom) {
                c1247w = new C1248X(AbstractC1264g0.f4514d, AbstractC1289t.f4568a, abstractC1251a);
            } else {
                C1270j0 c1270j0 = AbstractC1264g0.f4512b;
                C1287s c1287s = AbstractC1289t.f4569b;
                if (c1287s == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                c1247w = new C1248X(c1270j0, c1287s, abstractC1251a);
            }
            m2725C = c1247w;
        } else if (AbstractC1297z.class.isAssignableFrom(cls)) {
            m2725C = mo2694b.m2791d() == 1 ? C1247W.m2725C(mo2694b, AbstractC1250Z.f4490b, AbstractC1237L.f4461b, AbstractC1264g0.f4514d, AbstractC1289t.f4568a, AbstractC1243S.f4468b) : C1247W.m2725C(mo2694b, AbstractC1250Z.f4490b, AbstractC1237L.f4461b, AbstractC1264g0.f4514d, null, AbstractC1243S.f4468b);
        } else if (mo2694b.m2791d() == 1) {
            C1249Y c1249y = AbstractC1250Z.f4489a;
            C1235J c1235j = AbstractC1237L.f4460a;
            C1270j0 c1270j02 = AbstractC1264g0.f4512b;
            C1287s c1287s2 = AbstractC1289t.f4569b;
            if (c1287s2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            m2725C = C1247W.m2725C(mo2694b, c1249y, c1235j, c1270j02, c1287s2, AbstractC1243S.f4467a);
        } else {
            m2725C = C1247W.m2725C(mo2694b, AbstractC1250Z.f4489a, AbstractC1237L.f4460a, AbstractC1264g0.f4513c, null, AbstractC1243S.f4467a);
        }
        InterfaceC1262f0 interfaceC1262f02 = (InterfaceC1262f0) concurrentHashMap.putIfAbsent(cls, m2725C);
        return interfaceC1262f02 != null ? interfaceC1262f02 : m2725C;
    }
}
