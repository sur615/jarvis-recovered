package p039J2;

import java.io.IOException;
import p010C1.AbstractC0087a;
import p023F2.AbstractC0222a;

/* renamed from: J2.j */
/* loaded from: classes.dex */
public final class C0387j extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f1359e;

    /* renamed from: f */
    public final /* synthetic */ C0393p f1360f;

    /* renamed from: g */
    public final /* synthetic */ int f1361g;

    /* renamed from: h */
    public final /* synthetic */ int f1362h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0387j(String str, C0393p c0393p, int i, int i3, int i4) {
        super(str, true);
        this.f1359e = i4;
        this.f1360f = c0393p;
        this.f1361g = i;
        this.f1362h = i3;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        switch (this.f1359e) {
            case 0:
                int i = this.f1361g;
                int i3 = this.f1362h;
                C0393p c0393p = this.f1360f;
                c0393p.getClass();
                try {
                    c0393p.f1403y.m846l(i, i3, true);
                    return -1L;
                } catch (IOException e) {
                    c0393p.m814a(2, 2, e);
                    return -1L;
                }
            case 1:
                C0375B c0375b = this.f1360f.f1390l;
                int i4 = this.f1362h;
                c0375b.getClass();
                AbstractC0087a.m252y(i4, "errorCode");
                synchronized (this.f1360f) {
                    this.f1360f.f1379A.remove(Integer.valueOf(this.f1361g));
                }
                return -1L;
            default:
                C0393p c0393p2 = this.f1360f;
                try {
                    int i5 = this.f1361g;
                    int i6 = this.f1362h;
                    c0393p2.getClass();
                    AbstractC0087a.m252y(i6, "statusCode");
                    c0393p2.f1403y.m847m(i5, i6);
                    return -1L;
                } catch (IOException e3) {
                    c0393p2.m814a(2, 2, e3);
                    return -1L;
                }
        }
    }
}
