package p169u0;

import p024G.C0231f;
import p040K2.AbstractC0407d;

/* renamed from: u0.l */
/* loaded from: classes.dex */
public abstract class AbstractC2192l extends AbstractC2191k {

    /* renamed from: a */
    public C0231f[] f7198a;

    /* renamed from: b */
    public String f7199b;

    /* renamed from: c */
    public int f7200c;

    public AbstractC2192l() {
        this.f7198a = null;
        this.f7200c = 0;
    }

    public C0231f[] getPathData() {
        return this.f7198a;
    }

    public String getPathName() {
        return this.f7199b;
    }

    public void setPathData(C0231f[] c0231fArr) {
        C0231f[] c0231fArr2 = this.f7198a;
        boolean z2 = false;
        if (c0231fArr2 != null && c0231fArr != null && c0231fArr2.length == c0231fArr.length) {
            int i = 0;
            while (true) {
                if (i >= c0231fArr2.length) {
                    z2 = true;
                    break;
                }
                C0231f c0231f = c0231fArr2[i];
                char c3 = c0231f.f826a;
                C0231f c0231f2 = c0231fArr[i];
                if (c3 != c0231f2.f826a || c0231f.f827b.length != c0231f2.f827b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!z2) {
            this.f7198a = AbstractC0407d.m894w(c0231fArr);
            return;
        }
        C0231f[] c0231fArr3 = this.f7198a;
        for (int i3 = 0; i3 < c0231fArr.length; i3++) {
            c0231fArr3[i3].f826a = c0231fArr[i3].f826a;
            int i4 = 0;
            while (true) {
                float[] fArr = c0231fArr[i3].f827b;
                if (i4 < fArr.length) {
                    c0231fArr3[i3].f827b[i4] = fArr[i4];
                    i4++;
                }
            }
        }
    }

    public AbstractC2192l(AbstractC2192l abstractC2192l) {
        this.f7198a = null;
        this.f7200c = 0;
        this.f7199b = abstractC2192l.f7199b;
        this.f7198a = AbstractC0407d.m894w(abstractC2192l.f7198a);
    }
}
