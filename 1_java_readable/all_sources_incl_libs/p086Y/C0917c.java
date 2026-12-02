package p086Y;

import android.graphics.Rect;
import java.util.Comparator;
import p059Q.C0619i;
import p075U0.C0752e;

/* renamed from: Y.c */
/* loaded from: classes.dex */
public final class C0917c implements Comparator {

    /* renamed from: a */
    public final Rect f3084a = new Rect();

    /* renamed from: b */
    public final Rect f3085b = new Rect();

    /* renamed from: c */
    public final boolean f3086c;

    /* renamed from: d */
    public final C0752e f3087d;

    public C0917c(boolean z2, C0752e c0752e) {
        this.f3086c = z2;
        this.f3087d = c0752e;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f3087d.getClass();
        Rect rect = this.f3084a;
        ((C0619i) obj).m1430f(rect);
        Rect rect2 = this.f3085b;
        ((C0619i) obj2).m1430f(rect2);
        int i = rect.top;
        int i3 = rect2.top;
        if (i < i3) {
            return -1;
        }
        if (i > i3) {
            return 1;
        }
        int i4 = rect.left;
        int i5 = rect2.left;
        boolean z2 = this.f3086c;
        if (i4 < i5) {
            return z2 ? 1 : -1;
        }
        if (i4 > i5) {
            return z2 ? -1 : 1;
        }
        int i6 = rect.bottom;
        int i7 = rect2.bottom;
        if (i6 < i7) {
            return -1;
        }
        if (i6 > i7) {
            return 1;
        }
        int i8 = rect.right;
        int i9 = rect2.right;
        if (i8 < i9) {
            return z2 ? 1 : -1;
        }
        if (i8 > i9) {
            return z2 ? -1 : 1;
        }
        return 0;
    }
}
