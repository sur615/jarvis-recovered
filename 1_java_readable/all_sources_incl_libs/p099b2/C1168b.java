package p099b2;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1532p;

/* renamed from: b2.b */
/* loaded from: classes.dex */
public final class C1168b extends AbstractC1548j implements InterfaceC1532p {

    /* renamed from: c */
    public static final C1168b f4001c = new C1168b(2, 0);

    /* renamed from: d */
    public static final C1168b f4002d = new C1168b(2, 1);

    /* renamed from: b */
    public final /* synthetic */ int f4003b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1168b(int i, int i3) {
        super(i);
        this.f4003b = i3;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C1169c c1169c;
        switch (this.f4003b) {
            case 0:
                String str = (String) obj;
                InterfaceC1173g interfaceC1173g = (InterfaceC1173g) obj2;
                AbstractC1547i.m3505e("acc", str);
                AbstractC1547i.m3505e("element", interfaceC1173g);
                if (str.length() == 0) {
                    return interfaceC1173g.toString();
                }
                return str + ", " + interfaceC1173g;
            default:
                InterfaceC1175i interfaceC1175i = (InterfaceC1175i) obj;
                InterfaceC1173g interfaceC1173g2 = (InterfaceC1173g) obj2;
                AbstractC1547i.m3505e("acc", interfaceC1175i);
                AbstractC1547i.m3505e("element", interfaceC1173g2);
                InterfaceC1175i minusKey = interfaceC1175i.minusKey(interfaceC1173g2.getKey());
                C1176j c1176j = C1176j.f4007b;
                if (minusKey == c1176j) {
                    return interfaceC1173g2;
                }
                C1171e c1171e = C1171e.f4006b;
                InterfaceC1172f interfaceC1172f = (InterfaceC1172f) minusKey.get(c1171e);
                if (interfaceC1172f == null) {
                    c1169c = new C1169c(interfaceC1173g2, minusKey);
                } else {
                    InterfaceC1175i minusKey2 = minusKey.minusKey(c1171e);
                    if (minusKey2 == c1176j) {
                        return new C1169c(interfaceC1172f, interfaceC1173g2);
                    }
                    c1169c = new C1169c(interfaceC1172f, new C1169c(interfaceC1173g2, minusKey2));
                }
                return c1169c;
        }
    }
}
