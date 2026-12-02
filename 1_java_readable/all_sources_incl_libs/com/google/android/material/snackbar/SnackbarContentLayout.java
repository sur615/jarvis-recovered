package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: b */
    public TextView f4318b;

    /* renamed from: c */
    public Button f4319c;

    /* renamed from: d */
    public final TimeInterpolator f4320d;

    /* renamed from: e */
    public int f4321e;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4320d = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f3b);
    }

    /* renamed from: a */
    public final boolean m2635a(int i, int i3, int i4) {
        boolean z2;
        if (i != getOrientation()) {
            setOrientation(i);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f4318b.getPaddingTop() == i3 && this.f4318b.getPaddingBottom() == i4) {
            return z2;
        }
        TextView textView = this.f4318b;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i3, textView.getPaddingEnd(), i4);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i3, textView.getPaddingRight(), i4);
        return true;
    }

    public Button getActionView() {
        return this.f4319c;
    }

    public TextView getMessageView() {
        return this.f4318b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f4318b = (TextView) findViewById(R.id.snackbar_text);
        this.f4319c = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f4318b.getLayout();
        boolean z2 = layout != null && layout.getLineCount() > 1;
        if (!z2 || this.f4321e <= 0 || this.f4319c.getMeasuredWidth() <= this.f4321e) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m2635a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m2635a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i3);
    }

    public void setMaxInlineActionWidth(int i) {
        this.f4321e = i;
    }
}
