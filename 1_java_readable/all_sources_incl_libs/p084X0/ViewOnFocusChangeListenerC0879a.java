package p084X0;

import android.view.View;

/* renamed from: X0.a */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0879a implements View.OnFocusChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f2927a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0893o f2928b;

    public /* synthetic */ ViewOnFocusChangeListenerC0879a(AbstractC0893o abstractC0893o, int i) {
        this.f2927a = i;
        this.f2928b = abstractC0893o;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        switch (this.f2927a) {
            case 0:
                C0882d c0882d = (C0882d) this.f2928b;
                c0882d.m1794t(c0882d.m1795u());
                break;
            default:
                C0887i c0887i = (C0887i) this.f2928b;
                c0887i.f2954l = z2;
                c0887i.m1825q();
                if (!z2) {
                    c0887i.m1803t(false);
                    c0887i.f2955m = false;
                    break;
                }
                break;
        }
    }
}
