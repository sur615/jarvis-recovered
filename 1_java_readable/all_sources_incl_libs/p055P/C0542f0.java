package p055P;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p002A1.AbstractC0004a;
import p024G.C0228c;

/* renamed from: P.f0 */
/* loaded from: classes.dex */
public final class C0542f0 extends WindowInsetsAnimation$Callback {

    /* renamed from: a */
    public final C0537d f1955a;

    /* renamed from: b */
    public List f1956b;

    /* renamed from: c */
    public ArrayList f1957c;

    /* renamed from: d */
    public final HashMap f1958d;

    public C0542f0(C0537d c0537d) {
        super(0);
        this.f1958d = new HashMap();
        this.f1955a = c0537d;
    }

    /* renamed from: a */
    public final C0548i0 m1259a(WindowInsetsAnimation windowInsetsAnimation) {
        C0548i0 c0548i0 = (C0548i0) this.f1958d.get(windowInsetsAnimation);
        if (c0548i0 == null) {
            c0548i0 = new C0548i0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c0548i0.f1973a = new C0544g0(windowInsetsAnimation);
            }
            this.f1958d.put(windowInsetsAnimation, c0548i0);
        }
        return c0548i0;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        C0537d c0537d = this.f1955a;
        m1259a(windowInsetsAnimation);
        ((View) c0537d.f1947f).setTranslationY(0.0f);
        this.f1958d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        C0537d c0537d = this.f1955a;
        m1259a(windowInsetsAnimation);
        View view = (View) c0537d.f1947f;
        int[] iArr = (int[]) c0537d.f1948g;
        view.getLocationOnScreen(iArr);
        c0537d.f1945d = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f1957c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f1957c = arrayList2;
            this.f1956b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation m22m = AbstractC0004a.m22m(list.get(size));
            C0548i0 m1259a = m1259a(m22m);
            fraction = m22m.getFraction();
            m1259a.f1973a.mo1263d(fraction);
            this.f1957c.add(m1259a);
        }
        C0537d c0537d = this.f1955a;
        C0574v0 m1338g = C0574v0.m1338g(null, windowInsets);
        c0537d.m1252a(m1338g, this.f1956b);
        return m1338g.m1343f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        C0537d c0537d = this.f1955a;
        m1259a(windowInsetsAnimation);
        lowerBound = bounds.getLowerBound();
        C0228c m549c = C0228c.m549c(lowerBound);
        upperBound = bounds.getUpperBound();
        C0228c m549c2 = C0228c.m549c(upperBound);
        View view = (View) c0537d.f1947f;
        int[] iArr = (int[]) c0537d.f1948g;
        view.getLocationOnScreen(iArr);
        int i = c0537d.f1945d - iArr[1];
        c0537d.f1946e = i;
        view.setTranslationY(i);
        AbstractC0004a.m25p();
        return AbstractC0004a.m20k(m549c.m550d(), m549c2.m550d());
    }
}
