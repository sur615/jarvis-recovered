package p020F;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.jarvis.assistant.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;
import p008C.AbstractC0078a;
import p040K2.AbstractC0415l;

/* renamed from: F.c */
/* loaded from: classes.dex */
public abstract class AbstractC0200c {

    /* renamed from: a */
    public static final ThreadLocal f724a = new ThreadLocal();

    /* renamed from: a */
    public static ColorStateList m508a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m509b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m509b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f3;
        int attributeCount;
        int i;
        boolean z2;
        int[] iArr;
        int i3;
        boolean z3;
        int m498d;
        float f4;
        float f5;
        float f6;
        float cbrt;
        float f7;
        int i4;
        TypedValue typedValue;
        ?? r02 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        int[][] iArr2 = new int[20][];
        int[] iArr3 = new int[20];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == z4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr4 = AbstractC0078a.f333a;
                ?? obtainAttributes = theme2 == null ? r02.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i5, i5);
                int resourceId = obtainAttributes.getResourceId(i5, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f724a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r02.getValue(resourceId, typedValue, z4);
                    int i7 = typedValue.type;
                    if (i7 < 28 || i7 > 31) {
                        try {
                            color = m508a(r02, r02.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = obtainAttributes.getColor(i5, -65281);
                        }
                        f3 = !obtainAttributes.hasValue(z4) ? obtainAttributes.getFloat(z4, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        float f8 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        int i8 = i5;
                        for (i = i8; i < attributeCount; i++) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int i9 = i8 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[i8] = attributeNameResource;
                                i8 = i9;
                            }
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, i8);
                        float f9 = 0.0f;
                        float f10 = 100.0f;
                        z2 = f8 < 0.0f && f8 <= 100.0f;
                        if (f3 == 1.0f || z2) {
                            int m968i = AbstractC0415l.m968i((int) ((Color.alpha(color) * f3) + 0.5f), 0, 255);
                            if (z2) {
                                iArr = trimStateSet;
                                i3 = depth2;
                                z3 = true;
                            } else {
                                C0198a m493a = C0198a.m493a(color);
                                C0215r c0215r = C0215r.f754k;
                                float f11 = m493a.f712b;
                                if (f11 < 1.0d || Math.round(f8) <= 0.0d || Math.round(f8) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i3 = depth2;
                                    z3 = true;
                                    m498d = AbstractC0199b.m498d(f8);
                                } else {
                                    float f12 = m493a.f711a;
                                    float min = f12 < 0.0f ? 0.0f : Math.min(360.0f, f12);
                                    float f13 = 0.0f;
                                    float f14 = f11;
                                    C0198a c0198a = null;
                                    boolean z5 = true;
                                    while (true) {
                                        if (Math.abs(f13 - f11) >= 0.4f) {
                                            float f15 = 1000.0f;
                                            float f16 = f9;
                                            float f17 = f10;
                                            float f18 = 1000.0f;
                                            C0198a c0198a2 = null;
                                            while (true) {
                                                if (Math.abs(f16 - f17) <= 0.01f) {
                                                    i3 = depth2;
                                                    f4 = min;
                                                    f5 = f10;
                                                    z3 = true;
                                                    float f19 = f9;
                                                    iArr = trimStateSet;
                                                    f6 = f19;
                                                    break;
                                                }
                                                float f20 = ((f17 - f16) / 2.0f) + f16;
                                                int m495c = C0198a.m494b(f20, f14, min).m495c(C0215r.f754k);
                                                float m499e = AbstractC0199b.m499e(Color.red(m495c));
                                                float m499e2 = AbstractC0199b.m499e(Color.green(m495c));
                                                float m499e3 = AbstractC0199b.m499e(Color.blue(m495c));
                                                z3 = true;
                                                float[] fArr = AbstractC0199b.f720d[1];
                                                f5 = 100.0f;
                                                float f21 = ((m499e3 * fArr[2]) + ((m499e2 * fArr[1]) + (m499e * fArr[0]))) / 100.0f;
                                                if (f21 <= 0.008856452f) {
                                                    cbrt = f21 * 903.2963f;
                                                    i3 = depth2;
                                                } else {
                                                    i3 = depth2;
                                                    cbrt = (((float) Math.cbrt(f21)) * 116.0f) - 16.0f;
                                                }
                                                float abs = Math.abs(f8 - cbrt);
                                                if (abs < 0.2f) {
                                                    C0198a m493a2 = C0198a.m493a(m495c);
                                                    C0198a m494b = C0198a.m494b(m493a2.f713c, m493a2.f712b, min);
                                                    f7 = f20;
                                                    float f22 = m493a2.f714d - m494b.f714d;
                                                    f4 = min;
                                                    float f23 = m493a2.f715e - m494b.f715e;
                                                    float f24 = m493a2.f716f - m494b.f716f;
                                                    double sqrt = Math.sqrt((f24 * f24) + (f23 * f23) + (f22 * f22));
                                                    iArr = trimStateSet;
                                                    float pow = (float) (Math.pow(sqrt, 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f18 = pow;
                                                        c0198a2 = m493a2;
                                                        f15 = abs;
                                                    }
                                                } else {
                                                    f7 = f20;
                                                    f4 = min;
                                                    iArr = trimStateSet;
                                                }
                                                f6 = 0.0f;
                                                if (f15 == 0.0f && f18 == 0.0f) {
                                                    break;
                                                }
                                                if (cbrt < f8) {
                                                    f16 = f7;
                                                } else {
                                                    f17 = f7;
                                                }
                                                f10 = 100.0f;
                                                depth2 = i3;
                                                min = f4;
                                                int[] iArr6 = iArr;
                                                f9 = 0.0f;
                                                trimStateSet = iArr6;
                                            }
                                            C0198a c0198a3 = c0198a2;
                                            if (!z5) {
                                                if (c0198a3 == null) {
                                                    f11 = f14;
                                                } else {
                                                    c0198a = c0198a3;
                                                    f13 = f14;
                                                }
                                                f14 = ((f11 - f13) / 2.0f) + f13;
                                                f10 = f5;
                                                depth2 = i3;
                                                min = f4;
                                            } else {
                                                if (c0198a3 != null) {
                                                    m498d = c0198a3.m495c(c0215r);
                                                    break;
                                                }
                                                f14 = ((f11 - f13) / 2.0f) + f13;
                                                f10 = f5;
                                                depth2 = i3;
                                                min = f4;
                                                z5 = false;
                                            }
                                            int[] iArr7 = iArr;
                                            f9 = f6;
                                            trimStateSet = iArr7;
                                        } else {
                                            iArr = trimStateSet;
                                            i3 = depth2;
                                            z3 = true;
                                            m498d = c0198a == null ? AbstractC0199b.m498d(f8) : c0198a.m495c(c0215r);
                                        }
                                    }
                                }
                                color = m498d;
                            }
                            color = (16777215 & color) | (m968i << 24);
                        } else {
                            iArr = trimStateSet;
                            i3 = depth2;
                            z3 = true;
                        }
                        i4 = i6 + 1;
                        if (i4 > iArr3.length) {
                            int[] iArr8 = new int[i6 <= 4 ? 8 : i6 * 2];
                            System.arraycopy(iArr3, 0, iArr8, 0, i6);
                            iArr3 = iArr8;
                        }
                        iArr3[i6] = color;
                        if (i4 > iArr2.length) {
                            ?? r12 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                            System.arraycopy(iArr2, 0, r12, 0, i6);
                            iArr2 = r12;
                        }
                        iArr2[i6] = iArr;
                        iArr2 = iArr2;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i6 = i4;
                        z4 = z3;
                        depth2 = i3;
                        i5 = 0;
                        r02 = resources;
                    }
                }
                color = obtainAttributes.getColor(i5, -65281);
                if (!obtainAttributes.hasValue(z4)) {
                }
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                int i82 = i5;
                while (i < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i82);
                float f92 = 0.0f;
                float f102 = 100.0f;
                if (f8 < 0.0f) {
                }
                if (f3 == 1.0f) {
                }
                int m968i2 = AbstractC0415l.m968i((int) ((Color.alpha(color) * f3) + 0.5f), 0, 255);
                if (z2) {
                }
                color = (16777215 & color) | (m968i2 << 24);
                i4 = i6 + 1;
                if (i4 > iArr3.length) {
                }
                iArr3[i6] = color;
                if (i4 > iArr2.length) {
                }
                iArr2[i6] = iArr;
                iArr2 = iArr2;
                attributeSet2 = attributeSet;
                theme2 = theme;
                i6 = i4;
                z4 = z3;
                depth2 = i3;
                i5 = 0;
                r02 = resources;
            } else {
                r02 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                z4 = z4;
                depth2 = depth2;
                i5 = 0;
            }
        }
        int[] iArr9 = new int[i6];
        int[][] iArr10 = new int[i6][];
        System.arraycopy(iArr3, 0, iArr9, 0, i6);
        System.arraycopy(iArr2, 0, iArr10, 0, i6);
        return new ColorStateList(iArr10, iArr9);
    }
}
