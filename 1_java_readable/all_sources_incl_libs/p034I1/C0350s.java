package p034I1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p122h1.C1465o;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: I1.s */
/* loaded from: classes.dex */
public final class C0350s extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1217b;

    /* renamed from: c */
    public final /* synthetic */ C1465o f1218c;

    /* renamed from: d */
    public final /* synthetic */ String f1219d;

    /* renamed from: e */
    public final /* synthetic */ String f1220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0350s(C1465o c1465o, String str, String str2, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1218c = c1465o;
        this.f1219d = str;
        this.f1220e = str2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0350s(this.f1218c, this.f1219d, this.f1220e, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0350s) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0078 A[RETURN] */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0351t c0351t;
        String concat;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1217b;
        String str = this.f1219d;
        C1465o c1465o = this.f1218c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0351t c0351t2 = (C0351t) c1465o.f5393a;
            String concat2 = "User played and likes the song ".concat(str);
            String concat3 = "song_".concat(str);
            this.f1217b = 1;
            if (c0351t2.m720c(concat2, "Preferences", concat3, str, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0730a.m1569P(obj);
                    return C0914j.f3069a;
                }
                AbstractC0730a.m1569P(obj);
                c0351t = (C0351t) c1465o.f5393a;
                concat = "User's favorite song is ".concat(str);
                this.f1217b = 3;
                if (c0351t.m720c(concat, "Preferences", "favorite_song", str, this) == enumC1187a) {
                    return enumC1187a;
                }
                return C0914j.f3069a;
            }
            AbstractC0730a.m1569P(obj);
        }
        if (this.f1220e.equalsIgnoreCase(str)) {
            C0351t c0351t3 = (C0351t) c1465o.f5393a;
            this.f1217b = 2;
            if (c0351t3.m718a("favorite_song", this) == enumC1187a) {
                return enumC1187a;
            }
            c0351t = (C0351t) c1465o.f5393a;
            concat = "User's favorite song is ".concat(str);
            this.f1217b = 3;
            if (c0351t.m720c(concat, "Preferences", "favorite_song", str, this) == enumC1187a) {
            }
        }
        return C0914j.f3069a;
    }
}
