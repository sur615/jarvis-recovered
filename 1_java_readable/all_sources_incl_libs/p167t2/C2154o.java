package p167t2;

import kotlin.jvm.internal.AbstractC1548j;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;

/* renamed from: t2.o */
/* loaded from: classes.dex */
public final class C2154o extends AbstractC1548j implements InterfaceC1532p {

    /* renamed from: c */
    public static final C2154o f7069c = new C2154o(2, 0);

    /* renamed from: d */
    public static final C2154o f7070d = new C2154o(2, 1);

    /* renamed from: b */
    public final /* synthetic */ int f7071b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2154o(int i, int i3) {
        super(i);
        this.f7071b = i3;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7071b) {
            case 0:
                return ((InterfaceC1175i) obj).plus((InterfaceC1173g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((InterfaceC1175i) obj).plus((InterfaceC1173g) obj2);
        }
    }
}
