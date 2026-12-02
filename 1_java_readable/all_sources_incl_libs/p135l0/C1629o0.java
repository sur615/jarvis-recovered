package p135l0;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: l0.o0 */
/* loaded from: classes.dex */
public final class C1629o0 extends AbstractC1598Y {

    /* renamed from: a */
    public boolean f5846a = false;

    /* renamed from: b */
    public final /* synthetic */ C1584J f5847b;

    public C1629o0(C1584J c1584j) {
        this.f5847b = c1584j;
    }

    @Override // p135l0.AbstractC1598Y
    /* renamed from: a */
    public final void mo2603a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.f5846a) {
            this.f5846a = false;
            this.f5847b.m3543f();
        }
    }

    @Override // p135l0.AbstractC1598Y
    /* renamed from: b */
    public final void mo2604b(RecyclerView recyclerView, int i, int i3) {
        if (i == 0 && i3 == 0) {
            return;
        }
        this.f5846a = true;
    }
}
