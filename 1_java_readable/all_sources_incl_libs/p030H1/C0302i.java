package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: H1.i */
/* loaded from: classes.dex */
public final class C0302i extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ JarvisConversationService f1063b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0302i(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1063b = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0302i(this.f1063b, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0302i c0302i = (C0302i) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0302i.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        while (true) {
            JarvisConversationService jarvisConversationService = this.f1063b;
            if (jarvisConversationService.f4717z.isEmpty() || (bArr = (byte[]) jarvisConversationService.f4717z.poll()) == null) {
                break;
            }
            C0470c c0470c = jarvisConversationService.f4683i;
            if (c0470c != null) {
                c0470c.m1048e(bArr);
            }
        }
        return C0914j.f3069a;
    }
}
