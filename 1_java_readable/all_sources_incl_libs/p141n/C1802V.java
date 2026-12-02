package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p010C1.AbstractC0087a;
import p011C2.C0121h;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p074U.AbstractC0746a;
import p077V.AbstractC0788m;
import p077V.AbstractC0791p;
import p092a.AbstractC0979a;
import p116g.AbstractC1399a;

/* renamed from: n.V */
/* loaded from: classes.dex */
public final class C1802V {

    /* renamed from: a */
    public final TextView f6276a;

    /* renamed from: b */
    public C0121h f6277b;

    /* renamed from: c */
    public C0121h f6278c;

    /* renamed from: d */
    public C0121h f6279d;

    /* renamed from: e */
    public C0121h f6280e;

    /* renamed from: f */
    public C0121h f6281f;

    /* renamed from: g */
    public C0121h f6282g;

    /* renamed from: h */
    public C0121h f6283h;

    /* renamed from: i */
    public final C1825e0 f6284i;

    /* renamed from: j */
    public int f6285j = 0;

    /* renamed from: k */
    public int f6286k = -1;

    /* renamed from: l */
    public Typeface f6287l;

    /* renamed from: m */
    public boolean f6288m;

    public C1802V(TextView textView) {
        this.f6276a = textView;
        this.f6284i = new C1825e0(textView);
    }

    /* renamed from: c */
    public static C0121h m4055c(Context context, C1856s c1856s, int i) {
        ColorStateList m4038f;
        synchronized (c1856s) {
            m4038f = c1856s.f6429a.m4038f(context, i);
        }
        if (m4038f == null) {
            return null;
        }
        C0121h c0121h = new C0121h();
        c0121h.f442b = true;
        c0121h.f443c = m4038f;
        return c0121h;
    }

