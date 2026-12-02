package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Function;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import p001A0.C0002b;
import p017E0.C0176c;
import p028H.AbstractC0266b;
import p028H.InterfaceC0271g;
import p037J0.C0366a;
import p037J0.C0367b;
import p037J0.C0368c;
import p037J0.C0369d;
import p037J0.C0371f;
import p037J0.InterfaceC0370e;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p049N.AbstractC0479h;
import p049N.C0473b;
import p052O0.AbstractC0496k;
import p052O0.C0494i;
import p052O0.InterfaceC0490e;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p064R0.C0709d;
import p068S0.AbstractC0726a;
import p075U0.C0757j;
import p075U0.InterfaceC0768u;
import p090Z0.AbstractC0969a;
import p141n.C1852q;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class Chip extends C1852q implements InterfaceC0370e, InterfaceC0768u, Checkable {

    /* renamed from: x */
    public static final Rect f4156x = new Rect();

    /* renamed from: y */
    public static final int[] f4157y = {R.attr.state_selected};

    /* renamed from: z */
    public static final int[] f4158z = {R.attr.state_checkable};

    /* renamed from: f */
    public C0371f f4159f;

    /* renamed from: g */
    public InsetDrawable f4160g;

    /* renamed from: h */
    public RippleDrawable f4161h;

    /* renamed from: i */
    public View.OnClickListener f4162i;

    /* renamed from: j */
    public CompoundButton.OnCheckedChangeListener f4163j;

    /* renamed from: k */
    public boolean f4164k;

    /* renamed from: l */
    public boolean f4165l;

    /* renamed from: m */
    public boolean f4166m;

    /* renamed from: n */
    public boolean f4167n;

    /* renamed from: o */
    public boolean f4168o;

    /* renamed from: p */
    public int f4169p;

    /* renamed from: q */
    public int f4170q;

    /* renamed from: r */
    public CharSequence f4171r;

    /* renamed from: s */
    public final C0369d f4172s;

    /* renamed from: t */
    public boolean f4173t;

    /* renamed from: u */
    public final Rect f4174u;

    /* renamed from: v */
    public final RectF f4175v;

    /* renamed from: w */
    public final C0367b f4176w;

    public Chip(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.jarvis.assistant.R.attr.chipStyle);
        int resourceId;
        int resourceId2;
        int resourceId3;
        this.f4174u = new Rect();
        this.f4175v = new RectF();
        this.f4176w = new C0367b(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        C0371f c0371f = new C0371f(context2, attributeSet);
        int[] iArr = AbstractC2397a.f8073d;
        TypedArray m1120f = AbstractC0496k.m1120f(c0371f.f1291f0, attributeSet, iArr, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        c0371f.f1265F0 = m1120f.hasValue(37);
        Context context3 = c0371f.f1291f0;
        ColorStateList m859B = AbstractC0407d.m859B(context3, m1120f, 24);
        if (c0371f.f1310y != m859B) {
            c0371f.f1310y = m859B;
            c0371f.onStateChange(c0371f.getState());
        }
        ColorStateList m859B2 = AbstractC0407d.m859B(context3, m1120f, 11);
        if (c0371f.f1312z != m859B2) {
            c0371f.f1312z = m859B2;
            c0371f.onStateChange(c0371f.getState());
        }
        float dimension = m1120f.getDimension(19, 0.0f);
        if (c0371f.f1254A != dimension) {
            c0371f.f1254A = dimension;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        if (m1120f.hasValue(12)) {
            c0371f.m751E(m1120f.getDimension(12, 0.0f));
        }
        c0371f.m756J(AbstractC0407d.m859B(context3, m1120f, 22));
        c0371f.m757K(m1120f.getDimension(23, 0.0f));
        c0371f.m766T(AbstractC0407d.m859B(context3, m1120f, 36));
        CharSequence text = m1120f.getText(5);
        text = text == null ? GeminiConstants.RELEASE_API_KEY : text;
        if (!TextUtils.equals(c0371f.f1264F, text)) {
            c0371f.f1264F = text;
            c0371f.f1297l0.f1863d = true;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        C0709d c0709d = (!m1120f.hasValue(0) || (resourceId3 = m1120f.getResourceId(0, 0)) == 0) ? null : new C0709d(context3, resourceId3);
        c0709d.f2366k = m1120f.getDimension(1, c0709d.f2366k);
        c0371f.m767U(c0709d);
        int i = m1120f.getInt(3, 0);
        if (i == 1) {
            c0371f.f1259C0 = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            c0371f.f1259C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            c0371f.f1259C0 = TextUtils.TruncateAt.END;
        }
        c0371f.m755I(m1120f.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            c0371f.m755I(m1120f.getBoolean(15, false));
        }
        c0371f.m752F(AbstractC0407d.m861F(context3, m1120f, 14));
        if (m1120f.hasValue(17)) {
            c0371f.m754H(AbstractC0407d.m859B(context3, m1120f, 17));
        }
        c0371f.m753G(m1120f.getDimension(16, -1.0f));
        c0371f.m763Q(m1120f.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            c0371f.m763Q(m1120f.getBoolean(26, false));
        }
        c0371f.m758L(AbstractC0407d.m861F(context3, m1120f, 25));
        c0371f.m762P(AbstractC0407d.m859B(context3, m1120f, 30));
        c0371f.m760N(m1120f.getDimension(28, 0.0f));
        c0371f.m747A(m1120f.getBoolean(6, false));
        c0371f.m750D(m1120f.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            c0371f.m750D(m1120f.getBoolean(8, false));
        }
        c0371f.m748B(AbstractC0407d.m861F(context3, m1120f, 7));
        if (m1120f.hasValue(9)) {
            c0371f.m749C(AbstractC0407d.m859B(context3, m1120f, 9));
        }
        c0371f.f1281V = (!m1120f.hasValue(39) || (resourceId2 = m1120f.getResourceId(39, 0)) == 0) ? null : C0002b.m3a(context3, resourceId2);
        c0371f.f1282W = (!m1120f.hasValue(33) || (resourceId = m1120f.getResourceId(33, 0)) == 0) ? null : C0002b.m3a(context3, resourceId);
        float dimension2 = m1120f.getDimension(21, 0.0f);
        if (c0371f.f1283X != dimension2) {
            c0371f.f1283X = dimension2;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        c0371f.m765S(m1120f.getDimension(35, 0.0f));
        c0371f.m764R(m1120f.getDimension(34, 0.0f));
        float dimension3 = m1120f.getDimension(41, 0.0f);
        if (c0371f.f1286a0 != dimension3) {
            c0371f.f1286a0 = dimension3;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        float dimension4 = m1120f.getDimension(40, 0.0f);
        if (c0371f.f1287b0 != dimension4) {
            c0371f.f1287b0 = dimension4;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        c0371f.m761O(m1120f.getDimension(29, 0.0f));
        c0371f.m759M(m1120f.getDimension(27, 0.0f));
        float dimension5 = m1120f.getDimension(13, 0.0f);
        if (c0371f.f1290e0 != dimension5) {
            c0371f.f1290e0 = dimension5;
            c0371f.invalidateSelf();
            c0371f.m776y();
        }
        c0371f.f1263E0 = m1120f.getDimensionPixelSize(4, Integer.MAX_VALUE);
        m1120f.recycle();
        AbstractC0496k.m1115a(context2, attributeSet, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC0496k.m1116b(context2, attributeSet, iArr, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action);
        this.f4168o = obtainStyledAttributes.getBoolean(32, false);
        this.f4170q = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        obtainStyledAttributes.recycle();
        setChipDrawable(c0371f);
        c0371f.m1645k(AbstractC0510E.m1150i(this));
        AbstractC0496k.m1115a(context2, attributeSet, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC0496k.m1116b(context2, attributeSet, iArr, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.f4172s = new C0369d(this, this);
        m2597e();
        if (!hasValue) {
            setOutlineProvider(new C0368c(this));
        }
        setChecked(this.f4164k);
        setText(c0371f.f1264F);
        setEllipsize(c0371f.f1259C0);
        m2600h();
        if (!this.f4159f.f1261D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m2599g();
        if (this.f4168o) {
            setMinHeight(this.f4170q);
        }
        this.f4169p = getLayoutDirection();
        super.setOnCheckedChangeListener(new C0366a(0, this));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f4175v;
        rectF.setEmpty();
        if (m2595c() && this.f4162i != null) {
            C0371f c0371f = this.f4159f;
            Rect bounds = c0371f.getBounds();
            rectF.setEmpty();
            if (c0371f.m770X()) {
                float f3 = c0371f.f1290e0 + c0371f.f1289d0 + c0371f.f1275P + c0371f.f1288c0 + c0371f.f1287b0;
                if (AbstractC0266b.m677a(c0371f) == 0) {
                    float f4 = bounds.right;
                    rectF.right = f4;
                    rectF.left = f4 - f3;
                } else {
                    float f5 = bounds.left;
                    rectF.left = f5;
                    rectF.right = f5 + f3;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i3 = (int) closeIconTouchBounds.top;
        int i4 = (int) closeIconTouchBounds.right;
        int i5 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f4174u;
        rect.set(i, i3, i4, i5);
        return rect;
    }

    private C0709d getTextAppearance() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1297l0.f1865f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.f4166m != z2) {
            this.f4166m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.f4165l != z2) {
            this.f4165l = z2;
            refreshDrawableState();
        }
    }

    /* renamed from: b */
    public final void m2594b(int i) {
        this.f4170q = i;
        if (!this.f4168o) {
            InsetDrawable insetDrawable = this.f4160g;
            if (insetDrawable == null) {
                int[] iArr = AbstractC0726a.f2409a;
                m2598f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f4160g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = AbstractC0726a.f2409a;
                    m2598f();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i - ((int) this.f4159f.f1254A));
        int max2 = Math.max(0, i - this.f4159f.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f4160g;
            if (insetDrawable2 == null) {
                int[] iArr3 = AbstractC0726a.f2409a;
                m2598f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f4160g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = AbstractC0726a.f2409a;
                    m2598f();
                    return;
                }
                return;
            }
        }
        int i3 = max2 > 0 ? max2 / 2 : 0;
        int i4 = max > 0 ? max / 2 : 0;
        if (this.f4160g != null) {
            Rect rect = new Rect();
            this.f4160g.getPadding(rect);
            if (rect.top == i4 && rect.bottom == i4 && rect.left == i3 && rect.right == i3) {
                int[] iArr5 = AbstractC0726a.f2409a;
                m2598f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f4160g = new InsetDrawable((Drawable) this.f4159f, i3, i4, i3, i4);
        int[] iArr6 = AbstractC0726a.f2409a;
        m2598f();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2595c() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            Object obj = c0371f.f1272M;
            if (obj != null) {
                if (obj instanceof InterfaceC0271g) {
                }
                if (obj == null) {
                    return true;
                }
            }
            obj = null;
            if (obj == null) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m2596d() {
        C0371f c0371f = this.f4159f;
        return c0371f != null && c0371f.f1277R;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.f4173t) {
            return super.dispatchHoverEvent(motionEvent);
        }
        C0369d c0369d = this.f4172s;
        AccessibilityManager accessibilityManager = c0369d.f3078h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                Chip chip = c0369d.f1251q;
                int i3 = (chip.m2595c() && chip.getCloseIconTouchBounds().contains(x3, y3)) ? 1 : 0;
                int i4 = c0369d.f3083m;
                if (i4 != i3) {
                    c0369d.f3083m = i3;
                    c0369d.m1868q(i3, 128);
                    c0369d.m1868q(i4, Function.MAX_NARGS);
                }
                if (i3 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i = c0369d.f3083m) != Integer.MIN_VALUE) {
                if (i == Integer.MIN_VALUE) {
                    return true;
                }
                c0369d.f3083m = Integer.MIN_VALUE;
                c0369d.m1868q(i, Function.MAX_NARGS);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f4173t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        C0369d c0369d = this.f4172s;
        c0369d.getClass();
        boolean z2 = false;
        int i = 0;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z3 = false;
                                while (i < repeatCount && c0369d.m1865m(i3, null)) {
                                    i++;
                                    z3 = true;
                                }
                                z2 = z3;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i4 = c0369d.f3082l;
                    if (i4 != Integer.MIN_VALUE) {
                        Chip chip = c0369d.f1251q;
                        if (i4 == 0) {
                            chip.performClick();
                        } else if (i4 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.f4162i;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f4173t) {
                                chip.f4172s.m1868q(1, 1);
                            }
                        }
                    }
                    z2 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z2 = c0369d.m1865m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z2 = c0369d.m1865m(1, null);
            }
        }
        if (!z2 || c0369d.f3082l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // p141n.C1852q, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        C0371f c0371f = this.f4159f;
        boolean z2 = false;
        if (c0371f != null && C0371f.m746x(c0371f.f1272M)) {
            C0371f c0371f2 = this.f4159f;
            ?? isEnabled = isEnabled();
            int i3 = isEnabled;
            if (this.f4167n) {
                i3 = isEnabled + 1;
            }
            int i4 = i3;
            if (this.f4166m) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (this.f4165l) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (isChecked()) {
                i6 = i5 + 1;
            }
            int[] iArr = new int[i6];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.f4167n) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.f4166m) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.f4165l) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(c0371f2.f1313z0, iArr)) {
                c0371f2.f1313z0 = iArr;
                if (c0371f2.m770X()) {
                    z2 = c0371f2.m777z(c0371f2.getState(), iArr);
                }
            }
        }
        if (z2) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m2597e() {
        C0371f c0371f;
        if (!m2595c() || (c0371f = this.f4159f) == null || !c0371f.f1271L || this.f4162i == null) {
            AbstractC0521P.m1224l(this, null);
            this.f4173t = false;
        } else {
            AbstractC0521P.m1224l(this, this.f4172s);
            this.f4173t = true;
        }
    }

    /* renamed from: f */
    public final void m2598f() {
        this.f4161h = new RippleDrawable(AbstractC0726a.m1552a(this.f4159f.f1262E), getBackgroundDrawable(), null);
        this.f4159f.getClass();
        RippleDrawable rippleDrawable = this.f4161h;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setBackground(rippleDrawable);
        m2599g();
    }

    /* renamed from: g */
    public final void m2599g() {
        C0371f c0371f;
        if (TextUtils.isEmpty(getText()) || (c0371f = this.f4159f) == null) {
            return;
        }
        int m774u = (int) (c0371f.m774u() + c0371f.f1290e0 + c0371f.f1287b0);
        C0371f c0371f2 = this.f4159f;
        int m773t = (int) (c0371f2.m773t() + c0371f2.f1283X + c0371f2.f1286a0);
        if (this.f4160g != null) {
            Rect rect = new Rect();
            this.f4160g.getPadding(rect);
            m773t += rect.left;
            m774u += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setPaddingRelative(m773t, paddingTop, m774u, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f4171r)) {
            return this.f4171r;
        }
        if (!m2596d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f4160g;
        return insetDrawable == null ? this.f4159f : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1279T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1280U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1312z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return Math.max(0.0f, c0371f.m775v());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f4159f;
    }

    public float getChipEndPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1290e0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        C0371f c0371f = this.f4159f;
        if (c0371f == null || (drawable = c0371f.f1267H) == 0) {
            return null;
        }
        boolean z2 = drawable instanceof InterfaceC0271g;
        Drawable drawable2 = drawable;
        if (z2) {
            drawable2 = null;
        }
        return drawable2;
    }

    public float getChipIconSize() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1269J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1268I;
        }
        return null;
    }

    public float getChipMinHeight() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1254A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1283X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1258C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1260D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        C0371f c0371f = this.f4159f;
        if (c0371f == null || (drawable = c0371f.f1272M) == 0) {
            return null;
        }
        boolean z2 = drawable instanceof InterfaceC0271g;
        Drawable drawable2 = drawable;
        if (z2) {
            drawable2 = null;
        }
        return drawable2;
    }

    public CharSequence getCloseIconContentDescription() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1276Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1289d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1275P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1288c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1274O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1259C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f4173t) {
            C0369d c0369d = this.f4172s;
            if (c0369d.f3082l == 1 || c0369d.f3081k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C0002b getHideMotionSpec() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1282W;
        }
        return null;
    }

    public float getIconEndPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1285Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1284Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1262E;
        }
        return null;
    }

    public C0757j getShapeAppearanceModel() {
        return this.f4159f.f2480b.f2463a;
    }

    public C0002b getShowMotionSpec() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1281V;
        }
        return null;
    }

    public float getTextEndPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1287b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            return c0371f.f1286a0;
        }
        return 0.0f;
    }

    /* renamed from: h */
    public final void m2600h() {
        TextPaint paint = getPaint();
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            paint.drawableState = c0371f.getState();
        }
        C0709d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m1541e(getContext(), paint, this.f4176w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0415l.m935F0(this, this.f4159f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f4157y);
        }
        if (m2596d()) {
            View.mergeDrawableStates(onCreateDrawableState, f4158z);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.f4173t) {
            C0369d c0369d = this.f4172s;
            int i3 = c0369d.f3082l;
            if (i3 != Integer.MIN_VALUE) {
                c0369d.m1863j(i3);
            }
            if (z2) {
                c0369d.m1865m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m2596d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f4169p != i) {
            this.f4169p = i;
            m2599g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f4165l) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z2 = true;
                    }
                }
                z2 = false;
            } else if (this.f4165l) {
                playSoundEffect(0);
                View.OnClickListener onClickListener = this.f4162i;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
                if (this.f4173t) {
                    this.f4172s.m1868q(1, 1);
                }
                z2 = true;
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z2 = true;
            }
            z2 = false;
        }
        return z2 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f4171r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4161h) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // p141n.C1852q, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4161h) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // p141n.C1852q, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m747A(z2);
        }
    }

    public void setCheckableResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m747A(c0371f.f1291f0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null) {
            this.f4164k = z2;
        } else if (c0371f.f1277R) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m748B(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m748B(AbstractC0415l.m962d0(c0371f.f1291f0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m749C(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m749C(AbstractC0415l.m961c0(c0371f.f1291f0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m750D(c0371f.f1291f0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1312z == colorStateList) {
            return;
        }
        c0371f.f1312z = colorStateList;
        c0371f.onStateChange(c0371f.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList m961c0;
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1312z == (m961c0 = AbstractC0415l.m961c0(c0371f.f1291f0, i))) {
            return;
        }
        c0371f.f1312z = m961c0;
        c0371f.onStateChange(c0371f.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m751E(f3);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m751E(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(C0371f c0371f) {
        C0371f c0371f2 = this.f4159f;
        if (c0371f2 != c0371f) {
            if (c0371f2 != null) {
                c0371f2.f1257B0 = new WeakReference(null);
            }
            this.f4159f = c0371f;
            c0371f.f1261D0 = false;
            c0371f.f1257B0 = new WeakReference(this);
            m2594b(this.f4170q);
        }
    }

    public void setChipEndPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1290e0 == f3) {
            return;
        }
        c0371f.f1290e0 = f3;
        c0371f.invalidateSelf();
        c0371f.m776y();
    }

    public void setChipEndPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float dimension = c0371f.f1291f0.getResources().getDimension(i);
            if (c0371f.f1290e0 != dimension) {
                c0371f.f1290e0 = dimension;
                c0371f.invalidateSelf();
                c0371f.m776y();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m752F(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m752F(AbstractC0415l.m962d0(c0371f.f1291f0, i));
        }
    }

    public void setChipIconSize(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m753G(f3);
        }
    }

    public void setChipIconSizeResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m753G(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m754H(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m754H(AbstractC0415l.m961c0(c0371f.f1291f0, i));
        }
    }

    public void setChipIconVisible(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m755I(c0371f.f1291f0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1254A == f3) {
            return;
        }
        c0371f.f1254A = f3;
        c0371f.invalidateSelf();
        c0371f.m776y();
    }

    public void setChipMinHeightResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float dimension = c0371f.f1291f0.getResources().getDimension(i);
            if (c0371f.f1254A != dimension) {
                c0371f.f1254A = dimension;
                c0371f.invalidateSelf();
                c0371f.m776y();
            }
        }
    }

    public void setChipStartPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1283X == f3) {
            return;
        }
        c0371f.f1283X = f3;
        c0371f.invalidateSelf();
        c0371f.m776y();
    }

    public void setChipStartPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float dimension = c0371f.f1291f0.getResources().getDimension(i);
            if (c0371f.f1283X != dimension) {
                c0371f.f1283X = dimension;
                c0371f.invalidateSelf();
                c0371f.m776y();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m756J(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m756J(AbstractC0415l.m961c0(c0371f.f1291f0, i));
        }
    }

    public void setChipStrokeWidth(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m757K(f3);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m757K(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m758L(drawable);
        }
        m2597e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1276Q == charSequence) {
            return;
        }
        String str = C0473b.f1755b;
        C0473b c0473b = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C0473b.f1758e : C0473b.f1757d;
        c0473b.getClass();
        C0176c c0176c = AbstractC0479h.f1765a;
        c0371f.f1276Q = c0473b.m1056c(charSequence);
        c0371f.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m759M(f3);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m759M(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m758L(AbstractC0415l.m962d0(c0371f.f1291f0, i));
        }
        m2597e();
    }

    public void setCloseIconSize(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m760N(f3);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m760N(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m761O(f3);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m761O(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m762P(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m762P(AbstractC0415l.m961c0(c0371f.f1291f0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // p141n.C1852q, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p141n.C1852q, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i3, int i4, int i5) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i3, i4, i5);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i3, int i4, int i5) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i3, i4, i5);
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m1645k(f3);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f4159f == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1259C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.f4168o = z2;
        m2594b(this.f4170q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C0002b c0002b) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1282W = c0002b;
        }
    }

    public void setHideMotionSpecResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1282W = C0002b.m3a(c0371f.f1291f0, i);
        }
    }

    public void setIconEndPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m764R(f3);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m764R(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m765S(f3);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m765S(c0371f.f1291f0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC0490e interfaceC0490e) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f4159f == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1263E0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4163j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f4162i = onClickListener;
        m2597e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m766T(colorStateList);
        }
        this.f4159f.getClass();
        m2598f();
    }

    public void setRippleColorResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m766T(AbstractC0415l.m961c0(c0371f.f1291f0, i));
            this.f4159f.getClass();
            m2598f();
        }
    }

    @Override // p075U0.InterfaceC0768u
    public void setShapeAppearanceModel(C0757j c0757j) {
        this.f4159f.setShapeAppearanceModel(c0757j);
    }

    public void setShowMotionSpec(C0002b c0002b) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1281V = c0002b;
        }
    }

    public void setShowMotionSpecResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.f1281V = C0002b.m3a(c0371f.f1291f0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (!z2) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = GeminiConstants.RELEASE_API_KEY;
        }
        super.setText(c0371f.f1261D0 ? null : charSequence, bufferType);
        C0371f c0371f2 = this.f4159f;
        if (c0371f2 == null || TextUtils.equals(c0371f2.f1264F, charSequence)) {
            return;
        }
        c0371f2.f1264F = charSequence;
        c0371f2.f1297l0.f1863d = true;
        c0371f2.invalidateSelf();
        c0371f2.m776y();
    }

    public void setTextAppearance(C0709d c0709d) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m767U(c0709d);
        }
        m2600h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1287b0 == f3) {
            return;
        }
        c0371f.f1287b0 = f3;
        c0371f.invalidateSelf();
        c0371f.m776y();
    }

    public void setTextEndPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float dimension = c0371f.f1291f0.getResources().getDimension(i);
            if (c0371f.f1287b0 != dimension) {
                c0371f.f1287b0 = dimension;
                c0371f.invalidateSelf();
                c0371f.m776y();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f3) {
        super.setTextSize(i, f3);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float applyDimension = TypedValue.applyDimension(i, f3, getResources().getDisplayMetrics());
            C0494i c0494i = c0371f.f1297l0;
            C0709d c0709d = c0494i.f1865f;
            if (c0709d != null) {
                c0709d.f2366k = applyDimension;
                c0494i.f1860a.setTextSize(applyDimension);
                c0371f.m776y();
                c0371f.invalidateSelf();
            }
        }
        m2600h();
    }

    public void setTextStartPadding(float f3) {
        C0371f c0371f = this.f4159f;
        if (c0371f == null || c0371f.f1286a0 == f3) {
            return;
        }
        c0371f.f1286a0 = f3;
        c0371f.invalidateSelf();
        c0371f.m776y();
    }

    public void setTextStartPaddingResource(int i) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            float dimension = c0371f.f1291f0.getResources().getDimension(i);
            if (c0371f.f1286a0 != dimension) {
                c0371f.f1286a0 = dimension;
                c0371f.invalidateSelf();
                c0371f.m776y();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m763Q(z2);
        }
        m2597e();
    }

    public void setCheckedIconVisible(boolean z2) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m750D(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m755I(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m767U(new C0709d(c0371f.f1291f0, i));
        }
        m2600h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C0371f c0371f = this.f4159f;
        if (c0371f != null) {
            c0371f.m767U(new C0709d(c0371f.f1291f0, i));
        }
        m2600h();
    }
}
