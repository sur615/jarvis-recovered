package p082W1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.io.Serializable;
import kotlin.jvm.internal.C1556r;
import p133k2.InterfaceC1517a;

/* renamed from: W1.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C0857i implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f2796b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f2797c;

    /* renamed from: d */
    public final /* synthetic */ Serializable f2798d;

    /* renamed from: e */
    public final /* synthetic */ Serializable f2799e;

    public /* synthetic */ C0857i(JarvisAccessibilityService jarvisAccessibilityService, Serializable serializable, Serializable serializable2, int i) {
        this.f2796b = i;
        this.f2797c = jarvisAccessibilityService;
        this.f2798d = serializable;
        this.f2799e = serializable2;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f2796b) {
            case 0:
                return Boolean.valueOf(this.f2797c.m3056h(((C1556r) this.f2798d).f5534b, ((C1556r) this.f2799e).f5534b));
            default:
                return Boolean.valueOf(this.f2797c.m3040N((String) this.f2798d, (String) this.f2799e));
        }
    }
}
