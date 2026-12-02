package p095a2;

import java.util.Comparator;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: a2.b */
/* loaded from: classes.dex */
public final class C0999b implements Comparator {

    /* renamed from: b */
    public static final C0999b f3260b = new C0999b(0);

    /* renamed from: c */
    public static final C0999b f3261c = new C0999b(1);

    /* renamed from: a */
    public final /* synthetic */ int f3262a;

    public /* synthetic */ C0999b(int i) {
        this.f3262a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3262a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                AbstractC1547i.m3505e("a", comparable);
                AbstractC1547i.m3505e("b", comparable2);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                AbstractC1547i.m3505e("a", comparable3);
                AbstractC1547i.m3505e("b", comparable4);
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f3262a) {
            case 0:
                return f3261c;
            default:
                return f3260b;
        }
    }
}
