package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.jarvis.assistant.R;
import p116g.AbstractC1399a;
import p141n.AbstractC1790O0;
import p141n.C1815b;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: b */
    public boolean f3295b;

    /* renamed from: c */
    public View f3296c;

    /* renamed from: d */
    public View f3297d;

    /* renamed from: e */
    public Drawable f3298e;

    /* renamed from: f */
    public Drawable f3299f;

    /* renamed from: g */
    public Drawable f3300g;

    /* renamed from: h */
    public final boolean f3301h;

    /* renamed from: i */
    public boolean f3302i;

    /* renamed from: j */
    public final int f3303j;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1815b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5103a);
        boolean z2 = false;
        this.f3298e = obtainStyledAttributes.getDrawable(0);
        this.f3299f = obtainStyledAttributes.getDrawable(2);
        this.f3303j = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f3301h = true;
            this.f3300g = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f3301h ? !(this.f3298e != null || this.f3299f != null) : this.f3300g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3298e;
        if (drawable != null && drawable.isStateful()) {
            this.f3298e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f3299f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f3299f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f3300g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f3300g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3298e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3299f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f3300g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f3296c = findViewById(R.id.action_bar);
        this.f3297d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3295b || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        boolean z3 = true;
        if (this.f3301h) {
            Drawable drawable = this.f3300g;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z3 = false;
            }
        } else {
            if (this.f3298e == null) {
                z3 = false;
            } else if (this.f3296c.getVisibility() == 0) {
                this.f3298e.setBounds(this.f3296c.getLeft(), this.f3296c.getTop(), this.f3296c.getRight(), this.f3296c.getBottom());
            } else {
                View view = this.f3297d;
                if (view == null || view.getVisibility() != 0) {
                    this.f3298e.setBounds(0, 0, 0, 0);
                } else {
                    this.f3298e.setBounds(this.f3297d.getLeft(), this.f3297d.getTop(), this.f3297d.getRight(), this.f3297d.getBottom());
                }
            }
            this.f3302i = false;
        }
        if (z3) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        int i4;
        if (this.f3296c == null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE && (i4 = this.f3303j) >= 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i3)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i3);
        if (this.f3296c == null) {
            return;
        }
        View.MeasureSpec.getMode(i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f3298e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f3298e);
        }
        this.f3298e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f3296c;
            if (view != null) {
                this.f3298e.setBounds(view.getLeft(), this.f3296c.getTop(), this.f3296c.getRight(), this.f3296c.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f3301h ? !(this.f3298e != null || this.f3299f != null) : this.f3300g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3300g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3300g);
        }
        this.f3300g = drawable;
        boolean z2 = this.f3301h;
        boolean z3 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f3300g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? !(this.f3298e != null || this.f3299f != null) : this.f3300g == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f3299f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f3299f);
        }
        this.f3299f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3302i && this.f3299f != null) {
                throw null;
            }
        }
        boolean z2 = false;
        if (!this.f3301h ? !(this.f3298e != null || this.f3299f != null) : this.f3300g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC1790O0 abstractC1790O0) {
    }

    public void setTransitioning(boolean z2) {
        this.f3295b = z2;
        setDescendantFocusability(z2 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.f3298e;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f3299f;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f3300g;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3298e;
        boolean z2 = this.f3301h;
        return (drawable == drawable2 && !z2) || (drawable == this.f3299f && this.f3302i) || ((drawable == this.f3300g && z2) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
