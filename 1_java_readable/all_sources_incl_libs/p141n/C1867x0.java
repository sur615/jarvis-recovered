package p141n;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: n.x0 */
/* loaded from: classes.dex */
public final class C1867x0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: b */
    public final /* synthetic */ C1770E0 f6471b;

    public C1867x0(C1770E0 c1770e0) {
        this.f6471b = c1770e0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C1855r0 c1855r0;
        if (i == -1 || (c1855r0 = this.f6471b.f6185d) == null) {
            return;
        }
        c1855r0.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
