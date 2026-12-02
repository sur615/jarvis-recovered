package p141n;

import android.database.DataSetObserver;

/* renamed from: n.B0 */
/* loaded from: classes.dex */
public final class C1764B0 extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ C1770E0 f6175a;

    public C1764B0(C1770E0 c1770e0) {
        this.f6175a = c1770e0;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        C1770E0 c1770e0 = this.f6175a;
        if (c1770e0.f6182A.isShowing()) {
            c1770e0.mo3718e();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f6175a.dismiss();
    }
}
