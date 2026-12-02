package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p055P.C0581z;
import p089Z.C0952j;
import p092a.AbstractC0979a;
import p097b0.C1139h;
import p116g.AbstractC1399a;
import p130k.C1513a;
import p141n.AbstractC1795R0;
import p141n.AbstractC1835h1;
import p141n.AbstractC1843l0;
import p141n.C1794Q0;
import p141n.C1802V;
import p141n.C1862v;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: S */
    public static final C1794Q0 f3381S = new C1794Q0(Float.class, "thumbPos", 0);

    /* renamed from: T */
    public static final int[] f3382T = {R.attr.state_checked};

    /* renamed from: A */
    public float f3383A;

    /* renamed from: B */
    public int f3384B;

    /* renamed from: C */
    public int f3385C;

    /* renamed from: D */
    public int f3386D;

    /* renamed from: E */
    public int f3387E;

    /* renamed from: F */
    public int f3388F;

    /* renamed from: G */
    public int f3389G;

    /* renamed from: H */
    public int f3390H;

    /* renamed from: I */
    public boolean f3391I;

    /* renamed from: J */
    public final TextPaint f3392J;

    /* renamed from: K */
    public final ColorStateList f3393K;

    /* renamed from: L */
    public StaticLayout f3394L;

    /* renamed from: M */
    public StaticLayout f3395M;

    /* renamed from: N */
    public final C1513a f3396N;

    /* renamed from: O */
    public ObjectAnimator f3397O;

    /* renamed from: P */
    public C1862v f3398P;

    /* renamed from: Q */
    public C1139h f3399Q;

    /* renamed from: R */
    public final Rect f3400R;

    /* renamed from: b */
    public Drawable f3401b;

    /* renamed from: c */
    public ColorStateList f3402c;

    /* renamed from: d */
    public PorterDuff.Mode f3403d;

    /* renamed from: e */
    public boolean f3404e;

    /* renamed from: f */
    public boolean f3405f;

    /* renamed from: g */
    public Drawable f3406g;

    /* renamed from: h */
    public ColorStateList f3407h;

    /* renamed from: i */
    public PorterDuff.Mode f3408i;

    /* renamed from: j */
    public boolean f3409j;

    /* renamed from: k */
    public boolean f3410k;

    /* renamed from: l */
    public int f3411l;

    /* renamed from: m */
    public int f3412m;

    /* renamed from: n */
    public int f3413n;

    /* renamed from: o */
    public boolean f3414o;

    /* renamed from: p */
    public CharSequence f3415p;

    /* renamed from: q */
    public CharSequence f3416q;

    /* renamed from: r */
    public CharSequence f3417r;

    /* renamed from: s */
    public CharSequence f3418s;

    /* renamed from: t */
    public boolean f3419t;

    /* renamed from: u */
    public int f3420u;

    /* renamed from: v */
    public final int f3421v;

    /* renamed from: w */
    public float f3422w;

    /* renamed from: x */
    public float f3423x;

    /* renamed from: y */
    public final VelocityTracker f3424y;

    /* renamed from: z */
    public final int f3425z;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.jarvis.assistant.R.attr.switchStyle);
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f3398P == null) {
            this.f3398P = new C1862v(this);
        }
        return this.f3398P;
    }

    private boolean getTargetCheckedState() {
        return this.f3383A > 0.5f;
    }

    private int getThumbOffset() {
        boolean z2 = AbstractC1835h1.f6349a;
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f3383A : this.f3383A) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f3406g;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f3400R;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f3401b;
        Rect m4102b = drawable2 != null ? AbstractC1843l0.m4102b(drawable2) : AbstractC1843l0.f6386c;
        return ((((this.f3384B - this.f3386D) - rect.left) - rect.right) - m4102b.left) - m4102b.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f3417r = charSequence;
        C1862v emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod mo997J0 = ((AbstractC0415l) emojiTextViewHelper.f6449b.f95c).mo997J0(this.f3396N);
        if (mo997J0 != null) {
            charSequence = mo997J0.getTransformation(charSequence, this);
        }
        this.f3418s = charSequence;
        this.f3395M = null;
        if (this.f3419t) {
            m2124d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f3415p = charSequence;
        C1862v emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod mo997J0 = ((AbstractC0415l) emojiTextViewHelper.f6449b.f95c).mo997J0(this.f3396N);
        if (mo997J0 != null) {
            charSequence = mo997J0.getTransformation(charSequence, this);
        }
        this.f3416q = charSequence;
        this.f3394L = null;
        if (this.f3419t) {
            m2124d();
        }
    }

    /* renamed from: a */
    public final void m2121a() {
        Drawable drawable = this.f3401b;
        if (drawable != null) {
            if (this.f3404e || this.f3405f) {
                Drawable mutate = drawable.mutate();
                this.f3401b = mutate;
                if (this.f3404e) {
                    AbstractC0265a.m675h(mutate, this.f3402c);
                }
                if (this.f3405f) {
                    AbstractC0265a.m676i(this.f3401b, this.f3403d);
                }
                if (this.f3401b.isStateful()) {
                    this.f3401b.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: b */
    public final void m2122b() {
        Drawable drawable = this.f3406g;
        if (drawable != null) {
            if (this.f3409j || this.f3410k) {
                Drawable mutate = drawable.mutate();
                this.f3406g = mutate;
                if (this.f3409j) {
                    AbstractC0265a.m675h(mutate, this.f3407h);
                }
                if (this.f3410k) {
                    AbstractC0265a.m676i(this.f3406g, this.f3408i);
                }
                if (this.f3406g.isStateful()) {
                    this.f3406g.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m2123c() {
        setTextOnInternal(this.f3415p);
        setTextOffInternal(this.f3417r);
        requestLayout();
    }

    /* renamed from: d */
    public final void m2124d() {
        if (this.f3399Q == null && ((AbstractC0415l) this.f3398P.f6449b.f95c).mo1004l0() && C0952j.f3141k != null) {
            C0952j m1965a = C0952j.m1965a();
            int m1966b = m1965a.m1966b();
            if (m1966b == 3 || m1966b == 0) {
                C1139h c1139h = new C1139h(this);
                this.f3399Q = c1139h;
                m1965a.m1970f(c1139h);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i3;
        int i4 = this.f3387E;
        int i5 = this.f3388F;
        int i6 = this.f3389G;
        int i7 = this.f3390H;
        int thumbOffset = getThumbOffset() + i4;
        Drawable drawable = this.f3401b;
        Rect m4102b = drawable != null ? AbstractC1843l0.m4102b(drawable) : AbstractC1843l0.f6386c;
        Drawable drawable2 = this.f3406g;
        Rect rect = this.f3400R;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i8 = rect.left;
            thumbOffset += i8;
            if (m4102b != null) {
                int i9 = m4102b.left;
                if (i9 > i8) {
                    i4 += i9 - i8;
                }
                int i10 = m4102b.top;
                int i11 = rect.top;
                i = i10 > i11 ? (i10 - i11) + i5 : i5;
                int i12 = m4102b.right;
                int i13 = rect.right;
                if (i12 > i13) {
                    i6 -= i12 - i13;
                }
                int i14 = m4102b.bottom;
                int i15 = rect.bottom;
                if (i14 > i15) {
                    i3 = i7 - (i14 - i15);
                    this.f3406g.setBounds(i4, i, i6, i3);
                }
            } else {
                i = i5;
            }
            i3 = i7;
            this.f3406g.setBounds(i4, i, i6, i3);
        }
        Drawable drawable3 = this.f3401b;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i16 = thumbOffset - rect.left;
            int i17 = thumbOffset + this.f3386D + rect.right;
            this.f3401b.setBounds(i16, i5, i17, i7);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC0265a.m673f(background, i16, i5, i17, i7);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f3, float f4) {
        super.drawableHotspotChanged(f3, f4);
        Drawable drawable = this.f3401b;
        if (drawable != null) {
            AbstractC0265a.m672e(drawable, f3, f4);
        }
        Drawable drawable2 = this.f3406g;
        if (drawable2 != null) {
            AbstractC0265a.m672e(drawable2, f3, f4);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3401b;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f3406g;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z2 = AbstractC1835h1.f6349a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f3384B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f3413n : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z2 = AbstractC1835h1.f6349a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f3384B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f3413n : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f3419t;
    }

    public boolean getSplitTrack() {
        return this.f3414o;
    }

    public int getSwitchMinWidth() {
        return this.f3412m;
    }

    public int getSwitchPadding() {
        return this.f3413n;
    }

    public CharSequence getTextOff() {
        return this.f3417r;
    }

    public CharSequence getTextOn() {
        return this.f3415p;
    }

    public Drawable getThumbDrawable() {
        return this.f3401b;
    }

    public final float getThumbPosition() {
        return this.f3383A;
    }

    public int getThumbTextPadding() {
        return this.f3411l;
    }

    public ColorStateList getThumbTintList() {
        return this.f3402c;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f3403d;
    }

    public Drawable getTrackDrawable() {
        return this.f3406g;
    }

    public ColorStateList getTrackTintList() {
        return this.f3407h;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f3408i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3401b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3406g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f3397O;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f3397O.end();
        this.f3397O = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f3382T);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f3406g;
        Rect rect = this.f3400R;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.f3388F;
        int i3 = this.f3390H;
        int i4 = i + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f3401b;
        if (drawable != null) {
            if (!this.f3414o || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect m4102b = AbstractC1843l0.m4102b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += m4102b.left;
                rect.right -= m4102b.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f3394L : this.f3395M;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f3393K;
            TextPaint textPaint = this.f3392J;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i4 + i5) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f3415p : this.f3417r;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int i6;
        int width;
        int i7;
        int i8;
        int i9;
        super.onLayout(z2, i, i3, i4, i5);
        int i10 = 0;
        if (this.f3401b != null) {
            Drawable drawable = this.f3406g;
            Rect rect = this.f3400R;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect m4102b = AbstractC1843l0.m4102b(this.f3401b);
            i6 = Math.max(0, m4102b.left - rect.left);
            i10 = Math.max(0, m4102b.right - rect.right);
        } else {
            i6 = 0;
        }
        boolean z3 = AbstractC1835h1.f6349a;
        if (getLayoutDirection() == 1) {
            i7 = getPaddingLeft() + i6;
            width = ((this.f3384B + i7) - i6) - i10;
        } else {
            width = (getWidth() - getPaddingRight()) - i10;
            i7 = (width - this.f3384B) + i6 + i10;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i11 = this.f3385C;
            int i12 = height - (i11 / 2);
            i8 = i11 + i12;
            i9 = i12;
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i8 = this.f3385C + i9;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.f3385C;
        }
        this.f3387E = i7;
        this.f3388F = i9;
        this.f3390H = i8;
        this.f3389G = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i3) {
        int i4;
        int i5;
        int i6 = 0;
        if (this.f3419t) {
            StaticLayout staticLayout = this.f3394L;
            TextPaint textPaint = this.f3392J;
            if (staticLayout == null) {
                CharSequence charSequence = this.f3416q;
                this.f3394L = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f3395M == null) {
                CharSequence charSequence2 = this.f3418s;
                this.f3395M = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f3401b;
        Rect rect = this.f3400R;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.f3401b.getIntrinsicWidth() - rect.left) - rect.right;
            i5 = this.f3401b.getIntrinsicHeight();
        } else {
            i4 = 0;
            i5 = 0;
        }
        this.f3386D = Math.max(this.f3419t ? (this.f3411l * 2) + Math.max(this.f3394L.getWidth(), this.f3395M.getWidth()) : 0, i4);
        Drawable drawable2 = this.f3406g;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i6 = this.f3406g.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i7 = rect.left;
        int i8 = rect.right;
        Drawable drawable3 = this.f3401b;
        if (drawable3 != null) {
            Rect m4102b = AbstractC1843l0.m4102b(drawable3);
            i7 = Math.max(i7, m4102b.left);
            i8 = Math.max(i8, m4102b.right);
        }
        int max = this.f3391I ? Math.max(this.f3412m, (this.f3386D * 2) + i7 + i8) : this.f3412m;
        int max2 = Math.max(i6, i5);
        this.f3384B = max;
        this.f3385C = max2;
        super.onMeasure(i, i3);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f3415p : this.f3417r;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r1 != 3) goto L82;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        VelocityTracker velocityTracker = this.f3424y;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f3421v;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i3 = this.f3420u;
                    if (i3 == 1) {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        float f3 = i;
                        if (Math.abs(x3 - this.f3422w) > f3 || Math.abs(y3 - this.f3423x) > f3) {
                            this.f3420u = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f3422w = x3;
                            this.f3423x = y3;
                            return true;
                        }
                    } else if (i3 == 2) {
                        float x4 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f4 = x4 - this.f3422w;
                        float f5 = thumbScrollRange != 0 ? f4 / thumbScrollRange : f4 > 0.0f ? 1.0f : -1.0f;
                        boolean z3 = AbstractC1835h1.f6349a;
                        if (getLayoutDirection() == 1) {
                            f5 = -f5;
                        }
                        float f6 = this.f3383A;
                        float f7 = f5 + f6;
                        float f8 = f7 >= 0.0f ? f7 > 1.0f ? 1.0f : f7 : 0.0f;
                        if (f8 != f6) {
                            this.f3422w = x4;
                            setThumbPosition(f8);
                        }
                        return true;
                    }
                }
            }
            if (this.f3420u == 2) {
                this.f3420u = 0;
                boolean z4 = motionEvent.getAction() == 1 && isEnabled();
                boolean isChecked = isChecked();
                if (z4) {
                    velocityTracker.computeCurrentVelocity(1000);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) > this.f3425z) {
                        boolean z5 = AbstractC1835h1.f6349a;
                        z2 = getLayoutDirection() != 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                    } else {
                        z2 = getTargetCheckedState();
                    }
                } else {
                    z2 = isChecked;
                }
                if (z2 != isChecked) {
                    playSoundEffect(0);
                }
                setChecked(z2);
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f3420u = 0;
            velocityTracker.clear();
        } else {
            float x5 = motionEvent.getX();
            float y4 = motionEvent.getY();
            if (isEnabled() && this.f3401b != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f3401b;
                Rect rect = this.f3400R;
                drawable.getPadding(rect);
                int i4 = this.f3388F - i;
                int i5 = (this.f3387E + thumbOffset) - i;
                int i6 = this.f3386D + i5 + rect.left + rect.right + i;
                int i7 = this.f3390H + i;
                if (x5 > i5 && x5 < i6 && y4 > i4 && y4 < i7) {
                    this.f3420u = 1;
                    this.f3422w = x5;
                    this.f3423x = y4;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m4121c(z2);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        super.setChecked(z2);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f3415p;
                if (obj == null) {
                    obj = getResources().getString(com.jarvis.assistant.R.string.abc_capital_on);
                }
                Object obj2 = obj;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                new C0581z(com.jarvis.assistant.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m1137f(this, obj2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj3 = this.f3417r;
            if (obj3 == null) {
                obj3 = getResources().getString(com.jarvis.assistant.R.string.abc_capital_off);
            }
            Object obj4 = obj3;
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            new C0581z(com.jarvis.assistant.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m1137f(this, obj4);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f3397O;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f3381S, isChecked ? 1.0f : 0.0f);
        this.f3397O = ofFloat;
        ofFloat.setDuration(250L);
        this.f3397O.setAutoCancel(true);
        this.f3397O.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0979a.m2042d0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().m4122d(z2);
        setTextOnInternal(this.f3415p);
        setTextOffInternal(this.f3417r);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z2) {
        this.f3391I = z2;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m4119a(inputFilterArr));
    }

    public void setShowText(boolean z2) {
        if (this.f3419t != z2) {
            this.f3419t = z2;
            requestLayout();
            if (z2) {
                m2124d();
            }
        }
    }

    public void setSplitTrack(boolean z2) {
        this.f3414o = z2;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f3412m = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f3413n = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f3392J;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f3417r;
        if (obj == null) {
            obj = getResources().getString(com.jarvis.assistant.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        new C0581z(com.jarvis.assistant.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m1137f(this, obj);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f3415p;
        if (obj == null) {
            obj = getResources().getString(com.jarvis.assistant.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        new C0581z(com.jarvis.assistant.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m1137f(this, obj);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3401b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3401b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f3) {
        this.f3383A = f3;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f3411l = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f3402c = colorStateList;
        this.f3404e = true;
        m2121a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f3403d = mode;
        this.f3405f = true;
        m2121a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3406g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3406g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f3407h = colorStateList;
        this.f3409j = true;
        m2122b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f3408i = mode;
        this.f3410k = true;
        m2122b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3401b || drawable == this.f3406g;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int resourceId;
        this.f3402c = null;
        this.f3403d = null;
        this.f3404e = false;
        this.f3405f = false;
        this.f3407h = null;
        this.f3408i = null;
        this.f3409j = false;
        this.f3410k = false;
        this.f3424y = VelocityTracker.obtain();
        this.f3391I = true;
        this.f3400R = new Rect();
        AbstractC1795R0.m4043a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f3392J = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC1399a.f5124v;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, i);
        AbstractC0521P.m1223k(this, context, iArr, attributeSet, (TypedArray) m589t.f886c, i);
        Drawable m601l = m589t.m601l(2);
        this.f3401b = m601l;
        if (m601l != null) {
            m601l.setCallback(this);
        }
        Drawable m601l2 = m589t.m601l(11);
        this.f3406g = m601l2;
        if (m601l2 != null) {
            m601l2.setCallback(this);
        }
        TypedArray typedArray = (TypedArray) m589t.f886c;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f3419t = typedArray.getBoolean(3, true);
        this.f3411l = typedArray.getDimensionPixelSize(8, 0);
        this.f3412m = typedArray.getDimensionPixelSize(5, 0);
        this.f3413n = typedArray.getDimensionPixelSize(6, 0);
        this.f3414o = typedArray.getBoolean(4, false);
        ColorStateList m600k = m589t.m600k(9);
        if (m600k != null) {
            this.f3402c = m600k;
            this.f3404e = true;
        }
        PorterDuff.Mode m4103c = AbstractC1843l0.m4103c(typedArray.getInt(10, -1), null);
        if (this.f3403d != m4103c) {
            this.f3403d = m4103c;
            this.f3405f = true;
        }
        if (this.f3404e || this.f3405f) {
            m2121a();
        }
        ColorStateList m600k2 = m589t.m600k(12);
        if (m600k2 != null) {
            this.f3407h = m600k2;
            this.f3409j = true;
        }
        PorterDuff.Mode m4103c2 = AbstractC1843l0.m4103c(typedArray.getInt(13, -1), null);
        if (this.f3408i != m4103c2) {
            this.f3408i = m4103c2;
            this.f3410k = true;
        }
        if (this.f3409j || this.f3410k) {
            m2122b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC1399a.f5125w);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC0415l.m961c0(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f3393K = colorStateList;
            } else {
                this.f3393K = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f3 = dimensionPixelSize;
                if (f3 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f3);
                    requestLayout();
                }
            }
            int i3 = obtainStyledAttributes.getInt(1, -1);
            int i4 = obtainStyledAttributes.getInt(2, -1);
            Typeface typeface = i3 != 1 ? i3 != 2 ? i3 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i4 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i4) : Typeface.create(typeface, i4);
                setSwitchTypeface(defaultFromStyle);
                int i5 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i4;
                textPaint.setFakeBoldText((i5 & 1) != 0);
                textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C1513a c1513a = new C1513a();
                c1513a.f5518a = context2.getResources().getConfiguration().locale;
                this.f3396N = c1513a;
            } else {
                this.f3396N = null;
            }
            setTextOnInternal(this.f3415p);
            setTextOffInternal(this.f3417r);
            obtainStyledAttributes.recycle();
        }
        new C1802V(this).m4061f(attributeSet, i);
        m589t.m610w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3421v = viewConfiguration.getScaledTouchSlop();
        this.f3425z = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m4120b(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
