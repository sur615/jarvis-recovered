package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p138m.InterfaceC1651A;
import p138m.MenuC1668m;

/* loaded from: classes.dex */
public class NavigationMenuView extends RecyclerView implements InterfaceC1651A {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(1));
    }

    @Override // p138m.InterfaceC1651A
    /* renamed from: a */
    public final void mo2097a(MenuC1668m menuC1668m) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
