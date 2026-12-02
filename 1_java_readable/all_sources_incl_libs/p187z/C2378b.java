package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import com.sun.jna.Platform;
import java.util.HashMap;
import p168u.AbstractC2179e;

/* renamed from: z.b */
/* loaded from: classes.dex */
public final class C2378b {

    /* renamed from: a */
    public boolean f7835a = false;

    /* renamed from: b */
    public int f7836b;

    /* renamed from: c */
    public int f7837c;

    /* renamed from: d */
    public float f7838d;

    /* renamed from: e */
    public String f7839e;

    /* renamed from: f */
    public boolean f7840f;

    /* renamed from: g */
    public int f7841g;

    public C2378b(C2378b c2378b, Object obj) {
        c2378b.getClass();
        this.f7836b = c2378b.f7836b;
        m4936b(obj);
    }

    /* renamed from: a */
    public static void m4935a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC2394r.f8055d);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        int i = 0;
        boolean z2 = false;
        Object obj = null;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            int i4 = 1;
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z2 = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i5 = 3;
                if (index == 3) {
                    obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else {
                    i5 = 4;
                    if (index == 2) {
                        obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            obj = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i5 = 5;
                            if (index == 5) {
                                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else {
                                if (index == 6) {
                                    obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    obj = obtainStyledAttributes.getString(index);
                                } else {
                                    i4 = 8;
                                    if (index == 8) {
                                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = obtainStyledAttributes.getInt(index, -1);
                                        }
                                        obj = Integer.valueOf(resourceId);
                                    }
                                }
                                i = i4;
                            }
                        }
                        i = 7;
                    }
                }
                i = i5;
            }
        }
        if (str != null && obj != null) {
            C2378b c2378b = new C2378b();
            c2378b.f7836b = i;
            c2378b.f7835a = z2;
            c2378b.m4936b(obj);
            hashMap.put(str, c2378b);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m4936b(Object obj) {
        switch (AbstractC2179e.m4564a(this.f7836b)) {
            case 0:
            case Platform.AIX /* 7 */:
                this.f7837c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f7838d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f7841g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f7839e = (String) obj;
                break;
            case 5:
                this.f7840f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f7838d = ((Float) obj).floatValue();
                break;
        }
    }
}
