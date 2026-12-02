package p061Q1;

import androidx.lifecycle.InterfaceC1036f0;
import com.jarvis.assistant.p104ui.home.MainActivity;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1517a;

/* renamed from: Q1.J */
/* loaded from: classes.dex */
public final class C0639J extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f2175b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2176c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0639J(MainActivity mainActivity, int i) {
        super(0);
        this.f2175b = i;
        this.f2176c = mainActivity;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f2175b) {
            case 0:
                return (InterfaceC1036f0) this.f2176c.f3887s.getValue();
            case 1:
                return this.f2176c.mo2234d();
            default:
                return this.f2176c.mo2235a();
        }
    }
}
