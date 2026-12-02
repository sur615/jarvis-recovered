package p084X0;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p052O0.AbstractC0496k;
import p055P.AbstractC0521P;
import p141n.C1810Z;

/* renamed from: X0.w */
/* loaded from: classes.dex */
public final class C0901w extends LinearLayout {

    /* renamed from: b */
    public final TextInputLayout f3045b;

    /* renamed from: c */
    public final C1810Z f3046c;

    /* renamed from: d */
    public CharSequence f3047d;

    /* renamed from: e */
    public final CheckableImageButton f3048e;

    /* renamed from: f */
    public ColorStateList f3049f;

    /* renamed from: g */
    public PorterDuff.Mode f3050g;

    /* renamed from: h */
    public int f3051h;

    /* renamed from: i */
    public ImageView.ScaleType f3052i;

    /* renamed from: j */
    public View.OnLongClickListener f3053j;

    /* renamed from: k */
    public boolean f3054k;

    public C0901w(TextInputLayout textInputLayout, C0247h c0247h) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f3045b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f3048e = checkableImageButton;
        C1810Z c1810z = new C1810Z(getContext(), null);
        this.f3046c = c1810z;
        if (AbstractC0407d.m865U(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f3053j;
        checkableImageButton.setOnClickListener(null);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
        this.f3053j = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC0407d.m882m0(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c0247h.f886c;
        if (typedArray.hasValue(69)) {
            this.f3049f = AbstractC0407d.m858A(getContext(), c0247h, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f3050g = AbstractC0496k.m1121g(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            m1840b(c0247h.m601l(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f3051h) {
            this.f3051h = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType m883n = AbstractC0407d.m883n(typedArray.getInt(68, -1));
            this.f3052i = m883n;
            checkableImageButton.setScaleType(m883n);
        }
        c1810z.setVisibility(8);
        c1810z.setId(R.id.textinput_prefix_text);
        c1810z.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        c1810z.setAccessibilityLiveRegion(1);
        c1810z.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            c1810z.setTextColor(c0247h.m600k(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f3047d = TextUtils.isEmpty(text2) ? null : text2;
        c1810z.setText(text2);
        m1843e();
        addView(checkableImageButton);
        addView(c1810z);
    }

    /* renamed from: a */
    public final int m1839a() {
        int i;
        CheckableImageButton checkableImageButton = this.f3048e;
        if (checkableImageButton.getVisibility() == 0) {
            i = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i = 0;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        return this.f3046c.getPaddingStart() + getPaddingStart() + i;
    }

    /* renamed from: b */
    public final void m1840b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3048e;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f3049f;
            PorterDuff.Mode mode = this.f3050g;
            TextInputLayout textInputLayout = this.f3045b;
            AbstractC0407d.m871e(textInputLayout, checkableImageButton, colorStateList, mode);
            m1841c(true);
            AbstractC0407d.m875i0(textInputLayout, checkableImageButton, this.f3049f);
            return;
        }
        m1841c(false);
        View.OnLongClickListener onLongClickListener = this.f3053j;
        checkableImageButton.setOnClickListener(null);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
        this.f3053j = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC0407d.m882m0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    /* renamed from: c */
    public final void m1841c(boolean z2) {
        CheckableImageButton checkableImageButton = this.f3048e;
        if ((checkableImageButton.getVisibility() == 0) != z2) {
            checkableImageButton.setVisibility(z2 ? 0 : 8);
            m1842d();
            m1843e();
        }
    }

    /* renamed from: d */
    public final void m1842d() {
        int paddingStart;
        EditText editText = this.f3045b.f4358e;
        if (editText == null) {
            return;
        }
        if (this.f3048e.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
        this.f3046c.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    /* renamed from: e */
    public final void m1843e() {
        int i = (this.f3047d == null || this.f3054k) ? 8 : 0;
        setVisibility((this.f3048e.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.f3046c.setVisibility(i);
        this.f3045b.m2652q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        m1842d();
    }
}
