package p076U1;

import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import p003A2.C0021e;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p171u2.C2204d;
import p186y2.AbstractC2365o;
import p189z1.C2404g;
import p189z1.C2405h;

/* renamed from: U1.g */
/* loaded from: classes.dex */
public final class C0775g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2567b;

    /* renamed from: c */
    public final /* synthetic */ byte[] f2568c;

    /* renamed from: d */
    public final /* synthetic */ VoiceEnrollmentActivity f2569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0775g(byte[] bArr, VoiceEnrollmentActivity voiceEnrollmentActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2568c = bArr;
        this.f2569d = voiceEnrollmentActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0775g(this.f2568c, this.f2569d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0775g) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2567b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2404g c2404g = C2404g.f8127a;
            byte[] bArr = this.f2568c;
            int i3 = VoiceEnrollmentActivity.f4775M;
            VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2569d;
            C2405h m4970c = c2404g.m4970c(bArr, voiceEnrollmentActivity.m3154v());
            C0021e c0021e = AbstractC2103C.f7000a;
            C2204d c2204d = AbstractC2365o.f7814a;
            C0774f c0774f = new C0774f(voiceEnrollmentActivity, m4970c, null);
            this.f2567b = 1;
            if (AbstractC2168v.m4522y(c2204d, c0774f, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return C0914j.f3069a;
    }
}
