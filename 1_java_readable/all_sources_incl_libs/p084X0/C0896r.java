package p084X0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;
import p141n.C1810Z;

/* renamed from: X0.r */
/* loaded from: classes.dex */
public final class C0896r {

    /* renamed from: A */
    public ColorStateList f3001A;

    /* renamed from: B */
    public Typeface f3002B;

    /* renamed from: a */
    public final int f3003a;

    /* renamed from: b */
    public final int f3004b;

    /* renamed from: c */
    public final int f3005c;

    /* renamed from: d */
    public final TimeInterpolator f3006d;

    /* renamed from: e */
    public final TimeInterpolator f3007e;

    /* renamed from: f */
    public final TimeInterpolator f3008f;

    /* renamed from: g */
    public final Context f3009g;

    /* renamed from: h */
    public final TextInputLayout f3010h;

    /* renamed from: i */
    public LinearLayout f3011i;

    /* renamed from: j */
    public int f3012j;

    /* renamed from: k */
    public FrameLayout f3013k;

    /* renamed from: l */
    public AnimatorSet f3014l;

    /* renamed from: m */
    public final float f3015m;

    /* renamed from: n */
    public int f3016n;

    /* renamed from: o */
    public int f3017o;

    /* renamed from: p */
    public CharSequence f3018p;

    /* renamed from: q */
    public boolean f3019q;

    /* renamed from: r */
    public C1810Z f3020r;

    /* renamed from: s */
    public CharSequence f3021s;

    /* renamed from: t */
    public int f3022t;

    /* renamed from: u */
    public int f3023u;

    /* renamed from: v */
    public ColorStateList f3024v;

    /* renamed from: w */
    public CharSequence f3025w;

    /* renamed from: x */
    public boolean f3026x;

    /* renamed from: y */
    public C1810Z f3027y;

    /* renamed from: z */
    public int f3028z;

    public C0896r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f3009g = context;
        this.f3010h = textInputLayout;
        this.f3015m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f3003a = AbstractC0407d.m876j0(context, R.attr.motionDurationShort4, 217);
        this.f3004b = AbstractC0407d.m876j0(context, R.attr.motionDurationMedium4, 167);
        this.f3005c = AbstractC0407d.m876j0(context, R.attr.motionDurationShort4, 167);
        this.f3006d = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC0001a.f5d);
        LinearInterpolator linearInterpolator = AbstractC0001a.f2a;
        this.f3007e = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f3008f = AbstractC0407d.m878k0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    /* renamed from: a */
    public final void m1826a(C1810Z c1810z, int i) {
        if (this.f3011i == null && this.f3013k == null) {
            Context context = this.f3009g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f3011i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f3011i;
            TextInputLayout textInputLayout = this.f3010h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f3013k = new FrameLayout(context);
            this.f3011i.addView(this.f3013k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m1827b();
            }
        }
        if (i == 0 || i == 1) {
            this.f3013k.setVisibility(0);
            this.f3013k.addView(c1810z);
        } else {
            this.f3011i.addView(c1810z, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f3011i.setVisibility(0);
        this.f3012j++;
    }

    /* renamed from: b */
    public final void m1827b() {
        if (this.f3011i != null) {
            TextInputLayout textInputLayout = this.f3010h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f3009g;
                boolean m865U = AbstractC0407d.m865U(context);
                LinearLayout linearLayout = this.f3011i;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                int paddingStart = editText.getPaddingStart();
                if (m865U) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (m865U) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (m865U) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    /* renamed from: c */
    public final void m1828c() {
        AnimatorSet animatorSet = this.f3014l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* renamed from: d */
    public final void m1829d(ArrayList arrayList, boolean z2, C1810Z c1810z, int i, int i3, int i4) {
        if (c1810z == null || !z2) {
            return;
        }
        if (i == i4 || i == i3) {
            boolean z3 = i4 == i;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c1810z, (Property<C1810Z, Float>) View.ALPHA, z3 ? 1.0f : 0.0f);
            int i5 = this.f3005c;
            ofFloat.setDuration(z3 ? this.f3004b : i5);
            ofFloat.setInterpolator(z3 ? this.f3007e : this.f3008f);
            if (i == i4 && i3 != 0) {
                ofFloat.setStartDelay(i5);
            }
            arrayList.add(ofFloat);
            if (i4 != i || i3 == 0) {
                return;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c1810z, (Property<C1810Z, Float>) View.TRANSLATION_Y, -this.f3015m, 0.0f);
            ofFloat2.setDuration(this.f3003a);
            ofFloat2.setInterpolator(this.f3006d);
            ofFloat2.setStartDelay(i5);
            arrayList.add(ofFloat2);
        }
    }

    /* renamed from: e */
    public final TextView m1830e(int i) {
        if (i == 1) {
            return this.f3020r;
        }
        if (i != 2) {
            return null;
        }
        return this.f3027y;
    }

    /* renamed from: f */
    public final void m1831f() {
        this.f3018p = null;
        m1828c();
        if (this.f3016n == 1) {
            if (!this.f3026x || TextUtils.isEmpty(this.f3025w)) {
                this.f3017o = 0;
            } else {
                this.f3017o = 2;
            }
        }
        m1834i(this.f3016n, this.f3017o, m1833h(this.f3020r, GeminiConstants.RELEASE_API_KEY));
    }

    /* renamed from: g */
    public final void m1832g(C1810Z c1810z, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f3011i;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.f3013k) != null) {
            frameLayout.removeView(c1810z);
        } else {
            linearLayout.removeView(c1810z);
        }
        int i3 = this.f3012j - 1;
        this.f3012j = i3;
        LinearLayout linearLayout2 = this.f3011i;
        if (i3 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* renamed from: h */
    public final boolean m1833h(C1810Z c1810z, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        TextInputLayout textInputLayout = this.f3010h;
        return textInputLayout.isLaidOut() && textInputLayout.isEnabled() && !(this.f3017o == this.f3016n && c1810z != null && TextUtils.equals(c1810z.getText(), charSequence));
    }

    /* renamed from: i */
    public final void m1834i(int i, int i3, boolean z2) {
        TextView m1830e;
        TextView m1830e2;
        if (i == i3) {
            return;
        }
        if (z2) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f3014l = animatorSet;
            ArrayList arrayList = new ArrayList();
            m1829d(arrayList, this.f3026x, this.f3027y, 2, i, i3);
            m1829d(arrayList, this.f3019q, this.f3020r, 1, i, i3);
            int size = arrayList.size();
            long j = 0;
            for (int i4 = 0; i4 < size; i4++) {
                Animator animator = (Animator) arrayList.get(i4);
                j = Math.max(j, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
            ofInt.setDuration(j);
            arrayList.add(0, ofInt);
            animatorSet.playTogether(arrayList);
            animatorSet.addListener(new C0894p(this, i3, m1830e(i), i, m1830e(i3)));
            animatorSet.start();
        } else if (i != i3) {
            if (i3 != 0 && (m1830e2 = m1830e(i3)) != null) {
                m1830e2.setVisibility(0);
                m1830e2.setAlpha(1.0f);
            }
            if (i != 0 && (m1830e = m1830e(i)) != null) {
                m1830e.setVisibility(4);
                if (i == 1) {
                    m1830e.setText((CharSequence) null);
                }
            }
            this.f3016n = i3;
        }
        TextInputLayout textInputLayout = this.f3010h;
        textInputLayout.m2653r();
        textInputLayout.m2656u(z2, false);
        textInputLayout.m2659x();
    }
}
