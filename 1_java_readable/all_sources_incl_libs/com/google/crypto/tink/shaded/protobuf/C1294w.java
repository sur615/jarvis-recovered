package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* loaded from: classes.dex */
public final class C1294w implements InterfaceC1244T {

    /* renamed from: b */
    public static final C1294w f4576b = new C1294w(0);

    /* renamed from: a */
    public final /* synthetic */ int f4577a;

    public /* synthetic */ C1294w(int i) {
        this.f4577a = i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1244T
    /* renamed from: a */
    public final boolean mo2693a(Class cls) {
        switch (this.f4577a) {
            case 0:
                return AbstractC1297z.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1244T
    /* renamed from: b */
    public final C1260e0 mo2694b(Class cls) {
        switch (this.f4577a) {
            case 0:
                if (!AbstractC1297z.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1260e0) AbstractC1297z.m2990l(cls.asSubclass(AbstractC1297z.class)).mo2999k(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
