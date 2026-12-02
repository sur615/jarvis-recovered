package p134l;

import p040K2.AbstractC0407d;
import p141n.C1820c1;

/* renamed from: l.i */
/* loaded from: classes.dex */
public final class C1570i extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f5594f;

    /* renamed from: g */
    public boolean f5595g;

    /* renamed from: h */
    public int f5596h;

    /* renamed from: i */
    public final /* synthetic */ Object f5597i;

    public C1570i(C1571j c1571j) {
        this.f5594f = 0;
        this.f5597i = c1571j;
        this.f5595g = false;
        this.f5596h = 0;
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: a */
    public final void mo1244a() {
        switch (this.f5594f) {
            case 0:
                int i = this.f5596h + 1;
                this.f5596h = i;
                C1571j c1571j = (C1571j) this.f5597i;
                if (i == c1571j.f5598a.size()) {
                    AbstractC0407d abstractC0407d = c1571j.f5601d;
                    if (abstractC0407d != null) {
                        abstractC0407d.mo1244a();
                    }
                    this.f5596h = 0;
                    this.f5595g = false;
                    c1571j.f5602e = false;
                    break;
                }
                break;
            default:
                if (!this.f5595g) {
                    ((C1820c1) this.f5597i).f6314a.setVisibility(this.f5596h);
                    break;
                }
                break;
        }
    }

    @Override // p040K2.AbstractC0407d, p055P.InterfaceC0530Z
    /* renamed from: b */
    public void mo911b() {
        switch (this.f5594f) {
            case 1:
                this.f5595g = true;
                break;
        }
    }

    @Override // p040K2.AbstractC0407d, p055P.InterfaceC0530Z
    /* renamed from: c */
    public final void mo912c() {
        switch (this.f5594f) {
            case 0:
                if (!this.f5595g) {
                    this.f5595g = true;
                    AbstractC0407d abstractC0407d = ((C1571j) this.f5597i).f5601d;
                    if (abstractC0407d != null) {
                        abstractC0407d.mo912c();
                        break;
                    }
                }
                break;
            default:
                ((C1820c1) this.f5597i).f6314a.setVisibility(0);
                break;
        }
    }

    public C1570i(C1820c1 c1820c1, int i) {
        this.f5594f = 1;
        this.f5597i = c1820c1;
        this.f5596h = i;
        this.f5595g = false;
    }
}
