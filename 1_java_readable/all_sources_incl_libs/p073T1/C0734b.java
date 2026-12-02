package p073T1;

import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import p004B.C0040j;
import p011C2.C0133t;
import p011C2.C0136w;
import p027G2.C0258j;
import p034I1.C0338g;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: T1.b */
/* loaded from: classes.dex */
public final class C0734b extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ String f2431b;

    /* renamed from: c */
    public final /* synthetic */ ApiConnectionActivity f2432c;

    /* renamed from: d */
    public final /* synthetic */ long f2433d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0734b(String str, ApiConnectionActivity apiConnectionActivity, long j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2431b = str;
        this.f2432c = apiConnectionActivity;
        this.f2433d = j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0734b(this.f2431b, this.f2432c, this.f2433d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0734b) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        try {
            String concat = "https://generativelanguage.googleapis.com/v1beta/models?key=".concat(this.f2431b);
            C0040j c0040j = new C0040j(3);
            c0040j.m136J(concat);
            C0338g m139c = c0040j.m139c();
            C0133t c0133t = this.f2432c.f4760D;
            c0133t.getClass();
            C0136w m637e = new C0258j(c0133t, m139c, false).m637e();
            try {
                C0908d c0908d = m637e.m298b() ? new C0908d(Boolean.TRUE, new Long(System.currentTimeMillis() - this.f2433d)) : new C0908d(Boolean.FALSE, new Integer(m637e.f574e));
                AbstractC0730a.m1584l(m637e, null);
                return c0908d;
            } finally {
            }
        } catch (Exception unused) {
            return new C0908d(Boolean.FALSE, new Integer(-1));
        }
    }
}
