package p096b;

import kotlin.jvm.internal.AbstractC1548j;
import p085X1.C0914j;
import p133k2.InterfaceC1517a;

/* renamed from: b.s */
/* loaded from: classes.dex */
public final class C1124s extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f3897b;

    /* renamed from: c */
    public final /* synthetic */ C1131z f3898c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1124s(C1131z c1131z, int i) {
        super(0);
        this.f3897b = i;
        this.f3898c = c1131z;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f3897b) {
            case 0:
                this.f3898c.m2485c();
                break;
            case 1:
                this.f3898c.m2484b();
                break;
            default:
                this.f3898c.m2485c();
                break;
        }
        return C0914j.f3069a;
    }
}
