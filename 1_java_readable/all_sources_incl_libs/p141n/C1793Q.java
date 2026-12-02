package p141n;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p002A1.RunnableC0013j;
import p020F.AbstractC0199b;

/* renamed from: n.Q */
/* loaded from: classes.dex */
public final class C1793Q extends AbstractC0199b {

    /* renamed from: h */
    public final /* synthetic */ int f6261h;

    /* renamed from: i */
    public final /* synthetic */ int f6262i;

    /* renamed from: j */
    public final /* synthetic */ WeakReference f6263j;

    /* renamed from: k */
    public final /* synthetic */ C1802V f6264k;

    public C1793Q(C1802V c1802v, int i, int i3, WeakReference weakReference) {
        this.f6264k = c1802v;
        this.f6261h = i;
        this.f6262i = i3;
        this.f6263j = weakReference;
    }

    @Override // p020F.AbstractC0199b
    /* renamed from: g */
    public final void mo506g(int i) {
    }

    @Override // p020F.AbstractC0199b
    /* renamed from: h */
    public final void mo507h(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.f6261h) != -1) {
            typeface = AbstractC1800U.m4054a(typeface, i, (this.f6262i & 2) != 0);
        }
        C1802V c1802v = this.f6264k;
        if (c1802v.f6288m) {
            c1802v.f6287l = typeface;
            TextView textView = (TextView) this.f6263j.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC0013j(textView, typeface, c1802v.f6285j));
                } else {
                    textView.setTypeface(typeface, c1802v.f6285j);
                }
            }
        }
    }
}
