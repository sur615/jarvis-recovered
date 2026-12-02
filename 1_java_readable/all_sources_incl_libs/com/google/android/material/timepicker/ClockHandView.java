package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
class ClockHandView extends View {

    /* renamed from: b */
    public final ValueAnimator f4419b;

    /* renamed from: c */
    public boolean f4420c;

    /* renamed from: d */
    public final ArrayList f4421d;

    /* renamed from: e */
    public final int f4422e;

    /* renamed from: f */
    public final float f4423f;

    /* renamed from: g */
    public final Paint f4424g;

    /* renamed from: h */
    public final RectF f4425h;

    /* renamed from: i */
    public final int f4426i;

    /* renamed from: j */
    public float f4427j;

    /* renamed from: k */
    public boolean f4428k;

    /* renamed from: l */
    public double f4429l;

    /* renamed from: m */
    public int f4430m;

    /* renamed from: n */
    public int f4431n;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f4419b = new ValueAnimator();
        this.f4421d = new ArrayList();
        Paint paint = new Paint();
        this.f4424g = paint;
        this.f4425h = new RectF();
        this.f4431n = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8075f, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        AbstractC0407d.m876j0(context, R.attr.motionDurationLong2, 200);
        AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f3b);
        this.f4430m = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f4422e = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f4426i = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f4423f = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m2669b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final int m2668a(int i) {
        return i == 2 ? Math.round(this.f4430m * 0.66f) : this.f4430m;
    }

    /* renamed from: b */
    public final void m2669b(float f3) {
        ValueAnimator valueAnimator = this.f4419b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f4 = f3 % 360.0f;
        this.f4427j = f4;
        this.f4429l = Math.toRadians(f4 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float m2668a = m2668a(this.f4431n);
        float cos = (((float) Math.cos(this.f4429l)) * m2668a) + width;
        float sin = (m2668a * ((float) Math.sin(this.f4429l))) + height;
        float f5 = this.f4422e;
        this.f4425h.set(cos - f5, sin - f5, cos + f5, sin + f5);
        Iterator it = this.f4421d.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((InterfaceC1220d) it.next());
            if (Math.abs(clockFaceView.f4413J - f4) > 0.001f) {
                clockFaceView.f4413J = f4;
                clockFaceView.m2667m();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f3 = width;
        float m2668a = m2668a(this.f4431n);
        float cos = (((float) Math.cos(this.f4429l)) * m2668a) + f3;
        float f4 = height;
        float sin = (m2668a * ((float) Math.sin(this.f4429l))) + f4;
        Paint paint = this.f4424g;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f4422e, paint);
        double sin2 = Math.sin(this.f4429l);
        paint.setStrokeWidth(this.f4426i);
        canvas.drawLine(f3, f4, width + ((int) (Math.cos(this.f4429l) * r12)), height + ((int) (r12 * sin2)), paint);
        canvas.drawCircle(f3, f4, this.f4423f, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        if (this.f4419b.isRunning()) {
            return;
        }
        m2669b(this.f4427j);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        boolean z4 = false;
        if (actionMasked == 0) {
            this.f4428k = false;
            z2 = true;
            z3 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z3 = this.f4428k;
            if (this.f4420c) {
                this.f4431n = ((float) Math.hypot((double) (x3 - ((float) (getWidth() / 2))), (double) (y3 - ((float) (getHeight() / 2))))) <= ((float) m2668a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z2 = false;
        } else {
            z3 = false;
            z2 = false;
        }
        boolean z5 = this.f4428k;
        int degrees = (int) Math.toDegrees(Math.atan2(y3 - (getHeight() / 2), x3 - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f3 = i;
        boolean z6 = this.f4427j != f3;
        if (!z2 || !z6) {
            if (z6 || z3) {
                m2669b(f3);
            }
            this.f4428k = z5 | z4;
            return true;
        }
        z4 = true;
        this.f4428k = z5 | z4;
        return true;
    }
}
