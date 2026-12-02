package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* renamed from: z.l */
/* loaded from: classes.dex */
public final class C2388l {

    /* renamed from: a */
    public int f8027a;

    /* renamed from: b */
    public int f8028b;

    /* renamed from: c */
    public float f8029c;

    /* renamed from: d */
    public float f8030d;

    /* renamed from: a */
    public final void m4955a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2394r.f8058g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.f8029c = obtainStyledAttributes.getFloat(index, this.f8029c);
            } else if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f8027a);
                this.f8027a = i3;
                this.f8027a = C2390n.f8045d[i3];
            } else if (index == 4) {
                this.f8028b = obtainStyledAttributes.getInt(index, this.f8028b);
            } else if (index == 3) {
                this.f8030d = obtainStyledAttributes.getFloat(index, this.f8030d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
