package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p012D.RunnableC0140a;
import p043L1.C0431b;
import p055P.AbstractC0521P;
import p075U0.C0754g;
import p075U0.C0755h;
import p188z0.AbstractC2397a;

/* renamed from: com.google.android.material.timepicker.e */
/* loaded from: classes.dex */
public abstract class AbstractC1221e extends ConstraintLayout {

    /* renamed from: t */
    public final RunnableC0140a f4437t;

    /* renamed from: u */
    public int f4438u;

    /* renamed from: v */
    public final C0754g f4439v;

    public AbstractC1221e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        C0754g c0754g = new C0754g();
        this.f4439v = c0754g;
        C0755h c0755h = new C0755h(0.5f);
        C0431b m1656e = c0754g.f2480b.f2463a.m1656e();
        m1656e.f1525e = c0755h;
        m1656e.f1526f = c0755h;
        m1656e.f1527g = c0755h;
        m1656e.f1528h = c0755h;
        c0754g.setShapeAppearanceModel(m1656e.m1025a());
        this.f4439v.m1646l(ColorStateList.valueOf(-1));
        C0754g c0754g2 = this.f4439v;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setBackground(c0754g2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8093x, R.attr.materialClockStyle, 0);
        this.f4438u = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f4437t = new RunnableC0140a(16, this);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0140a runnableC0140a = this.f4437t;
            handler.removeCallbacks(runnableC0140a);
            handler.post(runnableC0140a);
        }
    }

    /* renamed from: l */
    public abstract void mo2666l();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        mo2666l();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0140a runnableC0140a = this.f4437t;
            handler.removeCallbacks(runnableC0140a);
            handler.post(runnableC0140a);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.f4439v.m1646l(ColorStateList.valueOf(i));
    }
}
