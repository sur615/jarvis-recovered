package p120h;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: h.a */
/* loaded from: classes.dex */
public final class C1422a implements AdapterView.OnItemClickListener {

    /* renamed from: b */
    public final /* synthetic */ C1426e f5268b;

    /* renamed from: c */
    public final /* synthetic */ C1423b f5269c;

    public C1422a(C1423b c1423b, C1426e c1426e) {
        this.f5269c = c1423b;
        this.f5268b = c1426e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C1423b c1423b = this.f5269c;
        DialogInterface.OnClickListener onClickListener = c1423b.f5285p;
        C1426e c1426e = this.f5268b;
        onClickListener.onClick(c1426e.f5297b, i);
        if (c1423b.f5287r) {
            return;
        }
        c1426e.f5297b.dismiss();
    }
}
