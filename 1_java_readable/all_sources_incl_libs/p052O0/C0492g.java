package p052O0;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.jarvis.assistant.data.model.GeminiConstants;

/* renamed from: O0.g */
/* loaded from: classes.dex */
public final class C0492g {

    /* renamed from: a */
    public CharSequence f1849a;

    /* renamed from: b */
    public final TextPaint f1850b;

    /* renamed from: c */
    public final int f1851c;

    /* renamed from: d */
    public int f1852d;

    /* renamed from: j */
    public boolean f1858j;

    /* renamed from: e */
    public Layout.Alignment f1853e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f */
    public int f1854f = Integer.MAX_VALUE;

    /* renamed from: g */
    public float f1855g = 1.0f;

    /* renamed from: h */
    public int f1856h = 1;

    /* renamed from: i */
    public boolean f1857i = true;

    /* renamed from: k */
    public TextUtils.TruncateAt f1859k = null;

    public C0492g(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f1849a = charSequence;
        this.f1850b = textPaint;
        this.f1851c = i;
        this.f1852d = charSequence.length();
    }

    /* renamed from: a */
    public final StaticLayout m1113a() {
        if (this.f1849a == null) {
            this.f1849a = GeminiConstants.RELEASE_API_KEY;
        }
        int max = Math.max(0, this.f1851c);
        CharSequence charSequence = this.f1849a;
        int i = this.f1854f;
        TextPaint textPaint = this.f1850b;
        if (i == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f1859k);
        }
        int min = Math.min(charSequence.length(), this.f1852d);
        this.f1852d = min;
        if (this.f1858j && this.f1854f == 1) {
            this.f1853e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
        obtain.setAlignment(this.f1853e);
        obtain.setIncludePad(this.f1857i);
        obtain.setTextDirection(this.f1858j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f1859k;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f1854f);
        float f3 = this.f1855g;
        if (f3 != 1.0f) {
            obtain.setLineSpacing(0.0f, f3);
        }
        if (this.f1854f > 1) {
            obtain.setHyphenationFrequency(this.f1856h);
        }
        return obtain.build();
    }
}
