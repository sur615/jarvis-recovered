package com.jarvis.assistant.p104ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.jarvis.assistant.R;
import kotlin.jvm.internal.AbstractC1547i;

/* loaded from: classes.dex */
public final class CurvedDockLineView extends View {

    /* renamed from: b */
    public final Path f4787b;

    /* renamed from: c */
    public final Paint f4788c;

    /* renamed from: d */
    public final Paint f4789d;

    /* renamed from: e */
    public final int f4790e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurvedDockLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AbstractC1547i.m3505e("context", context);
        this.f4787b = new Path();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(m3158a(1.6f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.f4788c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(m3158a(4.5f));
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        this.f4789d = paint2;
        this.f4790e = Color.parseColor("#4FE3FF");
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
        int i = typedValue.data;
        this.f4790e = i == 0 ? Color.parseColor("#4FE3FF") : i;
        m3159b(getWidth(), getHeight());
        invalidate();
    }

    /* renamed from: a */
    public final float m3158a(float f3) {
        return f3 * getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public final void m3159b(int i, int i3) {
        int i4 = this.f4790e;
        if (i <= 0 || i3 <= 0) {
            return;
        }
        float f3 = i;
        int[] iArr = {0, Color.argb(50, 255, 255, 255), Color.argb(160, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(250, 255, 255, 255), Color.argb(160, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(50, 255, 255, 255), 0};
        float[] fArr = {0.0f, 0.15f, 0.4f, 0.5f, 0.6f, 0.85f, 1.0f};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f4788c.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, iArr, fArr, tileMode));
        this.f4789d.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{0, Color.argb(15, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(80, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(140, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(80, Color.red(i4), Color.green(i4), Color.blue(i4)), Color.argb(15, Color.red(i4), Color.green(i4), Color.blue(i4)), 0}, fArr, tileMode));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC1547i.m3505e("canvas", canvas);
        super.onDraw(canvas);
        Path path = this.f4787b;
        if (path.isEmpty()) {
            return;
        }
        canvas.drawPath(path, this.f4789d);
        canvas.drawPath(path, this.f4788c);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i3, int i4, int i5) {
        super.onSizeChanged(i, i3, i4, i5);
        if (i <= 0 || i3 <= 0) {
            return;
        }
        float f3 = i;
        Path path = this.f4787b;
        path.reset();
        float f4 = f3 / 2.0f;
        float m3158a = i3 - m3158a(3.0f);
        float m3158a2 = m3158a(7.5f);
        float m3158a3 = m3158a(29.0f);
        float m3158a4 = m3158a(12.0f);
        float m3158a5 = m3158a(14.0f);
        float f5 = f4 - m3158a3;
        path.moveTo(m3158a5, m3158a);
        path.lineTo(f5 - m3158a4, m3158a);
        float f6 = m3158a3 * 0.52f;
        float f7 = m3158a - m3158a2;
        path.cubicTo(f5, m3158a, f4 - f6, f7, f4, f7);
        float f8 = f4 + m3158a3;
        path.cubicTo(f4 + f6, f7, f8, m3158a, f8 + m3158a4, m3158a);
        path.lineTo(f3 - m3158a5, m3158a);
        m3159b(i, i3);
    }
}
