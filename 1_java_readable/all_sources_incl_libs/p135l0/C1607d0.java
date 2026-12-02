package p135l0;

import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;

/* renamed from: l0.d0 */
/* loaded from: classes.dex */
public final class C1607d0 {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f5727a;

    public C1607d0(RecyclerView recyclerView) {
        this.f5727a = recyclerView;
    }

    /* renamed from: a */
    public final void m3649a() {
        boolean z2 = RecyclerView.f3712F0;
        RecyclerView recyclerView = this.f5727a;
        if (z2 && recyclerView.f3779u && recyclerView.f3777t) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            recyclerView.postOnAnimation(recyclerView.f3757j);
        } else {
            recyclerView.f3718B = true;
            recyclerView.requestLayout();
        }
    }
}
