package p141n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: n.e0 */
/* loaded from: classes.dex */
public final class C1825e0 {

    /* renamed from: l */
    public static final RectF f6329l = new RectF();

    /* renamed from: m */
    public static final ConcurrentHashMap f6330m = new ConcurrentHashMap();

    /* renamed from: a */
    public int f6331a = 0;

    /* renamed from: b */
    public boolean f6332b = false;

    /* renamed from: c */
    public float f6333c = -1.0f;

    /* renamed from: d */
    public float f6334d = -1.0f;

    /* renamed from: e */
    public float f6335e = -1.0f;

    /* renamed from: f */
    public int[] f6336f = new int[0];

    /* renamed from: g */
    public boolean f6337g = false;

    /* renamed from: h */
    public TextPaint f6338h;

    /* renamed from: i */
    public final TextView f6339i;

    /* renamed from: j */
    public final Context f6340j;

    /* renamed from: k */
    public final C1816b0 f6341k;

    public C1825e0(TextView textView) {
        this.f6339i = textView;
        this.f6340j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f6341k = new C1819c0();
        } else {
            this.f6341k = new C1816b0();
        }
    }

    /* renamed from: b */
    public static int[] m4084b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr2;
    }

    /* renamed from: d */
    public static Method m4085d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f6330m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, null)) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* renamed from: e */
    public static Object m4086e(Object obj, String str, Object obj2) {
        try {
            return m4085d(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public final void m4087a() {
        if (m4089f()) {
            if (this.f6332b) {
                if (this.f6339i.getMeasuredHeight() <= 0 || this.f6339i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f6341k.mo4079b(this.f6339i) ? 1048576 : (this.f6339i.getMeasuredWidth() - this.f6339i.getTotalPaddingLeft()) - this.f6339i.getTotalPaddingRight();
                int height = (this.f6339i.getHeight() - this.f6339i.getCompoundPaddingBottom()) - this.f6339i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f6329l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float m4088c = m4088c(rectF);
                        if (m4088c != this.f6339i.getTextSize()) {
                            m4090g(0, m4088c);
                        }
                    } finally {
                    }
                }
            }
            this.f6332b = true;
        }
    }

    /* renamed from: c */
    public final int m4088c(RectF rectF) {
        CharSequence transformation;
        int length = this.f6336f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i = length - 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 <= i) {
            int i5 = (i4 + i) / 2;
            int i6 = this.f6336f[i5];
            TextView textView = this.f6339i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f6338h;
            if (textPaint == null) {
                this.f6338h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f6338h.set(textView.getPaint());
            this.f6338h.setTextSize(i6);
            StaticLayout m4077a = AbstractC1813a0.m4077a(text, (Layout.Alignment) m4086e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, this.f6339i, this.f6338h, this.f6341k);
            if ((maxLines == -1 || (m4077a.getLineCount() <= maxLines && m4077a.getLineEnd(m4077a.getLineCount() - 1) == text.length())) && m4077a.getHeight() <= rectF.bottom) {
                int i7 = i5 + 1;
                i3 = i4;
                i4 = i7;
            } else {
                i3 = i5 - 1;
                i = i3;
            }
        }
        return this.f6336f[i3];
    }

    /* renamed from: f */
    public final boolean m4089f() {
        return m4093j() && this.f6331a != 0;
    }

    /* renamed from: g */
    public final void m4090g(int i, float f3) {
        Context context = this.f6340j;
        float applyDimension = TypedValue.applyDimension(i, f3, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f6339i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f6332b = false;
                try {
                    Method m4085d = m4085d("nullLayouts");
                    if (m4085d != null) {
                        m4085d.invoke(textView, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (isInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* renamed from: h */
    public final boolean m4091h() {
        if (m4093j() && this.f6331a == 1) {
            if (!this.f6337g || this.f6336f.length == 0) {
                int floor = ((int) Math.floor((this.f6335e - this.f6334d) / this.f6333c)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round((i * this.f6333c) + this.f6334d);
                }
                this.f6336f = m4084b(iArr);
            }
            this.f6332b = true;
        } else {
            this.f6332b = false;
        }
        return this.f6332b;
    }

    /* renamed from: i */
    public final boolean m4092i() {
        boolean z2 = this.f6336f.length > 0;
        this.f6337g = z2;
        if (z2) {
            this.f6331a = 1;
            this.f6334d = r0[0];
            this.f6335e = r0[r1 - 1];
            this.f6333c = -1.0f;
        }
        return z2;
    }

    /* renamed from: j */
    public final boolean m4093j() {
        return !(this.f6339i instanceof C1860u);
    }

    /* renamed from: k */
    public final void m4094k(float f3, float f4, float f5) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f3 + "px) is less or equal to (0px)");
        }
        if (f4 <= f3) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f4 + "px) is less or equal to minimum auto-size text size (" + f3 + "px)");
        }
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f5 + "px) is less or equal to (0px)");
        }
        this.f6331a = 1;
        this.f6334d = f3;
        this.f6335e = f4;
        this.f6333c = f5;
        this.f6337g = false;
    }
}
