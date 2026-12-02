package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p187z.C2385i;
import p187z.C2386j;
import p187z.C2390n;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
class ClockFaceView extends AbstractC1221e implements InterfaceC1220d {

    /* renamed from: A */
    public final SparseArray f4404A;

    /* renamed from: B */
    public final C1219c f4405B;

    /* renamed from: C */
    public final int[] f4406C;

    /* renamed from: D */
    public final float[] f4407D;

    /* renamed from: E */
    public final int f4408E;

    /* renamed from: F */
    public final int f4409F;

    /* renamed from: G */
    public final int f4410G;

    /* renamed from: H */
    public final int f4411H;

    /* renamed from: I */
    public final String[] f4412I;

    /* renamed from: J */
    public float f4413J;

    /* renamed from: K */
    public final ColorStateList f4414K;

    /* renamed from: w */
    public final ClockHandView f4415w;

    /* renamed from: x */
    public final Rect f4416x;

    /* renamed from: y */
    public final RectF f4417y;

    /* renamed from: z */
    public final Rect f4418z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4416x = new Rect();
        this.f4417y = new RectF();
        this.f4418z = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f4404A = sparseArray;
        this.f4407D = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8074e, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList m859B = AbstractC0407d.m859B(context, obtainStyledAttributes, 1);
        this.f4414K = m859B;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f4415w = clockHandView;
        this.f4408E = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = m859B.getColorForState(new int[]{android.R.attr.state_selected}, m859B.getDefaultColor());
        this.f4406C = new int[]{colorForState, colorForState, m859B.getDefaultColor()};
        clockHandView.f4421d.add(this);
        int defaultColor = AbstractC0415l.m961c0(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList m859B2 = AbstractC0407d.m859B(context, obtainStyledAttributes, 0);
        setBackgroundColor(m859B2 != null ? m859B2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1218b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f4405B = new C1219c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, GeminiConstants.RELEASE_API_KEY);
        this.f4412I = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z2 = false;
        for (int i = 0; i < Math.max(this.f4412I.length, size); i++) {
            TextView textView = (TextView) sparseArray.get(i);
            if (i >= this.f4412I.length) {
                removeView(textView);
                sparseArray.remove(i);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i, textView);
                    addView(textView);
                }
                textView.setText(this.f4412I[i]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i));
                int i3 = (i / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i3));
                z2 = i3 > 1 ? true : z2;
                AbstractC0521P.m1224l(textView, this.f4405B);
                textView.setTextColor(this.f4414K);
            }
        }
        ClockHandView clockHandView2 = this.f4415w;
        if (clockHandView2.f4420c && !z2) {
            clockHandView2.f4431n = 1;
        }
        clockHandView2.f4420c = z2;
        clockHandView2.invalidate();
        this.f4409F = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f4410G = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f4411H = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.AbstractC1221e
    /* renamed from: l */
    public final void mo2666l() {
        C2390n c2390n = new C2390n();
        c2390n.m4963b(this);
        HashMap hashMap = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i3 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i3 == null) {
                    i3 = 1;
                }
                if (!hashMap.containsKey(i3)) {
                    hashMap.put(i3, new ArrayList());
                }
                ((List) hashMap.get(i3)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            int round = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f4438u * 0.66f) : this.f4438u;
            Iterator it = list.iterator();
            float f3 = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap hashMap2 = c2390n.f8050c;
                if (!hashMap2.containsKey(Integer.valueOf(id))) {
                    hashMap2.put(Integer.valueOf(id), new C2385i());
                }
                C2386j c2386j = ((C2385i) hashMap2.get(Integer.valueOf(id))).f7946d;
                c2386j.f8016z = R.id.circle_center;
                c2386j.f7950A = round;
                c2386j.f7951B = f3;
                f3 += 360.0f / list.size();
            }
        }
        c2390n.m4962a(this);
        setConstraintSet(null);
        requestLayout();
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f4404A;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i4)).setVisibility(0);
            i4++;
        }
    }

    /* renamed from: m */
    public final void m2667m() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f4415w.f4425h;
        float f3 = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.f4404A;
            int size = sparseArray.size();
            rectF = this.f4417y;
            rect = this.f4416x;
            if (i >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f3) {
                    textView = textView2;
                    f3 = height;
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            TextView textView3 = (TextView) sparseArray.get(i3);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f4418z);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f4406C, this.f4407D, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f4412I.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        m2667m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f4411H / Math.max(Math.max(this.f4409F / displayMetrics.heightPixels, this.f4410G / displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