    /* renamed from: h */
    public static void m4056h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            AbstractC0746a.m1603a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            AbstractC0746a.m1603a(editorInfo, text);
            return;
        }
        int i3 = editorInfo.initialSelStart;
        int i4 = editorInfo.initialSelEnd;
        int i5 = i3 > i4 ? i4 : i3;
        if (i3 <= i4) {
            i3 = i4;
        }
        int length = text.length();
        if (i5 < 0 || i3 > length) {
            AbstractC0979a.m2035X(editorInfo, null, 0, 0);
            return;
        }
        int i6 = editorInfo.inputType & 4095;
        if (i6 == 129 || i6 == 225 || i6 == 18) {
            AbstractC0979a.m2035X(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            AbstractC0979a.m2035X(editorInfo, text, i5, i3);
            return;
        }
        int i7 = i3 - i5;
        int i8 = i7 > 1024 ? 0 : i7;
        int i9 = 2048 - i8;
        int min = Math.min(text.length() - i3, i9 - Math.min(i5, (int) (i9 * 0.8d)));
        int min2 = Math.min(i5, i9 - min);
        int i10 = i5 - min2;
        if (Character.isLowSurrogate(text.charAt(i10))) {
            i10++;
            min2--;
        }
        if (Character.isHighSurrogate(text.charAt((i3 + min) - 1))) {
            min--;
        }
        int i11 = min2 + i8;
        AbstractC0979a.m2035X(editorInfo, i8 != i7 ? TextUtils.concat(text.subSequence(i10, i10 + min2), text.subSequence(i3, min + i3)) : text.subSequence(i10, i11 + min + i10), min2, i11);
    }

    /* renamed from: a */
    public final void m4057a(Drawable drawable, C0121h c0121h) {
        if (drawable == null || c0121h == null) {
            return;
        }
        C1856s.m4116e(drawable, c0121h, this.f6276a.getDrawableState());
    }

    /* renamed from: b */
    public final void m4058b() {
        C0121h c0121h = this.f6277b;
        TextView textView = this.f6276a;
        if (c0121h != null || this.f6278c != null || this.f6279d != null || this.f6280e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m4057a(compoundDrawables[0], this.f6277b);
            m4057a(compoundDrawables[1], this.f6278c);
            m4057a(compoundDrawables[2], this.f6279d);
            m4057a(compoundDrawables[3], this.f6280e);
        }
        if (this.f6281f == null && this.f6282g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m4057a(compoundDrawablesRelative[0], this.f6281f);
        m4057a(compoundDrawablesRelative[2], this.f6282g);
    }

    /* renamed from: d */
    public final ColorStateList m4059d() {
        C0121h c0121h = this.f6283h;
        if (c0121h != null) {
            return (ColorStateList) c0121h.f443c;
        }
        return null;
    }

    /* renamed from: e */
    public final PorterDuff.Mode m4060e() {
        C0121h c0121h = this.f6283h;
        if (c0121h != null) {
            return (PorterDuff.Mode) c0121h.f444d;
        }
        return null;
    }

    /* renamed from: f */
    public final void m4061f(AttributeSet attributeSet, int i) {
        boolean z2;
        boolean z3;
        String str;
        String str2;
        int i3;
        int i4;
        int i5;
        float f3;
        ColorStateList colorStateList;
        int resourceId;
        int i6;
        int resourceId2;
        int i7;
        TextView textView = this.f6276a;
        Context context = textView.getContext();
        C1856s m4113a = C1856s.m4113a();
        int[] iArr = AbstractC1399a.f5110h;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, i);
        AbstractC0521P.m1223k(textView, textView.getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, i);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f6277b = m4055c(context, m4113a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f6278c = m4055c(context, m4113a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f6279d = m4055c(context, m4113a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f6280e = m4055c(context, m4113a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f6281f = m4055c(context, m4113a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f6282g = m4055c(context, m4113a, typedArray.getResourceId(6, 0));
        }
        m589t.m610w();
        boolean z4 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC1399a.f5125w;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C0247h c0247h = new C0247h(context, obtainStyledAttributes);
            if (z4 || !obtainStyledAttributes.hasValue(14)) {
                z2 = false;
                z3 = false;
            } else {
                z2 = obtainStyledAttributes.getBoolean(14, false);
                z3 = true;
            }
            m4068n(context, c0247h);
            if (obtainStyledAttributes.hasValue(15)) {
                str2 = obtainStyledAttributes.getString(15);
                i7 = 13;
            } else {
                i7 = 13;
                str2 = null;
            }
            str = obtainStyledAttributes.hasValue(i7) ? obtainStyledAttributes.getString(i7) : null;
            c0247h.m610w();
        } else {
            z2 = false;
            z3 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        C0247h c0247h2 = new C0247h(context, obtainStyledAttributes2);
        if (!z4 && obtainStyledAttributes2.hasValue(14)) {
            z2 = obtainStyledAttributes2.getBoolean(14, false);
            z3 = true;
        }
        boolean z5 = z2;
        int i8 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes2.hasValue(15)) {
            str2 = obtainStyledAttributes2.getString(15);
        }
        if (obtainStyledAttributes2.hasValue(13)) {
            str = obtainStyledAttributes2.getString(13);
        }
        if (i8 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4068n(context, c0247h2);
        c0247h2.m610w();
        if (!z4 && z3) {
            textView.setAllCaps(z5);
        }
        Typeface typeface = this.f6287l;
        if (typeface != null) {
            if (this.f6286k == -1) {
                textView.setTypeface(typeface, this.f6285j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            AbstractC1798T.m4053d(textView, str);
        }
        if (str2 != null) {
            AbstractC1796S.m4048b(textView, AbstractC1796S.m4047a(str2));
        }
        int[] iArr3 = AbstractC1399a.f5111i;
        C1825e0 c1825e0 = this.f6284i;
        Context context2 = c1825e0.f6340j;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = c1825e0.f6339i;
        AbstractC0521P.m1223k(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes3, i);
        if (obtainStyledAttributes3.hasValue(5)) {
            c1825e0.f6331a = obtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes3.hasValue(4) ? obtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes3.hasValue(2) ? obtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes3.hasValue(1) ? obtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (obtainStyledAttributes3.hasValue(3) && (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i9 = 0; i9 < length; i9++) {
                    iArr4[i9] = obtainTypedArray.getDimensionPixelSize(i9, -1);
                }
                c1825e0.f6336f = C1825e0.m4084b(iArr4);
                c1825e0.m4092i();
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes3.recycle();
        if (!c1825e0.m4093j()) {
            c1825e0.f6331a = 0;
        } else if (c1825e0.f6331a == 1) {
            if (!c1825e0.f6337g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i6 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c1825e0.m4094k(dimension2, dimension3, dimension);
            }
            c1825e0.m4091h();
        }
        if (AbstractC1835h1.f6351c && c1825e0.f6331a != 0) {
            int[] iArr5 = c1825e0.f6336f;
            if (iArr5.length > 0) {
                if (AbstractC1798T.m4050a(textView) != -1.0f) {
                    AbstractC1798T.m4051b(textView, Math.round(c1825e0.f6334d), Math.round(c1825e0.f6335e), Math.round(c1825e0.f6333c), 0);
                } else {
                    AbstractC1798T.m4052c(textView, iArr5, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        Drawable m4117b = resourceId4 != -1 ? m4113a.m4117b(context, resourceId4) : null;
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        Drawable m4117b2 = resourceId5 != -1 ? m4113a.m4117b(context, resourceId5) : null;
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        Drawable m4117b3 = resourceId6 != -1 ? m4113a.m4117b(context, resourceId6) : null;
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        Drawable m4117b4 = resourceId7 != -1 ? m4113a.m4117b(context, resourceId7) : null;
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        Drawable m4117b5 = resourceId8 != -1 ? m4113a.m4117b(context, resourceId8) : null;
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        Drawable m4117b6 = resourceId9 != -1 ? m4113a.m4117b(context, resourceId9) : null;
        if (m4117b5 != null || m4117b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (m4117b5 == null) {
                m4117b5 = compoundDrawablesRelative[0];
            }
            if (m4117b2 == null) {
                m4117b2 = compoundDrawablesRelative[1];
            }
            if (m4117b6 == null) {
                m4117b6 = compoundDrawablesRelative[2];
            }
            if (m4117b4 == null) {
                m4117b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(m4117b5, m4117b2, m4117b6, m4117b4);
        } else if (m4117b != null || m4117b2 != null || m4117b3 != null || m4117b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (m4117b == null) {
                    m4117b = compoundDrawables[0];
                }
                if (m4117b2 == null) {
                    m4117b2 = compoundDrawables[1];
                }
                if (m4117b3 == null) {
                    m4117b3 = compoundDrawables[2];
                }
                if (m4117b4 == null) {
                    m4117b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(m4117b, m4117b2, m4117b3, m4117b4);
            } else {
                if (m4117b2 == null) {
                    m4117b2 = compoundDrawablesRelative2[1];
                }
                if (m4117b4 == null) {
                    m4117b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, m4117b2, compoundDrawablesRelative2[2], m4117b4);
            }
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC0415l.m961c0(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            AbstractC0788m.m1695f(textView, colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            i3 = -1;
            AbstractC0788m.m1696g(textView, AbstractC1843l0.m4103c(obtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i3 = -1;
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, i3);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, i3);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue == null || peekValue.type != 5) {
                i4 = -1;
                f3 = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
                i5 = -1;
            } else {
                int i10 = peekValue.data;
                int i11 = i10 & 15;
                f3 = TypedValue.complexToFloat(i10);
                i5 = i11;
                i4 = -1;
            }
        } else {
            i4 = -1;
            i5 = -1;
            f3 = -1.0f;
        }
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i4) {
            AbstractC0979a.m2032U(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i4) {
            AbstractC0979a.m2033V(textView, dimensionPixelSize2);
        }
        if (f3 != -1.0f) {
            if (i5 == i4) {
                AbstractC0979a.m2034W(textView, (int) f3);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0791p.m1703a(textView, i5, f3);
            } else {
                AbstractC0979a.m2034W(textView, Math.round(TypedValue.applyDimension(i5, f3, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* renamed from: g */
    public final void m4062g(Context context, int i) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC1399a.f5125w);
        C0247h c0247h = new C0247h(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f6276a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4068n(context, c0247h);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC1798T.m4053d(textView, string);
        }
        c0247h.m610w();
        Typeface typeface = this.f6287l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6285j);
        }
    }

    /* renamed from: i */
    public final void m4063i(int i, int i3, int i4, int i5) {
        C1825e0 c1825e0 = this.f6284i;
        if (c1825e0.m4093j()) {
            DisplayMetrics displayMetrics = c1825e0.f6340j.getResources().getDisplayMetrics();
            c1825e0.m4094k(TypedValue.applyDimension(i5, i, displayMetrics), TypedValue.applyDimension(i5, i3, displayMetrics), TypedValue.applyDimension(i5, i4, displayMetrics));
            if (c1825e0.m4091h()) {
                c1825e0.m4087a();
            }
        }
    }

    /* renamed from: j */
    public final void m4064j(int[] iArr, int i) {
        C1825e0 c1825e0 = this.f6284i;
        if (c1825e0.m4093j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1825e0.f6340j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr2[i3] = Math.round(TypedValue.applyDimension(i, iArr[i3], displayMetrics));
                    }
                }
                c1825e0.f6336f = C1825e0.m4084b(iArr2);
                if (!c1825e0.m4092i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1825e0.f6337g = false;
            }
            if (c1825e0.m4091h()) {
                c1825e0.m4087a();
            }
        }
    }

    /* renamed from: k */
    public final void m4065k(int i) {
        C1825e0 c1825e0 = this.f6284i;
        if (c1825e0.m4093j()) {
            if (i == 0) {
                c1825e0.f6331a = 0;
                c1825e0.f6334d = -1.0f;
                c1825e0.f6335e = -1.0f;
                c1825e0.f6333c = -1.0f;
                c1825e0.f6336f = new int[0];
                c1825e0.f6332b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c1825e0.f6340j.getResources().getDisplayMetrics();
            c1825e0.m4094k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1825e0.m4091h()) {
                c1825e0.m4087a();
            }
        }
    }

    /* renamed from: l */
    public final void m4066l(ColorStateList colorStateList) {
        if (this.f6283h == null) {
            this.f6283h = new C0121h();
        }
        C0121h c0121h = this.f6283h;
        c0121h.f443c = colorStateList;
        c0121h.f442b = colorStateList != null;
        this.f6277b = c0121h;
        this.f6278c = c0121h;
        this.f6279d = c0121h;
        this.f6280e = c0121h;
        this.f6281f = c0121h;
        this.f6282g = c0121h;
    }

    /* renamed from: m */
    public final void m4067m(PorterDuff.Mode mode) {
        if (this.f6283h == null) {
            this.f6283h = new C0121h();
        }
        C0121h c0121h = this.f6283h;
        c0121h.f444d = mode;
        c0121h.f441a = mode != null;
        this.f6277b = c0121h;
        this.f6278c = c0121h;
        this.f6279d = c0121h;
        this.f6280e = c0121h;
        this.f6281f = c0121h;
        this.f6282g = c0121h;
    }

    /* renamed from: n */
    public final void m4068n(Context context, C0247h c0247h) {
        String string;
        int i = this.f6285j;
        TypedArray typedArray = (TypedArray) c0247h.f886c;
        this.f6285j = typedArray.getInt(2, i);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.f6286k = i4;
            if (i4 != -1) {
                this.f6285j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f6288m = false;
                int i5 = typedArray.getInt(1, 1);
                if (i5 == 1) {
                    this.f6287l = Typeface.SANS_SERIF;
                    return;
                } else if (i5 == 2) {
                    this.f6287l = Typeface.SERIF;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.f6287l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f6287l = null;
        int i6 = typedArray.hasValue(12) ? 12 : 10;
        int i7 = this.f6286k;
        int i8 = this.f6285j;
        if (!context.isRestricted()) {
            try {
                Typeface m603n = c0247h.m603n(i6, this.f6285j, new C1793Q(this, i7, i8, new WeakReference(this.f6276a)));
                if (m603n != null) {
                    if (i3 < 28 || this.f6286k == -1) {
                        this.f6287l = m603n;
                    } else {
                        this.f6287l = AbstractC1800U.m4054a(Typeface.create(m603n, 0), this.f6286k, (this.f6285j & 2) != 0);
                    }
                }
                this.f6288m = this.f6287l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f6287l != null || (string = typedArray.getString(i6)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f6286k == -1) {
            this.f6287l = Typeface.create(string, this.f6285j);
        } else {
            this.f6287l = AbstractC1800U.m4054a(Typeface.create(string, 0), this.f6286k, (this.f6285j & 2) != 0);
        }
    }
}
