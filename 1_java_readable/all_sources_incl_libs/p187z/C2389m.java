package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.sun.jna.Platform;

/* renamed from: z.m */
/* loaded from: classes.dex */
public final class C2389m {

    /* renamed from: n */
    public static final SparseIntArray f8031n;

    /* renamed from: a */
    public float f8032a;

    /* renamed from: b */
    public float f8033b;

    /* renamed from: c */
    public float f8034c;

    /* renamed from: d */
    public float f8035d;

    /* renamed from: e */
    public float f8036e;

    /* renamed from: f */
    public float f8037f;

    /* renamed from: g */
    public float f8038g;

    /* renamed from: h */
    public int f8039h;

    /* renamed from: i */
    public float f8040i;

    /* renamed from: j */
    public float f8041j;

    /* renamed from: k */
    public float f8042k;

    /* renamed from: l */
    public boolean f8043l;

    /* renamed from: m */
    public float f8044m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8031n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* renamed from: a */
    public final void m4956a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2394r.f8060i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (f8031n.get(index)) {
                case 1:
                    this.f8032a = obtainStyledAttributes.getFloat(index, this.f8032a);
                    break;
                case 2:
                    this.f8033b = obtainStyledAttributes.getFloat(index, this.f8033b);
                    break;
                case 3:
                    this.f8034c = obtainStyledAttributes.getFloat(index, this.f8034c);
                    break;
                case 4:
                    this.f8035d = obtainStyledAttributes.getFloat(index, this.f8035d);
                    break;
                case 5:
                    this.f8036e = obtainStyledAttributes.getFloat(index, this.f8036e);
                    break;
                case 6:
                    this.f8037f = obtainStyledAttributes.getDimension(index, this.f8037f);
                    break;
                case Platform.AIX /* 7 */:
                    this.f8038g = obtainStyledAttributes.getDimension(index, this.f8038g);
                    break;
                case Platform.ANDROID /* 8 */:
                    this.f8040i = obtainStyledAttributes.getDimension(index, this.f8040i);
                    break;
                case Platform.GNU /* 9 */:
                    this.f8041j = obtainStyledAttributes.getDimension(index, this.f8041j);
                    break;
                case 10:
                    this.f8042k = obtainStyledAttributes.getDimension(index, this.f8042k);
                    break;
                case Platform.NETBSD /* 11 */:
                    this.f8043l = true;
                    this.f8044m = obtainStyledAttributes.getDimension(index, this.f8044m);
                    break;
                case 12:
                    this.f8039h = C2390n.m4959f(obtainStyledAttributes, index, this.f8039h);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
