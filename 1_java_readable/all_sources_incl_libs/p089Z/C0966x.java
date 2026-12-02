package p089Z;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import p004B.C0040j;
import p051O.AbstractC0485e;
import p093a0.C0980a;

/* renamed from: Z.x */
/* loaded from: classes.dex */
public final class C0966x extends ReplacementSpan {

    /* renamed from: b */
    public final C0965w f3183b;

    /* renamed from: e */
    public TextPaint f3186e;

    /* renamed from: a */
    public final Paint.FontMetricsInt f3182a = new Paint.FontMetricsInt();

    /* renamed from: c */
    public short f3184c = -1;

    /* renamed from: d */
    public float f3185d = 1.0f;

    public C0966x(C0965w c0965w) {
        AbstractC0485e.m1095d("rasterizer cannot be null", c0965w);
        this.f3183b = c0965w;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i3, float f3, int i4, int i5, int i6, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i3, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f3186e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f3186e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
            }
            if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f3, i4, f3 + this.f3184c, i6, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        C0952j.m1965a().getClass();
        float f4 = i5;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        C0965w c0965w = this.f3183b;
        C0040j c0040j = c0965w.f3180b;
        Typeface typeface = (Typeface) c0040j.f120e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c0040j.f118c, c0965w.f3179a * 2, 2, f3, f4, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f3182a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C0965w c0965w = this.f3183b;
        this.f3185d = abs / (c0965w.m1985c().m1132a(14) != 0 ? ((ByteBuffer) r8.f1907e).getShort(r1 + r8.f1904b) : (short) 0);
        C0980a m1985c = c0965w.m1985c();
        int m1132a = m1985c.m1132a(14);
        if (m1132a != 0) {
            ((ByteBuffer) m1985c.f1907e).getShort(m1132a + m1985c.f1904b);
        }
        short s3 = (short) ((c0965w.m1985c().m1132a(12) != 0 ? ((ByteBuffer) r5.f1907e).getShort(r7 + r5.f1904b) : (short) 0) * this.f3185d);
        this.f3184c = s3;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
