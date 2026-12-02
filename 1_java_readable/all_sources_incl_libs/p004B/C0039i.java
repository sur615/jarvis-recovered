package p004B;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.WeakHashMap;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p082W1.C0854f;
import p085X1.C0908d;
import p092a.AbstractC0979a;
import p135l0.C1630p;
import p135l0.C1645x;
import p168u.C2180f;

/* renamed from: B.i */
/* loaded from: classes.dex */
public final class C0039i implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f115a;

    public /* synthetic */ C0039i(int i) {
        this.f115a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r3 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        if (r3 != false) goto L19;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i = -1;
        switch (this.f115a) {
            case 0:
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                float m1154m = AbstractC0510E.m1154m((View) obj);
                float m1154m2 = AbstractC0510E.m1154m((View) obj2);
                if (m1154m > m1154m2) {
                    return -1;
                }
                return m1154m < m1154m2 ? 1 : 0;
            case 1:
                return AbstractC0979a.m2051n((Float) ((C0908d) obj2).f3060c, (Float) ((C0908d) obj).f3060c);
            case 2:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 3:
                return AbstractC0979a.m2051n(Integer.valueOf(((C0854f) obj).f2780f.top), Integer.valueOf(((C0854f) obj2).f2780f.top));
            case 4:
                return ((C1630p) obj).f5848a - ((C1630p) obj2).f5848a;
            case 5:
                C1645x c1645x = (C1645x) obj;
                C1645x c1645x2 = (C1645x) obj2;
                RecyclerView recyclerView = c1645x.f5943d;
                if ((recyclerView == null) == (c1645x2.f5943d == null)) {
                    boolean z2 = c1645x.f5940a;
                    if (z2 == c1645x2.f5940a) {
                        i = c1645x2.f5941b - c1645x.f5941b;
                        if (i == 0) {
                            int i3 = c1645x.f5942c - c1645x2.f5942c;
                            if (i3 != 0) {
                                return i3;
                            }
                            return 0;
                        }
                    }
                    return i;
                }
                break;
            case 6:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                return ((C2180f) obj).f7146c - ((C2180f) obj2).f7146c;
        }
    }
}
