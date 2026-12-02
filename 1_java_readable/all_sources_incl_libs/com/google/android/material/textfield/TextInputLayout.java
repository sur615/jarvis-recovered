package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p004B.C0031a;
import p012D.RunnableC0140a;
import p015D2.C0168a;
import p016E.AbstractC0172b;
import p017E0.C0175b;
import p017E0.C0176c;
import p017E0.RunnableC0181h;
import p024G.AbstractC0226a;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0431b;
import p049N.AbstractC0479h;
import p049N.C0473b;
import p052O0.AbstractC0488c;
import p052O0.AbstractC0496k;
import p052O0.C0487b;
import p055P.AbstractC0512G;
import p055P.AbstractC0521P;
import p064R0.C0706a;
import p064R0.C0709d;
import p070S2.AbstractC0730a;
import p075U0.C0748a;
import p075U0.C0752e;
import p075U0.C0753f;
import p075U0.C0754g;
import p075U0.C0756i;
import p075U0.C0757j;
import p075U0.InterfaceC0750c;
import p084X0.C0878B;
import p084X0.C0884f;
import p084X0.C0885g;
import p084X0.C0887i;
import p084X0.C0889k;
import p084X0.C0892n;
import p084X0.C0895q;
import p084X0.C0896r;
import p084X0.C0899u;
import p084X0.C0901w;
import p084X0.C0903y;
import p084X0.C0904z;
import p084X0.InterfaceC0877A;
import p090Z0.AbstractC0969a;
import p092a.AbstractC0979a;
import p141n.AbstractC1843l0;
import p141n.C1810Z;
import p141n.C1856s;
import p165t0.AbstractC2089p;
import p165t0.C2080g;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: D0 */
    public static final int[][] f4324D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    public ColorStateList f4325A;

    /* renamed from: A0 */
    public boolean f4326A0;

    /* renamed from: B */
    public ColorStateList f4327B;

    /* renamed from: B0 */
    public boolean f4328B0;

    /* renamed from: C */
    public ColorStateList f4329C;

    /* renamed from: C0 */
    public boolean f4330C0;

    /* renamed from: D */
    public boolean f4331D;

    /* renamed from: E */
    public CharSequence f4332E;

    /* renamed from: F */
    public boolean f4333F;

    /* renamed from: G */
    public C0754g f4334G;

    /* renamed from: H */
    public C0754g f4335H;

    /* renamed from: I */
    public StateListDrawable f4336I;

    /* renamed from: J */
    public boolean f4337J;

    /* renamed from: K */
    public C0754g f4338K;

    /* renamed from: L */
    public C0754g f4339L;

    /* renamed from: M */
    public C0757j f4340M;

    /* renamed from: N */
    public boolean f4341N;

    /* renamed from: O */
    public final int f4342O;

    /* renamed from: P */
    public int f4343P;

    /* renamed from: Q */
    public int f4344Q;

    /* renamed from: R */
    public int f4345R;

    /* renamed from: S */
    public int f4346S;

    /* renamed from: T */
    public int f4347T;

    /* renamed from: U */
    public int f4348U;

    /* renamed from: V */
    public int f4349V;

    /* renamed from: W */
    public final Rect f4350W;

    /* renamed from: a0 */
    public final Rect f4351a0;

    /* renamed from: b */
    public final FrameLayout f4352b;

    /* renamed from: b0 */
    public final RectF f4353b0;

    /* renamed from: c */
    public final C0901w f4354c;

    /* renamed from: c0 */
    public Typeface f4355c0;

    /* renamed from: d */
    public final C0892n f4356d;

    /* renamed from: d0 */
    public ColorDrawable f4357d0;

    /* renamed from: e */
    public EditText f4358e;

    /* renamed from: e0 */
    public int f4359e0;

    /* renamed from: f */
    public CharSequence f4360f;

    /* renamed from: f0 */
    public final LinkedHashSet f4361f0;

    /* renamed from: g */
    public int f4362g;

    /* renamed from: g0 */
    public ColorDrawable f4363g0;

    /* renamed from: h */
    public int f4364h;

    /* renamed from: h0 */
    public int f4365h0;

    /* renamed from: i */
    public int f4366i;

    /* renamed from: i0 */
    public Drawable f4367i0;

    /* renamed from: j */
    public int f4368j;

    /* renamed from: j0 */
    public ColorStateList f4369j0;

    /* renamed from: k */
    public final C0896r f4370k;

    /* renamed from: k0 */
    public ColorStateList f4371k0;

    /* renamed from: l */
    public boolean f4372l;

    /* renamed from: l0 */
    public int f4373l0;

    /* renamed from: m */
    public int f4374m;

    /* renamed from: m0 */
    public int f4375m0;

    /* renamed from: n */
    public boolean f4376n;

    /* renamed from: n0 */
    public int f4377n0;

    /* renamed from: o */
    public InterfaceC0877A f4378o;

    /* renamed from: o0 */
    public ColorStateList f4379o0;

    /* renamed from: p */
    public C1810Z f4380p;

    /* renamed from: p0 */
    public int f4381p0;

    /* renamed from: q */
    public int f4382q;

    /* renamed from: q0 */
    public int f4383q0;

    /* renamed from: r */
    public int f4384r;

    /* renamed from: r0 */
    public int f4385r0;

    /* renamed from: s */
    public CharSequence f4386s;

    /* renamed from: s0 */
    public int f4387s0;

    /* renamed from: t */
    public boolean f4388t;

    /* renamed from: t0 */
    public int f4389t0;

    /* renamed from: u */
    public C1810Z f4390u;

    /* renamed from: u0 */
    public int f4391u0;

    /* renamed from: v */
    public ColorStateList f4392v;

    /* renamed from: v0 */
    public boolean f4393v0;

    /* renamed from: w */
    public int f4394w;

    /* renamed from: w0 */
    public final C0487b f4395w0;

    /* renamed from: x */
    public C2080g f4396x;

    /* renamed from: x0 */
    public boolean f4397x0;

    /* renamed from: y */
    public C2080g f4398y;

    /* renamed from: y0 */
    public boolean f4399y0;

    /* renamed from: z */
    public ColorStateList f4400z;

    /* renamed from: z0 */
    public ValueAnimator f4401z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, com.jarvis.assistant.R.attr.textInputStyle, com.jarvis.assistant.R.style.Widget_Design_TextInputLayout), attributeSet, com.jarvis.assistant.R.attr.textInputStyle);
        this.f4362g = -1;
        this.f4364h = -1;
        this.f4366i = -1;
        this.f4368j = -1;
        this.f4370k = new C0896r(this);
        this.f4378o = new C0168a(3);
        this.f4350W = new Rect();
        this.f4351a0 = new Rect();
        this.f4353b0 = new RectF();
        this.f4361f0 = new LinkedHashSet();
        C0487b c0487b = new C0487b(this);
        this.f4395w0 = c0487b;
        this.f4330C0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f4352b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC0001a.f2a;
        c0487b.f1799Q = linearInterpolator;
        c0487b.m1106h(false);
        c0487b.f1798P = linearInterpolator;
        c0487b.m1106h(false);
        if (c0487b.f1821g != 8388659) {
            c0487b.f1821g = 8388659;
            c0487b.m1106h(false);
        }
        int[] iArr = AbstractC2397a.f8068E;
        AbstractC0496k.m1115a(context2, attributeSet, com.jarvis.assistant.R.attr.textInputStyle, com.jarvis.assistant.R.style.Widget_Design_TextInputLayout);
        AbstractC0496k.m1116b(context2, attributeSet, iArr, com.jarvis.assistant.R.attr.textInputStyle, com.jarvis.assistant.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.jarvis.assistant.R.attr.textInputStyle, com.jarvis.assistant.R.style.Widget_Design_TextInputLayout);
        C0247h c0247h = new C0247h(context2, obtainStyledAttributes);
        C0901w c0901w = new C0901w(this, c0247h);
        this.f4354c = c0901w;
        this.f4331D = obtainStyledAttributes.getBoolean(48, true);
        setHint(obtainStyledAttributes.getText(4));
        this.f4399y0 = obtainStyledAttributes.getBoolean(47, true);
        this.f4397x0 = obtainStyledAttributes.getBoolean(42, true);
        if (obtainStyledAttributes.hasValue(6)) {
            setMinEms(obtainStyledAttributes.getInt(6, -1));
        } else if (obtainStyledAttributes.hasValue(3)) {
            setMinWidth(obtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setMaxEms(obtainStyledAttributes.getInt(5, -1));
        } else if (obtainStyledAttributes.hasValue(2)) {
            setMaxWidth(obtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f4340M = C0757j.m1653b(context2, attributeSet, com.jarvis.assistant.R.attr.textInputStyle, com.jarvis.assistant.R.style.Widget_Design_TextInputLayout).m1025a();
        this.f4342O = context2.getResources().getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f4344Q = obtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f4346S = obtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f4347T = obtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f4345R = this.f4346S;
        float dimension = obtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = obtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = obtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = obtainStyledAttributes.getDimension(11, -1.0f);
        C0431b m1656e = this.f4340M.m1656e();
        if (dimension >= 0.0f) {
            m1656e.f1525e = new C0748a(dimension);
        }
        if (dimension2 >= 0.0f) {
            m1656e.f1526f = new C0748a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            m1656e.f1527g = new C0748a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            m1656e.f1528h = new C0748a(dimension4);
        }
        this.f4340M = m1656e.m1025a();
        ColorStateList m858A = AbstractC0407d.m858A(context2, c0247h, 7);
        if (m858A != null) {
            int defaultColor = m858A.getDefaultColor();
            this.f4381p0 = defaultColor;
            this.f4349V = defaultColor;
            if (m858A.isStateful()) {
                this.f4383q0 = m858A.getColorForState(new int[]{-16842910}, -1);
                this.f4385r0 = m858A.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f4387s0 = m858A.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f4385r0 = this.f4381p0;
                ColorStateList m961c0 = AbstractC0415l.m961c0(context2, com.jarvis.assistant.R.color.mtrl_filled_background_color);
                this.f4383q0 = m961c0.getColorForState(new int[]{-16842910}, -1);
                this.f4387s0 = m961c0.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f4349V = 0;
            this.f4381p0 = 0;
            this.f4383q0 = 0;
            this.f4385r0 = 0;
            this.f4387s0 = 0;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            ColorStateList m600k = c0247h.m600k(1);
            this.f4371k0 = m600k;
            this.f4369j0 = m600k;
        }
        ColorStateList m858A2 = AbstractC0407d.m858A(context2, c0247h, 14);
        this.f4377n0 = obtainStyledAttributes.getColor(14, 0);
        this.f4373l0 = AbstractC0172b.m393a(context2, com.jarvis.assistant.R.color.mtrl_textinput_default_box_stroke_color);
        this.f4389t0 = AbstractC0172b.m393a(context2, com.jarvis.assistant.R.color.mtrl_textinput_disabled_color);
        this.f4375m0 = AbstractC0172b.m393a(context2, com.jarvis.assistant.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (m858A2 != null) {
            setBoxStrokeColorStateList(m858A2);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(AbstractC0407d.m858A(context2, c0247h, 15));
        }
        if (obtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(obtainStyledAttributes.getResourceId(49, 0));
        }
        this.f4327B = c0247h.m600k(24);
        this.f4329C = c0247h.m600k(25);
        int resourceId = obtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = obtainStyledAttributes.getText(35);
        int i = obtainStyledAttributes.getInt(34, 1);
        boolean z2 = obtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = obtainStyledAttributes.getResourceId(45, 0);
        boolean z3 = obtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = obtainStyledAttributes.getText(43);
        int resourceId3 = obtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = obtainStyledAttributes.getText(56);
        boolean z4 = obtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(obtainStyledAttributes.getInt(19, -1));
        this.f4384r = obtainStyledAttributes.getResourceId(22, 0);
        this.f4382q = obtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(obtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.f4382q);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f4384r);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (obtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(c0247h.m600k(41));
        }
        if (obtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(c0247h.m600k(46));
        }
        if (obtainStyledAttributes.hasValue(50)) {
            setHintTextColor(c0247h.m600k(50));
        }
        if (obtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(c0247h.m600k(23));
        }
        if (obtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(c0247h.m600k(21));
        }
        if (obtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(c0247h.m600k(58));
        }
        C0892n c0892n = new C0892n(this, c0247h);
        this.f4356d = c0892n;
        boolean z5 = obtainStyledAttributes.getBoolean(0, true);
        c0247h.m610w();
        setImportantForAccessibility(2);
        AbstractC0512G.m1184m(this, 1);
        frameLayout.addView(c0901w);
        frameLayout.addView(c0892n);
        addView(frameLayout);
        setEnabled(z5);
        setHelperTextEnabled(z3);
        setErrorEnabled(z2);
        setCounterEnabled(z4);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f4358e;
        if (!(editText instanceof AutoCompleteTextView) || AbstractC0979a.m2019B(editText)) {
            return this.f4334G;
        }
        int m1596x = AbstractC0730a.m1596x(this.f4358e, com.jarvis.assistant.R.attr.colorControlHighlight);
        int i = this.f4343P;
        int[][] iArr = f4324D0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            C0754g c0754g = this.f4334G;
            int i3 = this.f4349V;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC0730a.m1559F(m1596x, i3, 0.1f), i3}), c0754g, c0754g);
        }
        Context context = getContext();
        C0754g c0754g2 = this.f4334G;
        TypedValue m2027N = AbstractC0979a.m2027N(context, com.jarvis.assistant.R.attr.colorSurface, "TextInputLayout");
        int i4 = m2027N.resourceId;
        int m393a = i4 != 0 ? AbstractC0172b.m393a(context, i4) : m2027N.data;
        C0754g c0754g3 = new C0754g(c0754g2.f2480b.f2463a);
        int m1559F = AbstractC0730a.m1559F(m1596x, m393a, 0.1f);
        c0754g3.m1646l(new ColorStateList(iArr, new int[]{m1559F, 0}));
        c0754g3.setTint(m393a);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m1559F, m393a});
        C0754g c0754g4 = new C0754g(c0754g2.f2480b.f2463a);
        c0754g4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0754g3, c0754g4), c0754g2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f4336I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f4336I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f4336I.addState(new int[0], m2642f(false));
        }
        return this.f4336I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f4335H == null) {
            this.f4335H = m2642f(true);
        }
        return this.f4335H;
    }

    /* renamed from: k */
    public static void m2636k(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                m2636k((ViewGroup) childAt, z2);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f4358e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f4358e = editText;
        int i = this.f4362g;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.f4366i);
        }
        int i3 = this.f4364h;
        if (i3 != -1) {
            setMaxEms(i3);
        } else {
            setMaxWidth(this.f4368j);
        }
        this.f4337J = false;
        m2645i();
        setTextInputAccessibilityDelegate(new C0904z(this));
        Typeface typeface = this.f4358e.getTypeface();
        C0487b c0487b = this.f4395w0;
        c0487b.m1111m(typeface);
        float textSize = this.f4358e.getTextSize();
        if (c0487b.f1822h != textSize) {
            c0487b.f1822h = textSize;
            c0487b.m1106h(false);
        }
        int i4 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f4358e.getLetterSpacing();
        if (c0487b.f1805W != letterSpacing) {
            c0487b.f1805W = letterSpacing;
            c0487b.m1106h(false);
        }
        int gravity = this.f4358e.getGravity();
        int i5 = (gravity & (-113)) | 48;
        if (c0487b.f1821g != i5) {
            c0487b.f1821g = i5;
            c0487b.m1106h(false);
        }
        if (c0487b.f1819f != gravity) {
            c0487b.f1819f = gravity;
            c0487b.m1106h(false);
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        this.f4391u0 = editText.getMinimumHeight();
        this.f4358e.addTextChangedListener(new C0903y(this, editText));
        if (this.f4369j0 == null) {
            this.f4369j0 = this.f4358e.getHintTextColors();
        }
        if (this.f4331D) {
            if (TextUtils.isEmpty(this.f4332E)) {
                CharSequence hint = this.f4358e.getHint();
                this.f4360f = hint;
                setHint(hint);
                this.f4358e.setHint((CharSequence) null);
            }
            this.f4333F = true;
        }
        if (i4 >= 29) {
            m2651p();
        }
        if (this.f4380p != null) {
            m2649n(this.f4358e.getText());
        }
        m2653r();
        this.f4370k.m1827b();
        this.f4354c.bringToFront();
        C0892n c0892n = this.f4356d;
        c0892n.bringToFront();
        Iterator it = this.f4361f0.iterator();
        while (it.hasNext()) {
            ((C0889k) it.next()).m1805a(this);
        }
        c0892n.m1821m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m2656u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f4332E)) {
            return;
        }
        this.f4332E = charSequence;
        C0487b c0487b = this.f4395w0;
        if (charSequence == null || !TextUtils.equals(c0487b.f1783A, charSequence)) {
            c0487b.f1783A = charSequence;
            c0487b.f1784B = null;
            Bitmap bitmap = c0487b.f1787E;
            if (bitmap != null) {
                bitmap.recycle();
                c0487b.f1787E = null;
            }
            c0487b.m1106h(false);
        }
        if (this.f4393v0) {
            return;
        }
        m2646j();
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.f4388t == z2) {
            return;
        }
        if (z2) {
            C1810Z c1810z = this.f4390u;
            if (c1810z != null) {
                this.f4352b.addView(c1810z);
                this.f4390u.setVisibility(0);
            }
        } else {
            C1810Z c1810z2 = this.f4390u;
            if (c1810z2 != null) {
                c1810z2.setVisibility(8);
            }
            this.f4390u = null;
        }
        this.f4388t = z2;
    }

    /* renamed from: a */
    public final void m2637a(float f3) {
        int i = 1;
        C0487b c0487b = this.f4395w0;
        if (c0487b.f1811b == f3) {
            return;
        }
        if (this.f4401z0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f4401z0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC0407d.m878k0(getContext(), com.jarvis.assistant.R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f3b));
            this.f4401z0.setDuration(AbstractC0407d.m876j0(getContext(), com.jarvis.assistant.R.attr.motionDurationMedium4, 167));
            this.f4401z0.addUpdateListener(new C0175b(i, this));
        }
        this.f4401z0.setFloatValues(c0487b.f1811b, f3);
        this.f4401z0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f4352b;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m2655t();
        setEditText((EditText) view);
    }

    /* renamed from: b */
    public final void m2638b() {
        int i;
        int i3;
        C0754g c0754g = this.f4334G;
        if (c0754g == null) {
            return;
        }
        C0757j c0757j = c0754g.f2480b.f2463a;
        C0757j c0757j2 = this.f4340M;
        if (c0757j != c0757j2) {
            c0754g.setShapeAppearanceModel(c0757j2);
        }
        if (this.f4343P == 2 && (i = this.f4345R) > -1 && (i3 = this.f4348U) != 0) {
            C0754g c0754g2 = this.f4334G;
            c0754g2.f2480b.f2472j = i;
            c0754g2.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i3);
            C0753f c0753f = c0754g2.f2480b;
            if (c0753f.f2466d != valueOf) {
                c0753f.f2466d = valueOf;
                c0754g2.onStateChange(c0754g2.getState());
            }
        }
        int i4 = this.f4349V;
        if (this.f4343P == 1) {
            i4 = AbstractC0226a.m543c(this.f4349V, AbstractC0730a.m1595w(getContext(), com.jarvis.assistant.R.attr.colorSurface, 0));
        }
        this.f4349V = i4;
        this.f4334G.m1646l(ColorStateList.valueOf(i4));
        C0754g c0754g3 = this.f4338K;
        if (c0754g3 != null && this.f4339L != null) {
            if (this.f4345R > -1 && this.f4348U != 0) {
                c0754g3.m1646l(this.f4358e.isFocused() ? ColorStateList.valueOf(this.f4373l0) : ColorStateList.valueOf(this.f4348U));
                this.f4339L.m1646l(ColorStateList.valueOf(this.f4348U));
            }
            invalidate();
        }
        m2654s();
    }

    /* renamed from: c */
    public final int m2639c() {
        float m1103d;
        if (!this.f4331D) {
            return 0;
        }
        int i = this.f4343P;
        C0487b c0487b = this.f4395w0;
        if (i == 0) {
            m1103d = c0487b.m1103d();
        } else {
            if (i != 2) {
                return 0;
            }
            m1103d = c0487b.m1103d() / 2.0f;
        }
        return (int) m1103d;
    }

    /* renamed from: d */
    public final C2080g m2640d() {
        C2080g c2080g = new C2080g();
        c2080g.f6959d = AbstractC0407d.m876j0(getContext(), com.jarvis.assistant.R.attr.motionDurationShort2, 87);
        c2080g.f6960e = AbstractC0407d.m878k0(getContext(), com.jarvis.assistant.R.attr.motionEasingLinearInterpolator, AbstractC0001a.f2a);
        return c2080g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f4358e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f4360f != null) {
            boolean z2 = this.f4333F;
            this.f4333F = false;
            CharSequence hint = editText.getHint();
            this.f4358e.setHint(this.f4360f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f4358e.setHint(hint);
                this.f4333F = z2;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.f4352b;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
            View childAt = frameLayout.getChildAt(i3);
            ViewStructure newChild = viewStructure.newChild(i3);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f4358e) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f4328B0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f4328B0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C0754g c0754g;
        int i;
        super.draw(canvas);
        boolean z2 = this.f4331D;
        C0487b c0487b = this.f4395w0;
        if (z2) {
            c0487b.getClass();
            int save = canvas.save();
            if (c0487b.f1784B != null) {
                RectF rectF = c0487b.f1817e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = c0487b.f1796N;
                    textPaint.setTextSize(c0487b.f1789G);
                    float f3 = c0487b.f1830p;
                    float f4 = c0487b.f1831q;
                    float f5 = c0487b.f1788F;
                    if (f5 != 1.0f) {
                        canvas.scale(f5, f5, f3, f4);
                    }
                    if (c0487b.f1816d0 <= 1 || c0487b.f1785C) {
                        canvas.translate(f3, f4);
                        c0487b.f1807Y.draw(canvas);
                    } else {
                        float lineStart = c0487b.f1830p - c0487b.f1807Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f4);
                        float f6 = alpha;
                        textPaint.setAlpha((int) (c0487b.f1812b0 * f6));
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 31) {
                            float f7 = c0487b.f1790H;
                            float f8 = c0487b.f1791I;
                            float f9 = c0487b.f1792J;
                            int i4 = c0487b.f1793K;
                            textPaint.setShadowLayer(f7, f8, f9, AbstractC0226a.m545e(i4, (textPaint.getAlpha() * Color.alpha(i4)) / 255));
                        }
                        c0487b.f1807Y.draw(canvas);
                        textPaint.setAlpha((int) (c0487b.f1810a0 * f6));
                        if (i3 >= 31) {
                            float f10 = c0487b.f1790H;
                            float f11 = c0487b.f1791I;
                            float f12 = c0487b.f1792J;
                            int i5 = c0487b.f1793K;
                            textPaint.setShadowLayer(f10, f11, f12, AbstractC0226a.m545e(i5, (Color.alpha(i5) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = c0487b.f1807Y.getLineBaseline(0);
                        CharSequence charSequence = c0487b.f1814c0;
                        float f13 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, textPaint);
                        if (i3 >= 31) {
                            textPaint.setShadowLayer(c0487b.f1790H, c0487b.f1791I, c0487b.f1792J, c0487b.f1793K);
                        }
                        String trim = c0487b.f1814c0.toString().trim();
                        if (trim.endsWith("…")) {
                            i = 0;
                            trim = trim.substring(0, trim.length() - 1);
                        } else {
                            i = 0;
                        }
                        String str = trim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(c0487b.f1807Y.getLineEnd(i), str.length()), 0.0f, f13, (Paint) textPaint);
                    }
                    canvas.restoreToCount(save);
                }
            }
        }
        if (this.f4339L == null || (c0754g = this.f4338K) == null) {
            return;
        }
        c0754g.draw(canvas);
        if (this.f4358e.isFocused()) {
            Rect bounds = this.f4339L.getBounds();
            Rect bounds2 = this.f4338K.getBounds();
            float f14 = c0487b.f1811b;
            int centerX = bounds2.centerX();
            bounds.left = AbstractC0001a.m2c(centerX, bounds2.left, f14);
            bounds.right = AbstractC0001a.m2c(centerX, bounds2.right, f14);
            this.f4339L.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void drawableStateChanged() {
        boolean z2;
        ColorStateList colorStateList;
        if (this.f4326A0) {
            return;
        }
        this.f4326A0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C0487b c0487b = this.f4395w0;
        if (c0487b != null) {
            c0487b.f1794L = drawableState;
            ColorStateList colorStateList2 = c0487b.f1825k;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c0487b.f1824j) != null && colorStateList.isStateful())) {
                c0487b.m1106h(false);
                z2 = true;
                if (this.f4358e != null) {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    m2656u(isLaidOut() && isEnabled(), false);
                }
                m2653r();
                m2659x();
                if (z2) {
                    invalidate();
                }
                this.f4326A0 = false;
            }
        }
        z2 = false;
        if (this.f4358e != null) {
        }
        m2653r();
        m2659x();
        if (z2) {
        }
        this.f4326A0 = false;
    }

    /* renamed from: e */
    public final boolean m2641e() {
        return this.f4331D && !TextUtils.isEmpty(this.f4332E) && (this.f4334G instanceof C0885g);
    }

    /* renamed from: f */
    public final C0754g m2642f(boolean z2) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_shape_corner_size_small_component);
        float f3 = z2 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f4358e;
        float popupElevation = editText instanceof C0899u ? ((C0899u) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.jarvis.assistant.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C0756i c0756i = new C0756i();
        C0756i c0756i2 = new C0756i();
        C0756i c0756i3 = new C0756i();
        C0756i c0756i4 = new C0756i();
        C0752e c0752e = new C0752e();
        C0752e c0752e2 = new C0752e();
        C0752e c0752e3 = new C0752e();
        C0752e c0752e4 = new C0752e();
        C0748a c0748a = new C0748a(f3);
        C0748a c0748a2 = new C0748a(f3);
        C0748a c0748a3 = new C0748a(dimensionPixelOffset);
        C0748a c0748a4 = new C0748a(dimensionPixelOffset);
        C0757j c0757j = new C0757j();
        c0757j.f2503a = c0756i;
        c0757j.f2504b = c0756i2;
        c0757j.f2505c = c0756i3;
        c0757j.f2506d = c0756i4;
        c0757j.f2507e = c0748a;
        c0757j.f2508f = c0748a2;
        c0757j.f2509g = c0748a4;
        c0757j.f2510h = c0748a3;
        c0757j.f2511i = c0752e;
        c0757j.f2512j = c0752e2;
        c0757j.f2513k = c0752e3;
        c0757j.f2514l = c0752e4;
        EditText editText2 = this.f4358e;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof C0899u ? ((C0899u) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = C0754g.f2479x;
            TypedValue m2027N = AbstractC0979a.m2027N(context, com.jarvis.assistant.R.attr.colorSurface, C0754g.class.getSimpleName());
            int i = m2027N.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i != 0 ? AbstractC0172b.m393a(context, i) : m2027N.data);
        }
        C0754g c0754g = new C0754g();
        c0754g.m1643i(context);
        c0754g.m1646l(dropDownBackgroundTintList);
        c0754g.m1645k(popupElevation);
        c0754g.setShapeAppearanceModel(c0757j);
        C0753f c0753f = c0754g.f2480b;
        if (c0753f.f2469g == null) {
            c0753f.f2469g = new Rect();
        }
        c0754g.f2480b.f2469g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        c0754g.invalidateSelf();
        return c0754g;
    }

    /* renamed from: g */
    public final int m2643g(int i, boolean z2) {
        return ((z2 || getPrefixText() == null) ? (!z2 || getSuffixText() == null) ? this.f4358e.getCompoundPaddingLeft() : this.f4356d.m1811c() : this.f4354c.m1839a()) + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f4358e;
        if (editText == null) {
            return super.getBaseline();
        }
        return m2639c() + getPaddingTop() + editText.getBaseline();
    }

    public C0754g getBoxBackground() {
        int i = this.f4343P;
        if (i == 1 || i == 2) {
            return this.f4334G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f4349V;
    }

    public int getBoxBackgroundMode() {
        return this.f4343P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f4344Q;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean m1119e = AbstractC0496k.m1119e(this);
        RectF rectF = this.f4353b0;
        return m1119e ? this.f4340M.f2510h.mo1604a(rectF) : this.f4340M.f2509g.mo1604a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean m1119e = AbstractC0496k.m1119e(this);
        RectF rectF = this.f4353b0;
        return m1119e ? this.f4340M.f2509g.mo1604a(rectF) : this.f4340M.f2510h.mo1604a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean m1119e = AbstractC0496k.m1119e(this);
        RectF rectF = this.f4353b0;
        return m1119e ? this.f4340M.f2507e.mo1604a(rectF) : this.f4340M.f2508f.mo1604a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean m1119e = AbstractC0496k.m1119e(this);
        RectF rectF = this.f4353b0;
        return m1119e ? this.f4340M.f2508f.mo1604a(rectF) : this.f4340M.f2507e.mo1604a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f4377n0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f4379o0;
    }

    public int getBoxStrokeWidth() {
        return this.f4346S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f4347T;
    }

    public int getCounterMaxLength() {
        return this.f4374m;
    }

    public CharSequence getCounterOverflowDescription() {
        C1810Z c1810z;
        if (this.f4372l && this.f4376n && (c1810z = this.f4380p) != null) {
            return c1810z.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f4325A;
    }

    public ColorStateList getCounterTextColor() {
        return this.f4400z;
    }

    public ColorStateList getCursorColor() {
        return this.f4327B;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f4329C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f4369j0;
    }

    public EditText getEditText() {
        return this.f4358e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f4356d.f2975h.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f4356d.f2975h.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f4356d.f2981n;
    }

    public int getEndIconMode() {
        return this.f4356d.f2977j;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f4356d.f2982o;
    }

    public CheckableImageButton getEndIconView() {
        return this.f4356d.f2975h;
    }

    public CharSequence getError() {
        C0896r c0896r = this.f4370k;
        if (c0896r.f3019q) {
            return c0896r.f3018p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f4370k.f3022t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f4370k.f3021s;
    }

    public int getErrorCurrentTextColors() {
        C1810Z c1810z = this.f4370k.f3020r;
        if (c1810z != null) {
            return c1810z.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f4356d.f2971d.getDrawable();
    }

    public CharSequence getHelperText() {
        C0896r c0896r = this.f4370k;
        if (c0896r.f3026x) {
            return c0896r.f3025w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C1810Z c1810z = this.f4370k.f3027y;
        if (c1810z != null) {
            return c1810z.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f4331D) {
            return this.f4332E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f4395w0.m1103d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C0487b c0487b = this.f4395w0;
        return c0487b.m1104e(c0487b.f1825k);
    }

    public ColorStateList getHintTextColor() {
        return this.f4371k0;
    }

    public InterfaceC0877A getLengthCounter() {
        return this.f4378o;
    }

    public int getMaxEms() {
        return this.f4364h;
    }

    public int getMaxWidth() {
        return this.f4368j;
    }

    public int getMinEms() {
        return this.f4362g;
    }

    public int getMinWidth() {
        return this.f4366i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f4356d.f2975h.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f4356d.f2975h.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f4388t) {
            return this.f4386s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f4394w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f4392v;
    }

    public CharSequence getPrefixText() {
        return this.f4354c.f3047d;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f4354c.f3046c.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f4354c.f3046c;
    }

    public C0757j getShapeAppearanceModel() {
        return this.f4340M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f4354c.f3048e.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f4354c.f3048e.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f4354c.f3051h;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f4354c.f3052i;
    }

    public CharSequence getSuffixText() {
        return this.f4356d.f2984q;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f4356d.f2985r.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f4356d.f2985r;
    }

    public Typeface getTypeface() {
        return this.f4355c0;
    }

    /* renamed from: h */
    public final int m2644h(int i, boolean z2) {
        return i - ((z2 || getSuffixText() == null) ? (!z2 || getPrefixText() == null) ? this.f4358e.getCompoundPaddingRight() : this.f4354c.m1839a() : this.f4356d.m1811c());
    }

    /* renamed from: i */
    public final void m2645i() {
        int i = this.f4343P;
        if (i == 0) {
            this.f4334G = null;
            this.f4338K = null;
            this.f4339L = null;
        } else if (i == 1) {
            this.f4334G = new C0754g(this.f4340M);
            this.f4338K = new C0754g();
            this.f4339L = new C0754g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f4343P + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f4331D || (this.f4334G instanceof C0885g)) {
                this.f4334G = new C0754g(this.f4340M);
            } else {
                C0757j c0757j = this.f4340M;
                int i3 = C0885g.f2944z;
                if (c0757j == null) {
                    c0757j = new C0757j();
                }
                C0884f c0884f = new C0884f(c0757j, new RectF());
                C0885g c0885g = new C0885g(c0884f);
                c0885g.f2945y = c0884f;
                this.f4334G = c0885g;
            }
            this.f4338K = null;
            this.f4339L = null;
        }
        m2654s();
        m2659x();
        if (this.f4343P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f4344Q = getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (AbstractC0407d.m865U(getContext())) {
                this.f4344Q = getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f4358e != null && this.f4343P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f4358e;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f4358e.getPaddingEnd(), getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (AbstractC0407d.m865U(getContext())) {
                EditText editText2 = this.f4358e;
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f4358e.getPaddingEnd(), getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f4343P != 0) {
            m2655t();
        }
        EditText editText3 = this.f4358e;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i4 = this.f4343P;
                if (i4 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i4 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* renamed from: j */
    public final void m2646j() {
        float f3;
        float f4;
        float f5;
        RectF rectF;
        float f6;
        int i;
        int i3;
        if (m2641e()) {
            int width = this.f4358e.getWidth();
            int gravity = this.f4358e.getGravity();
            C0487b c0487b = this.f4395w0;
            boolean m1101b = c0487b.m1101b(c0487b.f1783A);
            c0487b.f1785C = m1101b;
            Rect rect = c0487b.f1815d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (m1101b) {
                        i3 = rect.left;
                        f5 = i3;
                    } else {
                        f3 = rect.right;
                        f4 = c0487b.f1808Z;
                    }
                } else if (m1101b) {
                    f3 = rect.right;
                    f4 = c0487b.f1808Z;
                } else {
                    i3 = rect.left;
                    f5 = i3;
                }
                float max = Math.max(f5, rect.left);
                rectF = this.f4353b0;
                rectF.left = max;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f6 = (width / 2.0f) + (c0487b.f1808Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c0487b.f1785C) {
                        f6 = max + c0487b.f1808Z;
                    } else {
                        i = rect.right;
                        f6 = i;
                    }
                } else if (c0487b.f1785C) {
                    i = rect.right;
                    f6 = i;
                } else {
                    f6 = c0487b.f1808Z + max;
                }
                rectF.right = Math.min(f6, rect.right);
                rectF.bottom = c0487b.m1103d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f7 = rectF.left;
                float f8 = this.f4342O;
                rectF.left = f7 - f8;
                rectF.right += f8;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f4345R);
                C0885g c0885g = (C0885g) this.f4334G;
                c0885g.getClass();
                c0885g.m1796r(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f3 = width / 2.0f;
            f4 = c0487b.f1808Z / 2.0f;
            f5 = f3 - f4;
            float max2 = Math.max(f5, rect.left);
            rectF = this.f4353b0;
            rectF.left = max2;
            rectF.top = rect.top;
            if (gravity != 17) {
            }
            f6 = (width / 2.0f) + (c0487b.f1808Z / 2.0f);
            rectF.right = Math.min(f6, rect.right);
            rectF.bottom = c0487b.m1103d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    /* renamed from: l */
    public final void m2647l(C1810Z c1810z, int i) {
        try {
            c1810z.setTextAppearance(i);
            if (c1810z.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c1810z.setTextAppearance(com.jarvis.assistant.R.style.TextAppearance_AppCompat_Caption);
        c1810z.setTextColor(AbstractC0172b.m393a(getContext(), com.jarvis.assistant.R.color.design_error));
    }

    /* renamed from: m */
    public final boolean m2648m() {
        C0896r c0896r = this.f4370k;
        return (c0896r.f3017o != 1 || c0896r.f3020r == null || TextUtils.isEmpty(c0896r.f3018p)) ? false : true;
    }

    /* renamed from: n */
    public final void m2649n(Editable editable) {
        ((C0168a) this.f4378o).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z2 = this.f4376n;
        int i = this.f4374m;
        String str = null;
        if (i == -1) {
            this.f4380p.setText(String.valueOf(length));
            this.f4380p.setContentDescription(null);
            this.f4376n = false;
        } else {
            this.f4376n = length > i;
            Context context = getContext();
            this.f4380p.setContentDescription(context.getString(this.f4376n ? com.jarvis.assistant.R.string.character_counter_overflowed_content_description : com.jarvis.assistant.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f4374m)));
            if (z2 != this.f4376n) {
                m2650o();
            }
            String str2 = C0473b.f1755b;
            C0473b c0473b = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C0473b.f1758e : C0473b.f1757d;
            C1810Z c1810z = this.f4380p;
            String string = getContext().getString(com.jarvis.assistant.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f4374m));
            if (string == null) {
                c0473b.getClass();
            } else {
                c0473b.getClass();
                C0176c c0176c = AbstractC0479h.f1765a;
                str = c0473b.m1056c(string).toString();
            }
            c1810z.setText(str);
        }
        if (this.f4358e == null || z2 == this.f4376n) {
            return;
        }
        m2656u(false, false);
        m2659x();
        m2653r();
    }

    /* renamed from: o */
    public final void m2650o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C1810Z c1810z = this.f4380p;
        if (c1810z != null) {
            m2647l(c1810z, this.f4376n ? this.f4382q : this.f4384r);
            if (!this.f4376n && (colorStateList2 = this.f4400z) != null) {
                this.f4380p.setTextColor(colorStateList2);
            }
            if (!this.f4376n || (colorStateList = this.f4325A) == null) {
                return;
            }
            this.f4380p.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f4395w0.m1105g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        C0892n c0892n = this.f4356d;
        c0892n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z2 = false;
        this.f4330C0 = false;
        if (this.f4358e != null && this.f4358e.getMeasuredHeight() < (max = Math.max(c0892n.getMeasuredHeight(), this.f4354c.getMeasuredHeight()))) {
            this.f4358e.setMinimumHeight(max);
            z2 = true;
        }
        boolean m2652q = m2652q();
        if (z2 || m2652q) {
            this.f4358e.post(new RunnableC0140a(10, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        EditText editText = this.f4358e;
        if (editText != null) {
            ThreadLocal threadLocal = AbstractC0488c.f1841a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f4350W;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = AbstractC0488c.f1841a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            AbstractC0488c.m1112a(this, editText, matrix);
            ThreadLocal threadLocal3 = AbstractC0488c.f1842b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            C0754g c0754g = this.f4338K;
            if (c0754g != null) {
                int i6 = rect.bottom;
                c0754g.setBounds(rect.left, i6 - this.f4346S, rect.right, i6);
            }
            C0754g c0754g2 = this.f4339L;
            if (c0754g2 != null) {
                int i7 = rect.bottom;
                c0754g2.setBounds(rect.left, i7 - this.f4347T, rect.right, i7);
            }
            if (this.f4331D) {
                float textSize = this.f4358e.getTextSize();
                C0487b c0487b = this.f4395w0;
                if (c0487b.f1822h != textSize) {
                    c0487b.f1822h = textSize;
                    c0487b.m1106h(false);
                }
                int gravity = this.f4358e.getGravity();
                int i8 = (gravity & (-113)) | 48;
                if (c0487b.f1821g != i8) {
                    c0487b.f1821g = i8;
                    c0487b.m1106h(false);
                }
                if (c0487b.f1819f != gravity) {
                    c0487b.f1819f = gravity;
                    c0487b.m1106h(false);
                }
                if (this.f4358e == null) {
                    throw new IllegalStateException();
                }
                boolean m1119e = AbstractC0496k.m1119e(this);
                int i9 = rect.bottom;
                Rect rect2 = this.f4351a0;
                rect2.bottom = i9;
                int i10 = this.f4343P;
                if (i10 == 1) {
                    rect2.left = m2643g(rect.left, m1119e);
                    rect2.top = rect.top + this.f4344Q;
                    rect2.right = m2644h(rect.right, m1119e);
                } else if (i10 != 2) {
                    rect2.left = m2643g(rect.left, m1119e);
                    rect2.top = getPaddingTop();
                    rect2.right = m2644h(rect.right, m1119e);
                } else {
                    rect2.left = this.f4358e.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - m2639c();
                    rect2.right = rect.right - this.f4358e.getPaddingRight();
                }
                int i11 = rect2.left;
                int i12 = rect2.top;
                int i13 = rect2.right;
                int i14 = rect2.bottom;
                Rect rect3 = c0487b.f1815d;
                if (rect3.left != i11 || rect3.top != i12 || rect3.right != i13 || rect3.bottom != i14) {
                    rect3.set(i11, i12, i13, i14);
                    c0487b.f1795M = true;
                }
                if (this.f4358e == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c0487b.f1797O;
                textPaint.setTextSize(c0487b.f1822h);
                textPaint.setTypeface(c0487b.f1835u);
                textPaint.setLetterSpacing(c0487b.f1805W);
                float f3 = -textPaint.ascent();
                rect2.left = this.f4358e.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f4343P != 1 || this.f4358e.getMinLines() > 1) ? rect.top + this.f4358e.getCompoundPaddingTop() : (int) (rect.centerY() - (f3 / 2.0f));
                rect2.right = rect.right - this.f4358e.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f4343P != 1 || this.f4358e.getMinLines() > 1) ? rect.bottom - this.f4358e.getCompoundPaddingBottom() : (int) (rect2.top + f3);
                rect2.bottom = compoundPaddingBottom;
                int i15 = rect2.left;
                int i16 = rect2.top;
                int i17 = rect2.right;
                Rect rect4 = c0487b.f1813c;
                if (rect4.left != i15 || rect4.top != i16 || rect4.right != i17 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i15, i16, i17, compoundPaddingBottom);
                    c0487b.f1795M = true;
                }
                c0487b.m1106h(false);
                if (!m2641e() || this.f4393v0) {
                    return;
                }
                m2646j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        EditText editText;
        super.onMeasure(i, i3);
        boolean z2 = this.f4330C0;
        C0892n c0892n = this.f4356d;
        if (!z2) {
            c0892n.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f4330C0 = true;
        }
        if (this.f4390u != null && (editText = this.f4358e) != null) {
            this.f4390u.setGravity(editText.getGravity());
            this.f4390u.setPadding(this.f4358e.getCompoundPaddingLeft(), this.f4358e.getCompoundPaddingTop(), this.f4358e.getCompoundPaddingRight(), this.f4358e.getCompoundPaddingBottom());
        }
        c0892n.m1821m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0878B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0878B c0878b = (C0878B) parcelable;
        super.onRestoreInstanceState(c0878b.f2924b);
        setError(c0878b.f2925d);
        if (c0878b.f2926e) {
            post(new RunnableC0181h(3, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z2 = i == 1;
        if (z2 != this.f4341N) {
            InterfaceC0750c interfaceC0750c = this.f4340M.f2507e;
            RectF rectF = this.f4353b0;
            float mo1604a = interfaceC0750c.mo1604a(rectF);
            float mo1604a2 = this.f4340M.f2508f.mo1604a(rectF);
            float mo1604a3 = this.f4340M.f2510h.mo1604a(rectF);
            float mo1604a4 = this.f4340M.f2509g.mo1604a(rectF);
            C0757j c0757j = this.f4340M;
            AbstractC0407d abstractC0407d = c0757j.f2503a;
            AbstractC0407d abstractC0407d2 = c0757j.f2504b;
            AbstractC0407d abstractC0407d3 = c0757j.f2506d;
            AbstractC0407d abstractC0407d4 = c0757j.f2505c;
            C0752e c0752e = new C0752e();
            C0752e c0752e2 = new C0752e();
            C0752e c0752e3 = new C0752e();
            C0752e c0752e4 = new C0752e();
            C0431b.m1024b(abstractC0407d2);
            C0431b.m1024b(abstractC0407d);
            C0431b.m1024b(abstractC0407d4);
            C0431b.m1024b(abstractC0407d3);
            C0748a c0748a = new C0748a(mo1604a2);
            C0748a c0748a2 = new C0748a(mo1604a);
            C0748a c0748a3 = new C0748a(mo1604a4);
            C0748a c0748a4 = new C0748a(mo1604a3);
            C0757j c0757j2 = new C0757j();
            c0757j2.f2503a = abstractC0407d2;
            c0757j2.f2504b = abstractC0407d;
            c0757j2.f2505c = abstractC0407d3;
            c0757j2.f2506d = abstractC0407d4;
            c0757j2.f2507e = c0748a;
            c0757j2.f2508f = c0748a2;
            c0757j2.f2509g = c0748a4;
            c0757j2.f2510h = c0748a3;
            c0757j2.f2511i = c0752e;
            c0757j2.f2512j = c0752e2;
            c0757j2.f2513k = c0752e3;
            c0757j2.f2514l = c0752e4;
            this.f4341N = z2;
            setShapeAppearanceModel(c0757j2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0878B c0878b = new C0878B(super.onSaveInstanceState());
        if (m2648m()) {
            c0878b.f2925d = getError();
        }
        C0892n c0892n = this.f4356d;
        c0878b.f2926e = c0892n.f2977j != 0 && c0892n.f2975h.f4264e;
        return c0878b;
    }

    /* renamed from: p */
    public final void m2651p() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f4327B;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue m2025L = AbstractC0979a.m2025L(context, com.jarvis.assistant.R.attr.colorControlActivated);
            if (m2025L != null) {
                int i = m2025L.resourceId;
                if (i != 0) {
                    colorStateList2 = AbstractC0415l.m961c0(context, i);
                } else {
                    int i3 = m2025L.data;
                    if (i3 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i3);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f4358e;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.f4358e.getTextCursorDrawable();
            Drawable mutate = textCursorDrawable2.mutate();
            if ((m2648m() || (this.f4380p != null && this.f4376n)) && (colorStateList = this.f4329C) != null) {
                colorStateList2 = colorStateList;
            }
            AbstractC0265a.m675h(mutate, colorStateList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2652q() {
        boolean z2;
        C0892n c0892n;
        Drawable[] compoundDrawablesRelative;
        ColorDrawable colorDrawable;
        Drawable drawable;
        ColorDrawable colorDrawable2;
        if (this.f4358e == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z3 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            C0901w c0901w = this.f4354c;
            if (c0901w.getMeasuredWidth() > 0) {
                int measuredWidth = c0901w.getMeasuredWidth() - this.f4358e.getPaddingLeft();
                if (this.f4357d0 == null || this.f4359e0 != measuredWidth) {
                    ColorDrawable colorDrawable3 = new ColorDrawable();
                    this.f4357d0 = colorDrawable3;
                    this.f4359e0 = measuredWidth;
                    colorDrawable3.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative2 = this.f4358e.getCompoundDrawablesRelative();
                Drawable drawable2 = compoundDrawablesRelative2[0];
                ColorDrawable colorDrawable4 = this.f4357d0;
                if (drawable2 != colorDrawable4) {
                    this.f4358e.setCompoundDrawablesRelative(colorDrawable4, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                    z2 = true;
                    c0892n = this.f4356d;
                    if ((!c0892n.m1813e() || ((c0892n.f2977j != 0 && c0892n.m1812d()) || c0892n.f2984q != null)) && c0892n.getMeasuredWidth() > 0) {
                        int measuredWidth2 = c0892n.f2985r.getMeasuredWidth() - this.f4358e.getPaddingRight();
                        if (!c0892n.m1813e()) {
                            checkableImageButton = c0892n.f2971d;
                        } else if (c0892n.f2977j != 0 && c0892n.m1812d()) {
                            checkableImageButton = c0892n.f2975h;
                        }
                        if (checkableImageButton != null) {
                            measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
                        }
                        compoundDrawablesRelative = this.f4358e.getCompoundDrawablesRelative();
                        colorDrawable = this.f4363g0;
                        if (colorDrawable != null || this.f4365h0 == measuredWidth2) {
                            if (colorDrawable == null) {
                                ColorDrawable colorDrawable5 = new ColorDrawable();
                                this.f4363g0 = colorDrawable5;
                                this.f4365h0 = measuredWidth2;
                                colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                            }
                            drawable = compoundDrawablesRelative[2];
                            colorDrawable2 = this.f4363g0;
                            if (drawable == colorDrawable2) {
                                this.f4367i0 = drawable;
                                this.f4358e.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], colorDrawable2, compoundDrawablesRelative[3]);
                            } else {
                                z3 = z2;
                            }
                        } else {
                            this.f4365h0 = measuredWidth2;
                            colorDrawable.setBounds(0, 0, measuredWidth2, 1);
                            this.f4358e.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], this.f4363g0, compoundDrawablesRelative[3]);
                        }
                    } else {
                        if (this.f4363g0 == null) {
                            return z2;
                        }
                        Drawable[] compoundDrawablesRelative3 = this.f4358e.getCompoundDrawablesRelative();
                        if (compoundDrawablesRelative3[2] == this.f4363g0) {
                            this.f4358e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f4367i0, compoundDrawablesRelative3[3]);
                        } else {
                            z3 = z2;
                        }
                        this.f4363g0 = null;
                    }
                    return z3;
                }
                z2 = false;
                c0892n = this.f4356d;
                if (c0892n.m1813e()) {
                }
                int measuredWidth22 = c0892n.f2985r.getMeasuredWidth() - this.f4358e.getPaddingRight();
                if (!c0892n.m1813e()) {
                }
                if (checkableImageButton != null) {
                }
                compoundDrawablesRelative = this.f4358e.getCompoundDrawablesRelative();
                colorDrawable = this.f4363g0;
                if (colorDrawable != null) {
                }
                if (colorDrawable == null) {
                }
                drawable = compoundDrawablesRelative[2];
                colorDrawable2 = this.f4363g0;
                if (drawable == colorDrawable2) {
                }
                return z3;
            }
        }
        if (this.f4357d0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f4358e.getCompoundDrawablesRelative();
            this.f4358e.setCompoundDrawablesRelative(null, compoundDrawablesRelative4[1], compoundDrawablesRelative4[2], compoundDrawablesRelative4[3]);
            this.f4357d0 = null;
            z2 = true;
            c0892n = this.f4356d;
            if (c0892n.m1813e()) {
            }
            int measuredWidth222 = c0892n.f2985r.getMeasuredWidth() - this.f4358e.getPaddingRight();
            if (!c0892n.m1813e()) {
            }
            if (checkableImageButton != null) {
            }
            compoundDrawablesRelative = this.f4358e.getCompoundDrawablesRelative();
            colorDrawable = this.f4363g0;
            if (colorDrawable != null) {
            }
            if (colorDrawable == null) {
            }
            drawable = compoundDrawablesRelative[2];
            colorDrawable2 = this.f4363g0;
            if (drawable == colorDrawable2) {
            }
            return z3;
        }
        z2 = false;
        c0892n = this.f4356d;
        if (c0892n.m1813e()) {
        }
        int measuredWidth2222 = c0892n.f2985r.getMeasuredWidth() - this.f4358e.getPaddingRight();
        if (!c0892n.m1813e()) {
        }
        if (checkableImageButton != null) {
        }
        compoundDrawablesRelative = this.f4358e.getCompoundDrawablesRelative();
        colorDrawable = this.f4363g0;
        if (colorDrawable != null) {
        }
        if (colorDrawable == null) {
        }
        drawable = compoundDrawablesRelative[2];
        colorDrawable2 = this.f4363g0;
        if (drawable == colorDrawable2) {
        }
        return z3;
    }

    /* renamed from: r */
    public final void m2653r() {
        Drawable background;
        C1810Z c1810z;
        EditText editText = this.f4358e;
        if (editText == null || this.f4343P != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC1843l0.f6384a;
        Drawable mutate = background.mutate();
        if (m2648m()) {
            mutate.setColorFilter(C1856s.m4114c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f4376n && (c1810z = this.f4380p) != null) {
            mutate.setColorFilter(C1856s.m4114c(c1810z.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f4358e.refreshDrawableState();
        }
    }

    /* renamed from: s */
    public final void m2654s() {
        EditText editText = this.f4358e;
        if (editText == null || this.f4334G == null) {
            return;
        }
        if ((this.f4337J || editText.getBackground() == null) && this.f4343P != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f4358e;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            editText2.setBackground(editTextBoxBackground);
            this.f4337J = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f4349V != i) {
            this.f4349V = i;
            this.f4381p0 = i;
            this.f4385r0 = i;
            this.f4387s0 = i;
            m2638b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(AbstractC0172b.m393a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f4381p0 = defaultColor;
        this.f4349V = defaultColor;
        this.f4383q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f4385r0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f4387s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m2638b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f4343P) {
            return;
        }
        this.f4343P = i;
        if (this.f4358e != null) {
            m2645i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f4344Q = i;
    }

    public void setBoxCornerFamily(int i) {
        C0431b m1656e = this.f4340M.m1656e();
        InterfaceC0750c interfaceC0750c = this.f4340M.f2507e;
        AbstractC0407d m970j = AbstractC0415l.m970j(i);
        m1656e.f1521a = m970j;
        C0431b.m1024b(m970j);
        m1656e.f1525e = interfaceC0750c;
        InterfaceC0750c interfaceC0750c2 = this.f4340M.f2508f;
        AbstractC0407d m970j2 = AbstractC0415l.m970j(i);
        m1656e.f1522b = m970j2;
        C0431b.m1024b(m970j2);
        m1656e.f1526f = interfaceC0750c2;
        InterfaceC0750c interfaceC0750c3 = this.f4340M.f2510h;
        AbstractC0407d m970j3 = AbstractC0415l.m970j(i);
        m1656e.f1524d = m970j3;
        C0431b.m1024b(m970j3);
        m1656e.f1528h = interfaceC0750c3;
        InterfaceC0750c interfaceC0750c4 = this.f4340M.f2509g;
        AbstractC0407d m970j4 = AbstractC0415l.m970j(i);
        m1656e.f1523c = m970j4;
        C0431b.m1024b(m970j4);
        m1656e.f1527g = interfaceC0750c4;
        this.f4340M = m1656e.m1025a();
        m2638b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f4377n0 != i) {
            this.f4377n0 = i;
            m2659x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f4373l0 = colorStateList.getDefaultColor();
            this.f4389t0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f4375m0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f4377n0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f4377n0 != colorStateList.getDefaultColor()) {
            this.f4377n0 = colorStateList.getDefaultColor();
        }
        m2659x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f4379o0 != colorStateList) {
            this.f4379o0 = colorStateList;
            m2659x();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f4346S = i;
        m2659x();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f4347T = i;
        m2659x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.f4372l != z2) {
            C0896r c0896r = this.f4370k;
            if (z2) {
                C1810Z c1810z = new C1810Z(getContext(), null);
                this.f4380p = c1810z;
                c1810z.setId(com.jarvis.assistant.R.id.textinput_counter);
                Typeface typeface = this.f4355c0;
                if (typeface != null) {
                    this.f4380p.setTypeface(typeface);
                }
                this.f4380p.setMaxLines(1);
                c0896r.m1826a(this.f4380p, 2);
                ((ViewGroup.MarginLayoutParams) this.f4380p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_textinput_counter_margin_start));
                m2650o();
                if (this.f4380p != null) {
                    EditText editText = this.f4358e;
                    m2649n(editText != null ? editText.getText() : null);
                }
            } else {
                c0896r.m1832g(this.f4380p, 2);
                this.f4380p = null;
            }
            this.f4372l = z2;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f4374m != i) {
            if (i > 0) {
                this.f4374m = i;
            } else {
                this.f4374m = -1;
            }
            if (!this.f4372l || this.f4380p == null) {
                return;
            }
            EditText editText = this.f4358e;
            m2649n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f4382q != i) {
            this.f4382q = i;
            m2650o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f4325A != colorStateList) {
            this.f4325A = colorStateList;
            m2650o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f4384r != i) {
            this.f4384r = i;
            m2650o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f4400z != colorStateList) {
            this.f4400z = colorStateList;
            m2650o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f4327B != colorStateList) {
            this.f4327B = colorStateList;
            m2651p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f4329C != colorStateList) {
            this.f4329C = colorStateList;
            if (m2648m() || (this.f4380p != null && this.f4376n)) {
                m2651p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f4369j0 = colorStateList;
        this.f4371k0 = colorStateList;
        if (this.f4358e != null) {
            m2656u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        m2636k(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.f4356d.f2975h.setActivated(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.f4356d.f2975h.setCheckable(z2);
    }

    public void setEndIconContentDescription(int i) {
        C0892n c0892n = this.f4356d;
        CharSequence text = i != 0 ? c0892n.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = c0892n.f2975h;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        C0892n c0892n = this.f4356d;
        Drawable m962d0 = i != 0 ? AbstractC0415l.m962d0(c0892n.getContext(), i) : null;
        CheckableImageButton checkableImageButton = c0892n.f2975h;
        checkableImageButton.setImageDrawable(m962d0);
        if (m962d0 != null) {
            ColorStateList colorStateList = c0892n.f2979l;
            PorterDuff.Mode mode = c0892n.f2980m;
            TextInputLayout textInputLayout = c0892n.f2969b;
            AbstractC0407d.m871e(textInputLayout, checkableImageButton, colorStateList, mode);
            AbstractC0407d.m875i0(textInputLayout, checkableImageButton, c0892n.f2979l);
        }
    }

    public void setEndIconMinSize(int i) {
        C0892n c0892n = this.f4356d;
        if (i < 0) {
            c0892n.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != c0892n.f2981n) {
            c0892n.f2981n = i;
            CheckableImageButton checkableImageButton = c0892n.f2975h;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = c0892n.f2971d;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.f4356d.m1815g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        C0892n c0892n = this.f4356d;
        View.OnLongClickListener onLongClickListener = c0892n.f2983p;
        CheckableImageButton checkableImageButton = c0892n.f2975h;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0892n c0892n = this.f4356d;
        c0892n.f2983p = onLongClickListener;
        CheckableImageButton checkableImageButton = c0892n.f2975h;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        C0892n c0892n = this.f4356d;
        c0892n.f2982o = scaleType;
        c0892n.f2975h.setScaleType(scaleType);
        c0892n.f2971d.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        C0892n c0892n = this.f4356d;
        if (c0892n.f2979l != colorStateList) {
            c0892n.f2979l = colorStateList;
            AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2975h, colorStateList, c0892n.f2980m);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        C0892n c0892n = this.f4356d;
        if (c0892n.f2980m != mode) {
            c0892n.f2980m = mode;
            AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2975h, c0892n.f2979l, mode);
        }
    }

    public void setEndIconVisible(boolean z2) {
        this.f4356d.m1816h(z2);
    }

    public void setError(CharSequence charSequence) {
        C0896r c0896r = this.f4370k;
        if (!c0896r.f3019q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c0896r.m1831f();
            return;
        }
        c0896r.m1828c();
        c0896r.f3018p = charSequence;
        c0896r.f3020r.setText(charSequence);
        int i = c0896r.f3016n;
        if (i != 1) {
            c0896r.f3017o = 1;
        }
        c0896r.m1834i(i, c0896r.f3017o, c0896r.m1833h(c0896r.f3020r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        C0896r c0896r = this.f4370k;
        c0896r.f3022t = i;
        C1810Z c1810z = c0896r.f3020r;
        if (c1810z != null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            c1810z.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C0896r c0896r = this.f4370k;
        c0896r.f3021s = charSequence;
        C1810Z c1810z = c0896r.f3020r;
        if (c1810z != null) {
            c1810z.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z2) {
        C0896r c0896r = this.f4370k;
        if (c0896r.f3019q == z2) {
            return;
        }
        c0896r.m1828c();
        TextInputLayout textInputLayout = c0896r.f3010h;
        if (z2) {
            C1810Z c1810z = new C1810Z(c0896r.f3009g, null);
            c0896r.f3020r = c1810z;
            c1810z.setId(com.jarvis.assistant.R.id.textinput_error);
            c0896r.f3020r.setTextAlignment(5);
            Typeface typeface = c0896r.f3002B;
            if (typeface != null) {
                c0896r.f3020r.setTypeface(typeface);
            }
            int i = c0896r.f3023u;
            c0896r.f3023u = i;
            C1810Z c1810z2 = c0896r.f3020r;
            if (c1810z2 != null) {
                textInputLayout.m2647l(c1810z2, i);
            }
            ColorStateList colorStateList = c0896r.f3024v;
            c0896r.f3024v = colorStateList;
            C1810Z c1810z3 = c0896r.f3020r;
            if (c1810z3 != null && colorStateList != null) {
                c1810z3.setTextColor(colorStateList);
            }
            CharSequence charSequence = c0896r.f3021s;
            c0896r.f3021s = charSequence;
            C1810Z c1810z4 = c0896r.f3020r;
            if (c1810z4 != null) {
                c1810z4.setContentDescription(charSequence);
            }
            int i3 = c0896r.f3022t;
            c0896r.f3022t = i3;
            C1810Z c1810z5 = c0896r.f3020r;
            if (c1810z5 != null) {
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                c1810z5.setAccessibilityLiveRegion(i3);
            }
            c0896r.f3020r.setVisibility(4);
            c0896r.m1826a(c0896r.f3020r, 0);
        } else {
            c0896r.m1831f();
            c0896r.m1832g(c0896r.f3020r, 0);
            c0896r.f3020r = null;
            textInputLayout.m2653r();
            textInputLayout.m2659x();
        }
        c0896r.f3019q = z2;
    }

    public void setErrorIconDrawable(int i) {
        C0892n c0892n = this.f4356d;
        c0892n.m1817i(i != 0 ? AbstractC0415l.m962d0(c0892n.getContext(), i) : null);
        AbstractC0407d.m875i0(c0892n.f2969b, c0892n.f2971d, c0892n.f2972e);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        C0892n c0892n = this.f4356d;
        CheckableImageButton checkableImageButton = c0892n.f2971d;
        View.OnLongClickListener onLongClickListener = c0892n.f2974g;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0892n c0892n = this.f4356d;
        c0892n.f2974g = onLongClickListener;
        CheckableImageButton checkableImageButton = c0892n.f2971d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        C0892n c0892n = this.f4356d;
        if (c0892n.f2972e != colorStateList) {
            c0892n.f2972e = colorStateList;
            AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2971d, colorStateList, c0892n.f2973f);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        C0892n c0892n = this.f4356d;
        if (c0892n.f2973f != mode) {
            c0892n.f2973f = mode;
            AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2971d, c0892n.f2972e, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        C0896r c0896r = this.f4370k;
        c0896r.f3023u = i;
        C1810Z c1810z = c0896r.f3020r;
        if (c1810z != null) {
            c0896r.f3010h.m2647l(c1810z, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C0896r c0896r = this.f4370k;
        c0896r.f3024v = colorStateList;
        C1810Z c1810z = c0896r.f3020r;
        if (c1810z == null || colorStateList == null) {
            return;
        }
        c1810z.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z2) {
        if (this.f4397x0 != z2) {
            this.f4397x0 = z2;
            m2656u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        C0896r c0896r = this.f4370k;
        if (isEmpty) {
            if (c0896r.f3026x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c0896r.f3026x) {
            setHelperTextEnabled(true);
        }
        c0896r.m1828c();
        c0896r.f3025w = charSequence;
        c0896r.f3027y.setText(charSequence);
        int i = c0896r.f3016n;
        if (i != 2) {
            c0896r.f3017o = 2;
        }
        c0896r.m1834i(i, c0896r.f3017o, c0896r.m1833h(c0896r.f3027y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C0896r c0896r = this.f4370k;
        c0896r.f3001A = colorStateList;
        C1810Z c1810z = c0896r.f3027y;
        if (c1810z == null || colorStateList == null) {
            return;
        }
        c1810z.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z2) {
        C0896r c0896r = this.f4370k;
        if (c0896r.f3026x == z2) {
            return;
        }
        c0896r.m1828c();
        if (z2) {
            C1810Z c1810z = new C1810Z(c0896r.f3009g, null);
            c0896r.f3027y = c1810z;
            c1810z.setId(com.jarvis.assistant.R.id.textinput_helper_text);
            c0896r.f3027y.setTextAlignment(5);
            Typeface typeface = c0896r.f3002B;
            if (typeface != null) {
                c0896r.f3027y.setTypeface(typeface);
            }
            c0896r.f3027y.setVisibility(4);
            c0896r.f3027y.setAccessibilityLiveRegion(1);
            int i = c0896r.f3028z;
            c0896r.f3028z = i;
            C1810Z c1810z2 = c0896r.f3027y;
            if (c1810z2 != null) {
                c1810z2.setTextAppearance(i);
            }
            ColorStateList colorStateList = c0896r.f3001A;
            c0896r.f3001A = colorStateList;
            C1810Z c1810z3 = c0896r.f3027y;
            if (c1810z3 != null && colorStateList != null) {
                c1810z3.setTextColor(colorStateList);
            }
            c0896r.m1826a(c0896r.f3027y, 1);
            c0896r.f3027y.setAccessibilityDelegate(new C0895q(c0896r));
        } else {
            c0896r.m1828c();
            int i3 = c0896r.f3016n;
            if (i3 == 2) {
                c0896r.f3017o = 0;
            }
            c0896r.m1834i(i3, c0896r.f3017o, c0896r.m1833h(c0896r.f3027y, GeminiConstants.RELEASE_API_KEY));
            c0896r.m1832g(c0896r.f3027y, 1);
            c0896r.f3027y = null;
            TextInputLayout textInputLayout = c0896r.f3010h;
            textInputLayout.m2653r();
            textInputLayout.m2659x();
        }
        c0896r.f3026x = z2;
    }

    public void setHelperTextTextAppearance(int i) {
        C0896r c0896r = this.f4370k;
        c0896r.f3028z = i;
        C1810Z c1810z = c0896r.f3027y;
        if (c1810z != null) {
            c1810z.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f4331D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.f4399y0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.f4331D) {
            this.f4331D = z2;
            if (z2) {
                CharSequence hint = this.f4358e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f4332E)) {
                        setHint(hint);
                    }
                    this.f4358e.setHint((CharSequence) null);
                }
                this.f4333F = true;
            } else {
                this.f4333F = false;
                if (!TextUtils.isEmpty(this.f4332E) && TextUtils.isEmpty(this.f4358e.getHint())) {
                    this.f4358e.setHint(this.f4332E);
                }
                setHintInternal(null);
            }
            if (this.f4358e != null) {
                m2655t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        C0487b c0487b = this.f4395w0;
        TextInputLayout textInputLayout = c0487b.f1809a;
        C0709d c0709d = new C0709d(textInputLayout.getContext(), i);
        ColorStateList colorStateList = c0709d.f2365j;
        if (colorStateList != null) {
            c0487b.f1825k = colorStateList;
        }
        float f3 = c0709d.f2366k;
        if (f3 != 0.0f) {
            c0487b.f1823i = f3;
        }
        ColorStateList colorStateList2 = c0709d.f2356a;
        if (colorStateList2 != null) {
            c0487b.f1803U = colorStateList2;
        }
        c0487b.f1801S = c0709d.f2360e;
        c0487b.f1802T = c0709d.f2361f;
        c0487b.f1800R = c0709d.f2362g;
        c0487b.f1804V = c0709d.f2364i;
        C0706a c0706a = c0487b.f1839y;
        if (c0706a != null) {
            c0706a.f2349e = true;
        }
        C0031a c0031a = new C0031a(10, c0487b);
        c0709d.m1537a();
        c0487b.f1839y = new C0706a(c0031a, c0709d.f2369n);
        c0709d.m1539c(textInputLayout.getContext(), c0487b.f1839y);
        c0487b.m1106h(false);
        this.f4371k0 = c0487b.f1825k;
        if (this.f4358e != null) {
            m2656u(false, false);
            m2655t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f4371k0 != colorStateList) {
            if (this.f4369j0 == null) {
                C0487b c0487b = this.f4395w0;
                if (c0487b.f1825k != colorStateList) {
                    c0487b.f1825k = colorStateList;
                    c0487b.m1106h(false);
                }
            }
            this.f4371k0 = colorStateList;
            if (this.f4358e != null) {
                m2656u(false, false);
            }
        }
    }

    public void setLengthCounter(InterfaceC0877A interfaceC0877A) {
        this.f4378o = interfaceC0877A;
    }

    public void setMaxEms(int i) {
        this.f4364h = i;
        EditText editText = this.f4358e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.f4368j = i;
        EditText editText = this.f4358e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.f4362g = i;
        EditText editText = this.f4358e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.f4366i = i;
        EditText editText = this.f4358e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        C0892n c0892n = this.f4356d;
        c0892n.f2975h.setContentDescription(i != 0 ? c0892n.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        C0892n c0892n = this.f4356d;
        c0892n.f2975h.setImageDrawable(i != 0 ? AbstractC0415l.m962d0(c0892n.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        C0892n c0892n = this.f4356d;
        if (z2 && c0892n.f2977j != 1) {
            c0892n.m1815g(1);
        } else if (z2) {
            c0892n.getClass();
        } else {
            c0892n.m1815g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        C0892n c0892n = this.f4356d;
        c0892n.f2979l = colorStateList;
        AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2975h, colorStateList, c0892n.f2980m);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        C0892n c0892n = this.f4356d;
        c0892n.f2980m = mode;
        AbstractC0407d.m871e(c0892n.f2969b, c0892n.f2975h, c0892n.f2979l, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f4390u == null) {
            C1810Z c1810z = new C1810Z(getContext(), null);
            this.f4390u = c1810z;
            c1810z.setId(com.jarvis.assistant.R.id.textinput_placeholder);
            this.f4390u.setImportantForAccessibility(2);
            C2080g m2640d = m2640d();
            this.f4396x = m2640d;
            m2640d.f6958c = 67L;
            this.f4398y = m2640d();
            setPlaceholderTextAppearance(this.f4394w);
            setPlaceholderTextColor(this.f4392v);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f4388t) {
                setPlaceholderTextEnabled(true);
            }
            this.f4386s = charSequence;
        }
        EditText editText = this.f4358e;
        m2657v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f4394w = i;
        C1810Z c1810z = this.f4390u;
        if (c1810z != null) {
            c1810z.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f4392v != colorStateList) {
            this.f4392v = colorStateList;
            C1810Z c1810z = this.f4390u;
            if (c1810z == null || colorStateList == null) {
                return;
            }
            c1810z.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        C0901w c0901w = this.f4354c;
        c0901w.getClass();
        c0901w.f3047d = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c0901w.f3046c.setText(charSequence);
        c0901w.m1843e();
    }

    public void setPrefixTextAppearance(int i) {
        this.f4354c.f3046c.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f4354c.f3046c.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C0757j c0757j) {
        C0754g c0754g = this.f4334G;
        if (c0754g == null || c0754g.f2480b.f2463a == c0757j) {
            return;
        }
        this.f4340M = c0757j;
        m2638b();
    }

    public void setStartIconCheckable(boolean z2) {
        this.f4354c.f3048e.setCheckable(z2);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4354c.f3048e;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? AbstractC0415l.m962d0(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        C0901w c0901w = this.f4354c;
        if (i < 0) {
            c0901w.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != c0901w.f3051h) {
            c0901w.f3051h = i;
            CheckableImageButton checkableImageButton = c0901w.f3048e;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        C0901w c0901w = this.f4354c;
        View.OnLongClickListener onLongClickListener = c0901w.f3053j;
        CheckableImageButton checkableImageButton = c0901w.f3048e;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0901w c0901w = this.f4354c;
        c0901w.f3053j = onLongClickListener;
        CheckableImageButton checkableImageButton = c0901w.f3048e;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        C0901w c0901w = this.f4354c;
        c0901w.f3052i = scaleType;
        c0901w.f3048e.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        C0901w c0901w = this.f4354c;
        if (c0901w.f3049f != colorStateList) {
            c0901w.f3049f = colorStateList;
            AbstractC0407d.m871e(c0901w.f3045b, c0901w.f3048e, colorStateList, c0901w.f3050g);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        C0901w c0901w = this.f4354c;
        if (c0901w.f3050g != mode) {
            c0901w.f3050g = mode;
            AbstractC0407d.m871e(c0901w.f3045b, c0901w.f3048e, c0901w.f3049f, mode);
        }
    }

    public void setStartIconVisible(boolean z2) {
        this.f4354c.m1841c(z2);
    }

    public void setSuffixText(CharSequence charSequence) {
        C0892n c0892n = this.f4356d;
        c0892n.getClass();
        c0892n.f2984q = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c0892n.f2985r.setText(charSequence);
        c0892n.m1822n();
    }

    public void setSuffixTextAppearance(int i) {
        this.f4356d.f2985r.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f4356d.f2985r.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C0904z c0904z) {
        EditText editText = this.f4358e;
        if (editText != null) {
            AbstractC0521P.m1224l(editText, c0904z);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f4355c0) {
            this.f4355c0 = typeface;
            this.f4395w0.m1111m(typeface);
            C0896r c0896r = this.f4370k;
            if (typeface != c0896r.f3002B) {
                c0896r.f3002B = typeface;
                C1810Z c1810z = c0896r.f3020r;
                if (c1810z != null) {
                    c1810z.setTypeface(typeface);
                }
                C1810Z c1810z2 = c0896r.f3027y;
                if (c1810z2 != null) {
                    c1810z2.setTypeface(typeface);
                }
            }
            C1810Z c1810z3 = this.f4380p;
            if (c1810z3 != null) {
                c1810z3.setTypeface(typeface);
            }
        }
    }

    /* renamed from: t */
    public final void m2655t() {
        if (this.f4343P != 1) {
            FrameLayout frameLayout = this.f4352b;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int m2639c = m2639c();
            if (m2639c != layoutParams.topMargin) {
                layoutParams.topMargin = m2639c;
                frameLayout.requestLayout();
            }
        }
    }

    /* renamed from: u */
    public final void m2656u(boolean z2, boolean z3) {
        ColorStateList colorStateList;
        C1810Z c1810z;
        boolean isEnabled = isEnabled();
        EditText editText = this.f4358e;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f4358e;
        boolean z5 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f4369j0;
        C0487b c0487b = this.f4395w0;
        if (colorStateList2 != null) {
            c0487b.m1107i(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f4369j0;
            c0487b.m1107i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f4389t0) : this.f4389t0));
        } else if (m2648m()) {
            C1810Z c1810z2 = this.f4370k.f3020r;
            c0487b.m1107i(c1810z2 != null ? c1810z2.getTextColors() : null);
        } else if (this.f4376n && (c1810z = this.f4380p) != null) {
            c0487b.m1107i(c1810z.getTextColors());
        } else if (z5 && (colorStateList = this.f4371k0) != null && c0487b.f1825k != colorStateList) {
            c0487b.f1825k = colorStateList;
            c0487b.m1106h(false);
        }
        C0892n c0892n = this.f4356d;
        C0901w c0901w = this.f4354c;
        if (z4 || !this.f4397x0 || (isEnabled() && z5)) {
            if (z3 || this.f4393v0) {
                ValueAnimator valueAnimator = this.f4401z0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f4401z0.cancel();
                }
                if (z2 && this.f4399y0) {
                    m2637a(1.0f);
                } else {
                    c0487b.m1109k(1.0f);
                }
                this.f4393v0 = false;
                if (m2641e()) {
                    m2646j();
                }
                EditText editText3 = this.f4358e;
                m2657v(editText3 != null ? editText3.getText() : null);
                c0901w.f3054k = false;
                c0901w.m1843e();
                c0892n.f2986s = false;
                c0892n.m1822n();
                return;
            }
            return;
        }
        if (z3 || !this.f4393v0) {
            ValueAnimator valueAnimator2 = this.f4401z0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f4401z0.cancel();
            }
            if (z2 && this.f4399y0) {
                m2637a(0.0f);
            } else {
                c0487b.m1109k(0.0f);
            }
            if (m2641e() && !((C0885g) this.f4334G).f2945y.f2943q.isEmpty() && m2641e()) {
                ((C0885g) this.f4334G).m1796r(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f4393v0 = true;
            C1810Z c1810z3 = this.f4390u;
            if (c1810z3 != null && this.f4388t) {
                c1810z3.setText((CharSequence) null);
                AbstractC2089p.m4385a(this.f4352b, this.f4398y);
                this.f4390u.setVisibility(4);
            }
            c0901w.f3054k = true;
            c0901w.m1843e();
            c0892n.f2986s = true;
            c0892n.m1822n();
        }
    }

    /* renamed from: v */
    public final void m2657v(Editable editable) {
        ((C0168a) this.f4378o).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f4352b;
        if (length != 0 || this.f4393v0) {
            C1810Z c1810z = this.f4390u;
            if (c1810z == null || !this.f4388t) {
                return;
            }
            c1810z.setText((CharSequence) null);
            AbstractC2089p.m4385a(frameLayout, this.f4398y);
            this.f4390u.setVisibility(4);
            return;
        }
        if (this.f4390u == null || !this.f4388t || TextUtils.isEmpty(this.f4386s)) {
            return;
        }
        this.f4390u.setText(this.f4386s);
        AbstractC2089p.m4385a(frameLayout, this.f4396x);
        this.f4390u.setVisibility(0);
        this.f4390u.bringToFront();
        announceForAccessibility(this.f4386s);
    }

    /* renamed from: w */
    public final void m2658w(boolean z2, boolean z3) {
        int defaultColor = this.f4379o0.getDefaultColor();
        int colorForState = this.f4379o0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f4379o0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z2) {
            this.f4348U = colorForState2;
        } else if (z3) {
            this.f4348U = colorForState;
        } else {
            this.f4348U = defaultColor;
        }
    }

    /* renamed from: x */
    public final void m2659x() {
        C1810Z c1810z;
        EditText editText;
        EditText editText2;
        if (this.f4334G == null || this.f4343P == 0) {
            return;
        }
        boolean z2 = false;
        boolean z3 = isFocused() || ((editText2 = this.f4358e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f4358e) != null && editText.isHovered())) {
            z2 = true;
        }
        if (!isEnabled()) {
            this.f4348U = this.f4389t0;
        } else if (m2648m()) {
            if (this.f4379o0 != null) {
                m2658w(z3, z2);
            } else {
                this.f4348U = getErrorCurrentTextColors();
            }
        } else if (!this.f4376n || (c1810z = this.f4380p) == null) {
            if (z3) {
                this.f4348U = this.f4377n0;
            } else if (z2) {
                this.f4348U = this.f4375m0;
            } else {
                this.f4348U = this.f4373l0;
            }
        } else if (this.f4379o0 != null) {
            m2658w(z3, z2);
        } else {
            this.f4348U = c1810z.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m2651p();
        }
        C0892n c0892n = this.f4356d;
        c0892n.m1820l();
        CheckableImageButton checkableImageButton = c0892n.f2971d;
        ColorStateList colorStateList = c0892n.f2972e;
        TextInputLayout textInputLayout = c0892n.f2969b;
        AbstractC0407d.m875i0(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = c0892n.f2979l;
        CheckableImageButton checkableImageButton2 = c0892n.f2975h;
        AbstractC0407d.m875i0(textInputLayout, checkableImageButton2, colorStateList2);
        if (c0892n.m1810b() instanceof C0887i) {
            if (!textInputLayout.m2648m() || checkableImageButton2.getDrawable() == null) {
                AbstractC0407d.m871e(textInputLayout, checkableImageButton2, c0892n.f2979l, c0892n.f2980m);
            } else {
                Drawable mutate = checkableImageButton2.getDrawable().mutate();
                AbstractC0265a.m674g(mutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(mutate);
            }
        }
        C0901w c0901w = this.f4354c;
        AbstractC0407d.m875i0(c0901w.f3045b, c0901w.f3048e, c0901w.f3049f);
        if (this.f4343P == 2) {
            int i = this.f4345R;
            if (z3 && isEnabled()) {
                this.f4345R = this.f4347T;
            } else {
                this.f4345R = this.f4346S;
            }
            if (this.f4345R != i && m2641e() && !this.f4393v0) {
                if (m2641e()) {
                    ((C0885g) this.f4334G).m1796r(0.0f, 0.0f, 0.0f, 0.0f);
                }
                m2646j();
            }
        }
        if (this.f4343P == 1) {
            if (!isEnabled()) {
                this.f4349V = this.f4383q0;
            } else if (z2 && !z3) {
                this.f4349V = this.f4387s0;
            } else if (z3) {
                this.f4349V = this.f4385r0;
            } else {
                this.f4349V = this.f4381p0;
            }
        }
        m2638b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f4354c.m1840b(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f4356d.f2975h.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f4356d.f2975h.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f4356d.m1817i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4356d.f2975h;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        C0892n c0892n = this.f4356d;
        CheckableImageButton checkableImageButton = c0892n.f2975h;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = c0892n.f2979l;
            PorterDuff.Mode mode = c0892n.f2980m;
            TextInputLayout textInputLayout = c0892n.f2969b;
            AbstractC0407d.m871e(textInputLayout, checkableImageButton, colorStateList, mode);
            AbstractC0407d.m875i0(textInputLayout, checkableImageButton, c0892n.f2979l);
        }
    }
}
