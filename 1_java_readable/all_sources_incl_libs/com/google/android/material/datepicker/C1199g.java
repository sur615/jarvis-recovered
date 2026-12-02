package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p135l0.C1615h0;

/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
public final class C1199g extends LinearLayoutManager {

    /* renamed from: E */
    public final /* synthetic */ int f4196E;

    /* renamed from: F */
    public final /* synthetic */ C1202j f4197F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1199g(C1202j c1202j, int i, int i3) {
        super(i);
        this.f4197F = c1202j;
        this.f4196E = i3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: C0 */
    public final void mo2289C0(C1615h0 c1615h0, int[] iArr) {
        int i = this.f4196E;
        C1202j c1202j = this.f4197F;
        if (i == 0) {
            iArr[0] = c1202j.f4208c0.getWidth();
            iArr[1] = c1202j.f4208c0.getWidth();
        } else {
            iArr[0] = c1202j.f4208c0.getHeight();
            iArr[1] = c1202j.f4208c0.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: z0 */
    public final void mo2330z0(RecyclerView recyclerView, int i) {
        C1211s c1211s = new C1211s(recyclerView.getContext());
        c1211s.f5637a = i;
        m3575A0(c1211s);
    }
}
