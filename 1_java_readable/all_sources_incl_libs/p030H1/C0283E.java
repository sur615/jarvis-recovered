package p030H1;

import android.content.ComponentCallbacks;
import com.jarvis.assistant.background.JarvisConversationService;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0058o;
import p020F.RunnableC0211n;
import p053O1.C0501c;
import p057P1.C0596e;
import p085X1.C0908d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p178w2.InterfaceC2252e;

/* renamed from: H1.E */
/* loaded from: classes.dex */
public final class C0283E implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ int f1016b;

    /* renamed from: c */
    public final /* synthetic */ ComponentCallbacks f1017c;

    public /* synthetic */ C0283E(ComponentCallbacks componentCallbacks, int i) {
        this.f1016b = i;
        this.f1017c = componentCallbacks;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        switch (this.f1016b) {
            case 0:
                C0908d c0908d = (C0908d) obj;
                C0058o c0058o = (C0058o) c0908d.f3059b;
                boolean booleanValue = ((Boolean) c0908d.f3060c).booleanValue();
                JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1017c;
                C0501c c0501c = jarvisConversationService.f4671c;
                boolean z2 = false;
                if (c0501c != null && c0501c.m1128g(c0058o, booleanValue)) {
                    z2 = true;
                }
                C0914j c0914j = C0914j.f3069a;
                if (c0058o != null && !z2) {
                    String str = jarvisConversationService.f4675e;
                    String str2 = c0058o.f235a;
                    if (!AbstractC1547i.m3501a(str, str2)) {
                        jarvisConversationService.f4675e = str2;
                        Object mo698a = JarvisConversationService.f4636S0.mo698a("Task progress is shown inside JARVIS Home. Allow Display over other apps if you want the floating task panel over Instagram, Spotify, and Chrome.", interfaceC1170d);
                        if (mo698a == EnumC1187a.f4024b) {
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && ((Boolean) JarvisConversationService.f4623F0.m4750f()).booleanValue()) {
                    JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1017c;
                    if (jarvisConversationService2.f4694n0 == null) {
                        JarvisConversationService.m3069G(jarvisConversationService2);
                    }
                }
                break;
            default:
                List list = (List) obj;
                C0596e c0596e = (C0596e) this.f1017c;
                c0596e.f2055W.f5654d.m3651b(list, new RunnableC0211n(list, 1, c0596e));
                break;
        }
        return C0914j.f3069a;
    }
}
