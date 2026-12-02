package p056P0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.jarvis.assistant.R;
import p001A0.AbstractC0001a;
import p113f0.C1393a;

/* renamed from: P0.h */
/* loaded from: classes.dex */
public final class C0589h extends AbstractC0582a {

    /* renamed from: g */
    public final float f2040g;

    /* renamed from: h */
    public final float f2041h;

    public C0589h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f2040g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f2041h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    /* renamed from: a */
    public final AnimatorSet m1372a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f2030b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C1393a(1));
        return animatorSet;
    }

    /* renamed from: b */
    public final void m1373b(float f3) {
        float interpolation = this.f2029a.getInterpolation(f3);
        View view = this.f2030b;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f4 = this.f2040g / width;
        float f5 = this.f2041h / height;
        float m0a = 1.0f - AbstractC0001a.m0a(0.0f, f4, interpolation);
        float m0a2 = 1.0f - AbstractC0001a.m0a(0.0f, f5, interpolation);
        view.setScaleX(m0a);
        view.setPivotY(height);
        view.setScaleY(m0a2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(m0a2 != 0.0f ? m0a / m0a2 : 1.0f);
            }
        }
    }
}
