package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import p033I0.C0331d;
import p040K2.AbstractC0407d;
import p052O0.AbstractC0496k;
import p060Q0.C0629a;
import p077V.AbstractC0777b;
import p084X0.C0899u;
import p087Y0.C0920a;
import p090Z0.AbstractC0969a;
import p092a.AbstractC0979a;
import p120h.C1414G;
import p141n.C1763B;
import p141n.C1810Z;
import p141n.C1848o;
import p141n.C1850p;
import p141n.C1852q;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C1414G {
    @Override // p120h.C1414G
    /* renamed from: a */
    public final C1848o mo2660a(Context context, AttributeSet attributeSet) {
        return new C0899u(context, attributeSet);
    }

    @Override // p120h.C1414G
    /* renamed from: b */
    public final C1850p mo2661b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p120h.C1414G
    /* renamed from: c */
    public final C1852q mo2662c(Context context, AttributeSet attributeSet) {
        return new C0331d(context, attributeSet);
    }

    @Override // p120h.C1414G
    /* renamed from: d */
    public final C1763B mo2663d(Context context, AttributeSet attributeSet) {
        C0629a c0629a = new C0629a(AbstractC0969a.m1987a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = c0629a.getContext();
        TypedArray m1120f = AbstractC0496k.m1120f(context2, attributeSet, AbstractC2397a.f8087r, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (m1120f.hasValue(0)) {
            AbstractC0777b.m1669c(c0629a, AbstractC0407d.m859B(context2, m1120f, 0));
        }
        c0629a.f2152g = m1120f.getBoolean(1, false);
        m1120f.recycle();
        return c0629a;
    }

    @Override // p120h.C1414G
    /* renamed from: e */
    public final C1810Z mo2664e(Context context, AttributeSet attributeSet) {
        C0920a c0920a = new C0920a(AbstractC0969a.m1987a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = c0920a.getContext();
        if (AbstractC0979a.m2026M(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = AbstractC2397a.f8091v;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int m1886h = C0920a.m1886h(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (m1886h == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC2397a.f8090u);
                    int m1886h2 = C0920a.m1886h(c0920a.getContext(), obtainStyledAttributes3, 1, 2);
                    obtainStyledAttributes3.recycle();
                    if (m1886h2 >= 0) {
                        c0920a.setLineHeight(m1886h2);
                    }
                }
            }
        }
        return c0920a;
    }
}
