package p162s1;

import java.util.Calendar;
import java.util.GregorianCalendar;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p177w1.C2247a;

/* renamed from: s1.f */
/* loaded from: classes.dex */
public final class C2028f implements InterfaceC1948q {

    /* renamed from: b */
    public final /* synthetic */ int f6787b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC1947p f6788c;

    public /* synthetic */ C2028f(AbstractC1947p abstractC1947p, int i) {
        this.f6787b = i;
        this.f6788c = abstractC1947p;
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        switch (this.f6787b) {
            case 0:
                if (c2247a.f7513a == Number.class) {
                    break;
                }
                break;
            default:
                Class cls = c2247a.f7513a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    break;
                }
                break;
        }
        return (C2029g) this.f6788c;
    }

    public String toString() {
        switch (this.f6787b) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((C2029g) this.f6788c) + "]";
            default:
                return super.toString();
        }
    }
}
