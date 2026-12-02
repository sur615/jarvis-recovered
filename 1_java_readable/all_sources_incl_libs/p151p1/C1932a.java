package p151p1;

import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: p1.a */
/* loaded from: classes.dex */
public final class C1932a extends AbstractC1947p {

    /* renamed from: a */
    public final /* synthetic */ int f6597a;

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        switch (this.f6597a) {
            case 0:
                if (c2293a.m4796B() != 9) {
                    return Double.valueOf(c2293a.m4816s());
                }
                c2293a.m4821x();
                return null;
            default:
                if (c2293a.m4796B() != 9) {
                    return Float.valueOf((float) c2293a.m4816s());
                }
                c2293a.m4821x();
                return null;
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        switch (this.f6597a) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double doubleValue = number.doubleValue();
                    C1935d.m4185a(doubleValue);
                    c2294b.m4835r(doubleValue);
                    break;
                } else {
                    c2294b.m4832o();
                    break;
                }
            default:
                Number number2 = (Number) obj;
                if (number2 != null) {
                    float floatValue = number2.floatValue();
                    C1935d.m4185a(floatValue);
                    if (!(number2 instanceof Float)) {
                        number2 = Float.valueOf(floatValue);
                    }
                    c2294b.m4837t(number2);
                    break;
                } else {
                    c2294b.m4832o();
                    break;
                }
        }
    }
}
