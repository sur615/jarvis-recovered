package p141n;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p138m.C1656a;

/* renamed from: n.b1 */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1817b1 implements View.OnClickListener {

    /* renamed from: b */
    public final C1656a f6310b;

    /* renamed from: c */
    public final /* synthetic */ C1820c1 f6311c;

    public ViewOnClickListenerC1817b1(C1820c1 c1820c1) {
        this.f6311c = c1820c1;
        Context context = c1820c1.f6314a.getContext();
        CharSequence charSequence = c1820c1.f6321h;
        C1656a c1656a = new C1656a();
        c1656a.f5979e = 4096;
        c1656a.f5981g = 4096;
        c1656a.f5986l = null;
        c1656a.f5987m = null;
        c1656a.f5988n = false;
        c1656a.f5989o = false;
        c1656a.f5990p = 16;
        c1656a.f5983i = context;
        c1656a.f5975a = charSequence;
        this.f6310b = c1656a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C1820c1 c1820c1 = this.f6311c;
        Window.Callback callback = c1820c1.f6324k;
        if (callback == null || !c1820c1.f6325l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f6310b);
    }
}
