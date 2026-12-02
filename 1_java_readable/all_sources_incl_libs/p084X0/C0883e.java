package p084X0;

import com.google.android.material.internal.CheckableImageButton;
import p040K2.AbstractC0407d;

/* renamed from: X0.e */
/* loaded from: classes.dex */
public final class C0883e extends AbstractC0893o {

    /* renamed from: e */
    public final /* synthetic */ int f2942e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0883e(C0892n c0892n, int i) {
        super(c0892n);
        this.f2942e = i;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: r */
    public void mo1792r() {
        switch (this.f2942e) {
            case 0:
                C0892n c0892n = this.f2992b;
                c0892n.f2983p = null;
                CheckableImageButton checkableImageButton = c0892n.f2975h;
                checkableImageButton.setOnLongClickListener(null);
                AbstractC0407d.m882m0(checkableImageButton, null);
                break;
        }
    }
}
