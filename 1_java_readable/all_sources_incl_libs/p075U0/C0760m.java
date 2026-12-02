package p075U0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import p072T0.C0732a;

/* renamed from: U0.m */
/* loaded from: classes.dex */
public final class C0760m extends AbstractC0766s {

    /* renamed from: c */
    public final /* synthetic */ ArrayList f2528c;

    /* renamed from: d */
    public final /* synthetic */ Matrix f2529d;

    public C0760m(ArrayList arrayList, Matrix matrix) {
        this.f2528c = arrayList;
        this.f2529d = matrix;
    }

    @Override // p075U0.AbstractC0766s
    /* renamed from: a */
    public final void mo1659a(Matrix matrix, C0732a c0732a, int i, Canvas canvas) {
        Iterator it = this.f2528c.iterator();
        while (it.hasNext()) {
            ((AbstractC0766s) it.next()).mo1659a(this.f2529d, c0732a, i, canvas);
        }
    }
}
