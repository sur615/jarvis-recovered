package p187z;

import p176w.C2237a;
import p176w.C2240d;

/* renamed from: z.a */
/* loaded from: classes.dex */
public final class C2377a extends AbstractC2379c {

    /* renamed from: i */
    public int f7832i;

    /* renamed from: j */
    public int f7833j;

    /* renamed from: k */
    public C2237a f7834k;

    public boolean getAllowsGoneWidget() {
        return this.f7834k.f7331t0;
    }

    public int getMargin() {
        return this.f7834k.f7332u0;
    }

    public int getType() {
        return this.f7832i;
    }

    @Override // p187z.AbstractC2379c
    /* renamed from: h */
    public final void mo2147h(C2240d c2240d, boolean z2) {
        int i = this.f7832i;
        this.f7833j = i;
        if (z2) {
            if (i == 5) {
                this.f7833j = 1;
            } else if (i == 6) {
                this.f7833j = 0;
            }
        } else if (i == 5) {
            this.f7833j = 0;
        } else if (i == 6) {
            this.f7833j = 1;
        }
        if (c2240d instanceof C2237a) {
            ((C2237a) c2240d).f7330s0 = this.f7833j;
        }
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f7834k.f7331t0 = z2;
    }

    public void setDpMargin(int i) {
        this.f7834k.f7332u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f7834k.f7332u0 = i;
    }

    public void setType(int i) {
        this.f7832i = i;
    }
}
