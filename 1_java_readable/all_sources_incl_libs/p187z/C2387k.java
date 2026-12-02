package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.sun.jna.Platform;
import p172v.AbstractC2206a;

/* renamed from: z.k */
/* loaded from: classes.dex */
public final class C2387k {

    /* renamed from: j */
    public static final SparseIntArray f8017j;

    /* renamed from: a */
    public int f8018a;

    /* renamed from: b */
    public int f8019b;

    /* renamed from: c */
    public int f8020c;

    /* renamed from: d */
    public float f8021d;

    /* renamed from: e */
    public float f8022e;

    /* renamed from: f */
    public float f8023f;

    /* renamed from: g */
    public int f8024g;

    /* renamed from: h */
    public String f8025h;

    /* renamed from: i */
    public int f8026i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8017j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* renamed from: a */
    public final void m4954a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2394r.f8057f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (f8017j.get(index)) {
                case 1:
                    this.f8022e = obtainStyledAttributes.getFloat(index, this.f8022e);
                    break;
                case 2:
                    this.f8020c = obtainStyledAttributes.getInt(index, this.f8020c);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        String str = AbstractC2206a.f7250a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f8018a = C2390n.m4959f(obtainStyledAttributes, index, this.f8018a);
                    break;
                case 6:
                    this.f8019b = obtainStyledAttributes.getInteger(index, this.f8019b);
                    break;
                case Platform.AIX /* 7 */:
                    this.f8021d = obtainStyledAttributes.getFloat(index, this.f8021d);
                    break;
                case Platform.ANDROID /* 8 */:
                    this.f8024g = obtainStyledAttributes.getInteger(index, this.f8024g);
                    break;
                case Platform.GNU /* 9 */:
                    this.f8023f = obtainStyledAttributes.getFloat(index, this.f8023f);
                    break;
                case 10:
                    int i3 = obtainStyledAttributes.peekValue(index).type;
                    if (i3 == 1) {
                        this.f8026i = obtainStyledAttributes.getResourceId(index, -1);
                        break;
                    } else if (i3 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f8025h = string;
                        if (string.indexOf("/") > 0) {
                            this.f8026i = obtainStyledAttributes.getResourceId(index, -1);
                            break;
                        } else {
                            break;
                        }
                    } else {
                        obtainStyledAttributes.getInteger(index, this.f8026i);
                        break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
