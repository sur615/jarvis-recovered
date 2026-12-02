package p059Q;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: Q.a */
/* loaded from: classes.dex */
public final class C0611a extends ClickableSpan {

    /* renamed from: a */
    public final int f2131a;

    /* renamed from: b */
    public final C0619i f2132b;

    /* renamed from: c */
    public final int f2133c;

    public C0611a(int i, C0619i c0619i, int i3) {
        this.f2131a = i;
        this.f2132b = c0619i;
        this.f2133c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f2131a);
        this.f2132b.f2147a.performAction(this.f2133c, bundle);
    }
}
