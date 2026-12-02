package p049N;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* renamed from: N.e */
/* loaded from: classes.dex */
public final class C0476e {

    /* renamed from: a */
    public final TextPaint f1760a;

    /* renamed from: b */
    public final TextDirectionHeuristic f1761b;

    /* renamed from: c */
    public final int f1762c;

    /* renamed from: d */
    public final int f1763d;

    public C0476e(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i3) {
        PrecomputedText.Params.Builder breakStrategy;
        PrecomputedText.Params.Builder hyphenationFrequency;
        PrecomputedText.Params.Builder textDirection;
        if (Build.VERSION.SDK_INT >= 29) {
            breakStrategy = AbstractC0475d.m1072j(textPaint).setBreakStrategy(i);
            hyphenationFrequency = breakStrategy.setHyphenationFrequency(i3);
            textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
            textDirection.build();
        }
        this.f1760a = textPaint;
        this.f1761b = textDirectionHeuristic;
        this.f1762c = i;
        this.f1763d = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0476e)) {
            return false;
        }
        C0476e c0476e = (C0476e) obj;
        if (this.f1762c == c0476e.f1762c && this.f1763d == c0476e.f1763d) {
            TextPaint textPaint = this.f1760a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = c0476e.f1760a;
            return textSize == textPaint2.getTextSize() && textPaint.getTextScaleX() == textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags() && textPaint.getTextLocales().equals(textPaint2.getTextLocales()) && (textPaint.getTypeface() != null ? textPaint.getTypeface().equals(textPaint2.getTypeface()) : textPaint2.getTypeface() == null) && this.f1761b == c0476e.f1761b;
        }
        return false;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f1760a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f1761b, Integer.valueOf(this.f1762c), Integer.valueOf(this.f1763d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f1760a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.f1761b);
        sb.append(", breakStrategy=" + this.f1762c);
        sb.append(", hyphenationFrequency=" + this.f1763d);
        sb.append("}");
        return sb.toString();
    }

    public C0476e(PrecomputedText.Params params) {
        TextPaint textPaint;
        TextDirectionHeuristic textDirection;
        int breakStrategy;
        int hyphenationFrequency;
        textPaint = params.getTextPaint();
        this.f1760a = textPaint;
        textDirection = params.getTextDirection();
        this.f1761b = textDirection;
        breakStrategy = params.getBreakStrategy();
        this.f1762c = breakStrategy;
        hyphenationFrequency = params.getHyphenationFrequency();
        this.f1763d = hyphenationFrequency;
    }
}
