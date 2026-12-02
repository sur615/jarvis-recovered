package p006B1;

import android.graphics.Rect;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import p108d2.AbstractC1379c;

/* renamed from: B1.b */
/* loaded from: classes.dex */
public final class C0045b extends AbstractC1379c {

    /* renamed from: b */
    public JarvisAccessibilityService f128b;

    /* renamed from: c */
    public Rect f129c;

    /* renamed from: d */
    public String f130d;

    /* renamed from: e */
    public int f131e;

    /* renamed from: f */
    public int f132f;

    /* renamed from: g */
    public /* synthetic */ Object f133g;

    /* renamed from: h */
    public final /* synthetic */ C0046c f134h;

    /* renamed from: i */
    public int f135i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045b(C0046c c0046c, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f134h = c0046c;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f133g = obj;
        this.f135i |= Integer.MIN_VALUE;
        return this.f134h.m164a(null, null, null, 0, this);
    }
}
