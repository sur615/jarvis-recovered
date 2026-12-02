package p135l0;

import android.util.Log;
import android.view.animation.BaseInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: l0.f0 */
/* loaded from: classes.dex */
public final class C1611f0 {

    /* renamed from: a */
    public int f5742a;

    /* renamed from: b */
    public int f5743b;

    /* renamed from: c */
    public int f5744c;

    /* renamed from: d */
    public int f5745d;

    /* renamed from: e */
    public BaseInterpolator f5746e;

    /* renamed from: f */
    public boolean f5747f;

    /* renamed from: g */
    public int f5748g;

    /* renamed from: a */
    public final void m3652a(RecyclerView recyclerView) {
        int i = this.f5745d;
        if (i >= 0) {
            this.f5745d = -1;
            recyclerView.m2354P(i);
            this.f5747f = false;
            return;
        }
        if (!this.f5747f) {
            this.f5748g = 0;
            return;
        }
        BaseInterpolator baseInterpolator = this.f5746e;
        if (baseInterpolator != null && this.f5744c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i3 = this.f5744c;
        if (i3 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f3748e0.m3670c(this.f5742a, this.f5743b, i3, baseInterpolator);
        int i4 = this.f5748g + 1;
        this.f5748g = i4;
        if (i4 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f5747f = false;
    }
}
