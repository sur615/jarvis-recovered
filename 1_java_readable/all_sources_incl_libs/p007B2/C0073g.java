package p007B2;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p085X1.C0914j;
import p088Y1.AbstractC0923c;
import p133k2.InterfaceC1528l;
import p152p2.C1951c;
import p163s2.AbstractC2049j;
import p167t2.C2138g;

/* renamed from: B2.g */
/* loaded from: classes.dex */
public final class C0073g extends AbstractC1548j implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f317b;

    /* renamed from: c */
    public final /* synthetic */ Object f318c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0073g(int i, Object obj) {
        super(1);
        this.f317b = i;
        this.f318c = obj;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        switch (this.f317b) {
            case 0:
                ((C0075i) this.f318c).m212b();
                return C0914j.f3069a;
            case 1:
                return obj == ((AbstractC0923c) this.f318c) ? "(this Collection)" : String.valueOf(obj);
            case 2:
                C1951c c1951c = (C1951c) obj;
                AbstractC1547i.m3505e("it", c1951c);
                return AbstractC2049j.m4298c1((String) this.f318c, c1951c);
            default:
                C0914j c0914j = C0914j.f3069a;
                ((C2138g) this.f318c).resumeWith(c0914j);
                return c0914j;
        }
    }
}
