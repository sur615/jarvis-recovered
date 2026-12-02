package p029H0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;
import p135l0.C1580F;
import p135l0.C1584J;
import p135l0.C1611f0;

/* renamed from: H0.b */
/* loaded from: classes.dex */
public final class C0274b extends C1580F {

    /* renamed from: q */
    public final /* synthetic */ int f979q;

    /* renamed from: r */
    public final /* synthetic */ Object f980r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0274b(Object obj, Context context, int i) {
        super(context);
        this.f979q = i;
        this.f980r = obj;
    }

    @Override // p135l0.C1580F
    /* renamed from: b */
    public int mo690b(View view, int i) {
        switch (this.f979q) {
            case 0:
                ((CarouselLayoutManager) this.f980r).getClass();
                return 0;
            default:
                return super.mo690b(view, i);
        }
    }

    @Override // p135l0.C1580F
    /* renamed from: c */
    public int mo691c(View view, int i) {
        switch (this.f979q) {
            case 0:
                ((CarouselLayoutManager) this.f980r).getClass();
                return 0;
            default:
                return super.mo691c(view, i);
        }
    }

    @Override // p135l0.C1580F
    /* renamed from: d */
    public float mo692d(DisplayMetrics displayMetrics) {
        switch (this.f979q) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.mo692d(displayMetrics);
        }
    }

    @Override // p135l0.C1580F
    /* renamed from: e */
    public int mo693e(int i) {
        switch (this.f979q) {
            case 1:
                return Math.min(100, super.mo693e(i));
            default:
                return super.mo693e(i);
        }
    }

    @Override // p135l0.C1580F
    /* renamed from: f */
    public PointF mo694f(int i) {
        switch (this.f979q) {
            case 0:
                ((CarouselLayoutManager) this.f980r).getClass();
                return null;
            default:
                return super.mo694f(i);
        }
    }

    @Override // p135l0.C1580F
    /* renamed from: h */
    public void mo695h(View view, C1611f0 c1611f0) {
        switch (this.f979q) {
            case 1:
                C1584J c1584j = (C1584J) this.f980r;
                int[] m3540a = c1584j.m3540a(c1584j.f5656a.getLayoutManager(), view);
                int i = m3540a[0];
                int i3 = m3540a[1];
                int ceil = (int) Math.ceil(mo693e(Math.max(Math.abs(i), Math.abs(i3))) / 0.3356d);
                if (ceil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f5646j;
                    c1611f0.f5742a = i;
                    c1611f0.f5743b = i3;
                    c1611f0.f5744c = ceil;
                    c1611f0.f5746e = decelerateInterpolator;
                    c1611f0.f5747f = true;
                    break;
                }
                break;
            default:
                super.mo695h(view, c1611f0);
                break;
        }
    }
}
