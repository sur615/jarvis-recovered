package p082W1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: W1.n */
/* loaded from: classes.dex */
public final class C0862n extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public JarvisAccessibilityService f2828b;

    /* renamed from: c */
    public boolean f2829c;

    /* renamed from: d */
    public int f2830d;

    /* renamed from: e */
    public final /* synthetic */ C0848A f2831e;

    /* renamed from: f */
    public final /* synthetic */ String f2832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0862n(C0848A c0848a, InterfaceC1170d interfaceC1170d, String str) {
        super(2, interfaceC1170d);
        this.f2831e = c0848a;
        this.f2832f = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0862n(this.f2831e, interfaceC1170d, this.f2832f);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0862n) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0097  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JarvisAccessibilityService jarvisAccessibilityService;
        JarvisAccessibilityService jarvisAccessibilityService2;
        boolean z2;
        C0848A c0848a;
        boolean z3;
        JarvisAccessibilityService jarvisAccessibilityService3;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2830d;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0848A c0848a2 = this.f2831e;
            c0848a2.f2737c = 0;
            c0848a2.f2738d = GeminiConstants.RELEASE_API_KEY;
            c0848a2.f2739e = 0;
            C0752e c0752e = JarvisAccessibilityService.f4595v;
            JarvisAccessibilityService jarvisAccessibilityService4 = JarvisAccessibilityService.f4598y;
            if (jarvisAccessibilityService4 == null) {
                return new C0853e(false, "Accessibility Service not running.", null, false, null, 28);
            }
            C0848A c0848a3 = this.f2831e;
            String concat = "navigation:".concat(this.f2832f);
            C0860l c0860l = new C0860l(jarvisAccessibilityService4, this.f2832f, 1);
            this.f2828b = jarvisAccessibilityService4;
            this.f2830d = 1;
            Object m1751n = C0848A.m1751n(c0848a3, concat, c0860l, this);
            if (m1751n == enumC1187a) {
                return enumC1187a;
            }
            jarvisAccessibilityService = jarvisAccessibilityService4;
            obj = m1751n;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z4 = this.f2829c;
                    jarvisAccessibilityService3 = this.f2828b;
                    AbstractC0730a.m1569P(obj);
                    z3 = z4;
                    return new C0853e(z3, AbstractC0087a.m241n("Pressed system key '", this.f2832f, "'."), C0848A.m1738a(this.f2831e, jarvisAccessibilityService3), false, null, 24);
                }
                z2 = this.f2829c;
                jarvisAccessibilityService2 = this.f2828b;
                AbstractC0730a.m1569P(obj);
                c0848a = this.f2831e;
                this.f2828b = jarvisAccessibilityService2;
                this.f2829c = z2;
                this.f2830d = 3;
                if (C0848A.m1739b(c0848a, this) != enumC1187a) {
                    return enumC1187a;
                }
                z3 = z2;
                jarvisAccessibilityService3 = jarvisAccessibilityService2;
                return new C0853e(z3, AbstractC0087a.m241n("Pressed system key '", this.f2832f, "'."), C0848A.m1738a(this.f2831e, jarvisAccessibilityService3), false, null, 24);
            }
            jarvisAccessibilityService = this.f2828b;
            AbstractC0730a.m1569P(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        this.f2828b = jarvisAccessibilityService;
        this.f2829c = booleanValue;
        this.f2830d = 2;
        if (AbstractC2168v.m4504g(400L, this) == enumC1187a) {
            return enumC1187a;
        }
        jarvisAccessibilityService2 = jarvisAccessibilityService;
        z2 = booleanValue;
        c0848a = this.f2831e;
        this.f2828b = jarvisAccessibilityService2;
        this.f2829c = z2;
        this.f2830d = 3;
        if (C0848A.m1739b(c0848a, this) != enumC1187a) {
        }
    }
}
