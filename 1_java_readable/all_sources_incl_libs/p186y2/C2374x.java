package p186y2;

import kotlin.jvm.internal.AbstractC1548j;
import p099b2.InterfaceC1173g;
import p133k2.InterfaceC1532p;

/* renamed from: y2.x */
/* loaded from: classes.dex */
public final class C2374x extends AbstractC1548j implements InterfaceC1532p {

    /* renamed from: c */
    public static final C2374x f7824c = new C2374x(2, 0);

    /* renamed from: d */
    public static final C2374x f7825d = new C2374x(2, 1);

    /* renamed from: e */
    public static final C2374x f7826e = new C2374x(2, 2);

    /* renamed from: b */
    public final /* synthetic */ int f7827b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2374x(int i, int i3) {
        super(i);
        this.f7827b = i3;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7827b) {
            case 0:
                InterfaceC1173g interfaceC1173g = (InterfaceC1173g) obj2;
                if (!(interfaceC1173g instanceof C2375y)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC1173g : Integer.valueOf(intValue + 1);
            case 1:
                C2375y c2375y = (C2375y) obj;
                InterfaceC1173g interfaceC1173g2 = (InterfaceC1173g) obj2;
                if (c2375y != null) {
                    return c2375y;
                }
                if (interfaceC1173g2 instanceof C2375y) {
                    return (C2375y) interfaceC1173g2;
                }
                return null;
            default:
                C2350B c2350b = (C2350B) obj;
                InterfaceC1173g interfaceC1173g3 = (InterfaceC1173g) obj2;
                if (interfaceC1173g3 instanceof C2375y) {
                    C2375y c2375y2 = (C2375y) interfaceC1173g3;
                    Object m4934d = c2375y2.m4934d(c2350b.f7774a);
                    int i = c2350b.f7777d;
                    c2350b.f7775b[i] = m4934d;
                    c2350b.f7777d = i + 1;
                    c2350b.f7776c[i] = c2375y2;
                }
                return c2350b;
        }
    }
}
