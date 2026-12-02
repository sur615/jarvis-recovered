package p187z;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import p176w.C2243g;

/* renamed from: z.t */
/* loaded from: classes.dex */
public abstract class AbstractC2396t extends AbstractC2379c {

    /* renamed from: i */
    public boolean f8062i;

    /* renamed from: j */
    public boolean f8063j;

    @Override // p187z.AbstractC2379c
    /* renamed from: e */
    public final void mo4941e(ConstraintLayout constraintLayout) {
        m4940d(constraintLayout);
    }

    @Override // p187z.AbstractC2379c
    /* renamed from: g */
    public void mo4943g(AttributeSet attributeSet) {
        super.mo4943g(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2394r.f8053b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.f8062i = true;
                } else if (index == 22) {
                    this.f8063j = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: j */
    public abstract void mo2148j(C2243g c2243g, int i, int i3);

    @Override // p187z.AbstractC2379c, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8062i || this.f8063j) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.f7843c; i++) {
                    View view = (View) constraintLayout.f3475b.get(this.f7842b[i]);
                    if (view != null) {
                        if (this.f8062i) {
                            view.setVisibility(visibility);
                        }
                        if (this.f8063j && elevation > 0.0f) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m4940d((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m4940d((ConstraintLayout) parent);
    }
}
