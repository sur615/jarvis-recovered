package p167t2;

import kotlin.jvm.internal.AbstractC1547i;
import p099b2.AbstractC1167a;
import p099b2.C1171e;
import p099b2.C1176j;
import p099b2.InterfaceC1172f;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;

/* renamed from: t2.r */
/* loaded from: classes.dex */
public abstract class AbstractC2160r extends AbstractC1167a implements InterfaceC1172f {

    /* renamed from: c */
    public static final C2158q f7078c = new C2158q(C1171e.f4006b, C2156p.f7073b);

    public AbstractC2160r() {
        super(C1171e.f4006b);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [k2.l, kotlin.jvm.internal.j] */
    @Override // p099b2.AbstractC1167a, p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        InterfaceC1173g interfaceC1173g;
        AbstractC1547i.m3505e("key", interfaceC1174h);
        if (!(interfaceC1174h instanceof C2158q)) {
            if (C1171e.f4006b == interfaceC1174h) {
                return this;
            }
            return null;
        }
        C2158q c2158q = (C2158q) interfaceC1174h;
        InterfaceC1174h interfaceC1174h2 = this.f4000b;
        if ((interfaceC1174h2 == c2158q || c2158q.f7076c == interfaceC1174h2) && (interfaceC1173g = (InterfaceC1173g) c2158q.f7075b.invoke(this)) != null) {
            return interfaceC1173g;
        }
        return null;
    }

    /* renamed from: k */
    public abstract void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable);

    /* renamed from: l */
    public void mo82l(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        mo81k(interfaceC1175i, runnable);
    }

    /* renamed from: m */
    public boolean mo4494m() {
        return !(this instanceof AbstractC2163s0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [k2.l, kotlin.jvm.internal.j] */
    @Override // p099b2.AbstractC1167a, p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        boolean z2 = interfaceC1174h instanceof C2158q;
        C1176j c1176j = C1176j.f4007b;
        if (z2) {
            C2158q c2158q = (C2158q) interfaceC1174h;
            InterfaceC1174h interfaceC1174h2 = this.f4000b;
            if ((interfaceC1174h2 == c2158q || c2158q.f7076c == interfaceC1174h2) && ((InterfaceC1173g) c2158q.f7075b.invoke(this)) != null) {
                return c1176j;
            }
        } else if (C1171e.f4006b == interfaceC1174h) {
            return c1176j;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC2168v.m4508k(this);
    }
}
