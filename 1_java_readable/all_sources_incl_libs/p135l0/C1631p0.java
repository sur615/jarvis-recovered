package p135l0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* renamed from: l0.p0 */
/* loaded from: classes.dex */
public final class C1631p0 {

    /* renamed from: a */
    public int f5851a;

    /* renamed from: b */
    public int f5852b;

    /* renamed from: c */
    public boolean f5853c;

    /* renamed from: d */
    public boolean f5854d;

    /* renamed from: e */
    public boolean f5855e;

    /* renamed from: f */
    public int[] f5856f;

    /* renamed from: g */
    public final /* synthetic */ StaggeredGridLayoutManager f5857g;

    public C1631p0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f5857g = staggeredGridLayoutManager;
        m3694a();
    }

    /* renamed from: a */
    public final void m3694a() {
        this.f5851a = -1;
        this.f5852b = Integer.MIN_VALUE;
        this.f5853c = false;
        this.f5854d = false;
        this.f5855e = false;
        int[] iArr = this.f5856f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
