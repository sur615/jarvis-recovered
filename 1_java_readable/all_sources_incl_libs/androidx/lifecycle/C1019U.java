package androidx.lifecycle;

import android.os.Bundle;
import p106d0.C1337I;
import p139m0.InterfaceC1684c;

/* renamed from: androidx.lifecycle.U */
/* loaded from: classes.dex */
public final /* synthetic */ class C1019U implements InterfaceC1684c {

    /* renamed from: a */
    public final /* synthetic */ int f3610a;

    /* renamed from: b */
    public final /* synthetic */ Object f3611b;

    public /* synthetic */ C1019U(int i, Object obj) {
        this.f3610a = i;
        this.f3611b = obj;
    }

    @Override // p139m0.InterfaceC1684c
    /* renamed from: a */
    public final Bundle mo2207a() {
        switch (this.f3610a) {
            case 0:
                return C1020V.m2208a((C1020V) this.f3611b);
            default:
                return ((C1337I) this.f3611b).m3186S();
        }
    }
}
