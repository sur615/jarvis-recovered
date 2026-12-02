package p056P0;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p055P.AbstractC0521P;

/* renamed from: P0.j */
/* loaded from: classes.dex */
public final class C0591j extends AbstractC0582a {

    /* renamed from: g */
    public final float f2045g;

    /* renamed from: h */
    public final float f2046h;

    /* renamed from: i */
    public final float f2047i;

    public C0591j(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f2045g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f2046h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f2047i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    /* renamed from: a */
    public final void m1374a(float f3, boolean z2, int i) {
        float interpolation = this.f2029a.getInterpolation(f3);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        View view = this.f2030b;
        boolean z3 = (Gravity.getAbsoluteGravity(i, view.getLayoutDirection()) & 3) == 3;
        boolean z4 = z2 == z3;
        int width = view.getWidth();
        int height = view.getHeight();
        float f4 = width;
        if (f4 > 0.0f) {
            float f5 = height;
            if (f5 <= 0.0f) {
                return;
            }
            float f6 = this.f2045g / f4;
            float f7 = this.f2046h / f4;
            float f8 = this.f2047i / f5;
            if (z3) {
                f4 = 0.0f;
            }
            view.setPivotX(f4);
            if (!z4) {
                f7 = -f6;
            }
            float m0a = AbstractC0001a.m0a(0.0f, f7, interpolation);
            float f9 = m0a + 1.0f;
            view.setScaleX(f9);
            float m0a2 = 1.0f - AbstractC0001a.m0a(0.0f, f8, interpolation);
            view.setScaleY(m0a2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.setPivotX(z3 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f10 = z4 ? 1.0f - m0a : 1.0f;
                    float f11 = m0a2 != 0.0f ? (f9 / m0a2) * f10 : 1.0f;
                    childAt.setScaleX(f10);
                    childAt.setScaleY(f11);
                }
            }
        }
    }
}
