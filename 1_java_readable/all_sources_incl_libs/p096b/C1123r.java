package p096b;

import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p061Q1.C0637H;
import p085X1.C0914j;
import p088Y1.C0927g;
import p133k2.InterfaceC1528l;

/* renamed from: b.r */
/* loaded from: classes.dex */
public final class C1123r extends AbstractC1548j implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f3895b;

    /* renamed from: c */
    public final /* synthetic */ C1131z f3896c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1123r(C1131z c1131z, int i) {
        super(1);
        this.f3895b = i;
        this.f3896c = c1131z;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f3895b) {
            case 0:
                AbstractC1547i.m3505e("backEvent", (C1107b) obj);
                C1131z c1131z = this.f3896c;
                C0927g c0927g = c1131z.f3913b;
                ListIterator listIterator = c0927g.listIterator(c0927g.mo1887f());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((C0637H) obj2).f2168a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0637H c0637h = (C0637H) obj2;
                if (c1131z.f3914c != null) {
                    c1131z.m2484b();
                }
                c1131z.f3914c = c0637h;
                break;
            default:
                AbstractC1547i.m3505e("backEvent", (C1107b) obj);
                C1131z c1131z2 = this.f3896c;
                if (c1131z2.f3914c == null) {
                    C0927g c0927g2 = c1131z2.f3913b;
                    ListIterator listIterator2 = c0927g2.listIterator(c0927g2.mo1887f());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((C0637H) obj3).f2168a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                }
                break;
        }
        return C0914j.f3069a;
    }
}
