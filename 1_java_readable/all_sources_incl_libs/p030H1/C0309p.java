package p030H1;

import android.util.Log;
import com.jarvis.assistant.background.JarvisConversationService;
import kotlin.jvm.internal.AbstractC1547i;
import p038J1.C0373b;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p189z1.C2404g;
import p189z1.C2405h;

/* renamed from: H1.p */
/* loaded from: classes.dex */
public final class C0309p extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ byte[] f1088b;

    /* renamed from: c */
    public final /* synthetic */ C0373b f1089c;

    /* renamed from: d */
    public final /* synthetic */ JarvisConversationService f1090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0309p(byte[] bArr, C0373b c0373b, JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1088b = bArr;
        this.f1089c = c0373b;
        this.f1090d = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0309p(this.f1088b, this.f1089c, this.f1090d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0309p c0309p = (C0309p) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0309p.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        C2404g c2404g = C2404g.f8127a;
        byte[] bArr = this.f1088b;
        AbstractC1547i.m3502b(bArr);
        C2405h m4970c = c2404g.m4970c(bArr, this.f1089c);
        if (!m4970c.f8128a) {
            float f3 = m4970c.f8129b;
            float f4 = m4970c.f8131d;
            if (f3 >= 1.35f * f4) {
                if (m4970c.f8132e) {
                    Log.w("JarvisService", "EARLY voice verification FAILED: Non-owner detected (dist=" + f3 + ", thr=" + f4 + ")");
                }
                return C0914j.f3069a;
            }
        }
        this.f1090d.f4713x = System.currentTimeMillis();
        this.f1090d.f4711w = true;
        Log.i("JarvisService", "EARLY voice verification PASSED: Owner confirmed during speech (dist=" + m4970c.f8129b + ", sim=" + m4970c.f8130c + "%)");
        this.f1090d.m3118d0(true);
        return C0914j.f3069a;
    }
}
