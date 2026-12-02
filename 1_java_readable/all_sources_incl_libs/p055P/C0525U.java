package p055P;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;

/* renamed from: P.U */
/* loaded from: classes.dex */
public final class C0525U extends AbstractC1548j implements InterfaceC1528l {

    /* renamed from: b */
    public static final C0525U f1922b = new C0525U(1);

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            return new C0526V(0, viewGroup);
        }
        return null;
    }
}
