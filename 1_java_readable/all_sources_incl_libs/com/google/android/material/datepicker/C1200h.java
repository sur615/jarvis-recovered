package com.google.android.material.datepicker;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p135l0.AbstractC1592S;

/* renamed from: com.google.android.material.datepicker.h */
/* loaded from: classes.dex */
public final class C1200h extends AbstractC1592S {

    /* renamed from: a */
    public final /* synthetic */ C1202j f4198a;

    public C1200h(C1202j c1202j) {
        this.f4198a = c1202j;
        AbstractC1213u.m2625c(null);
        AbstractC1213u.m2625c(null);
    }

    @Override // p135l0.AbstractC1592S
    /* renamed from: a */
    public final void mo2602a(RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof C1215w) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            this.f4198a.getClass();
            throw null;
        }
    }
}
