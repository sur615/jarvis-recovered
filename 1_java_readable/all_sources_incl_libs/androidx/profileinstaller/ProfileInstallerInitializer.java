package androidx.profileinstaller;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p020F.RunnableC0211n;
import p127j0.AbstractC1505h;
import p127j0.C1501d;
import p158r0.InterfaceC1974b;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC1974b {
    @Override // p158r0.InterfaceC1974b
    /* renamed from: a */
    public final List mo2191a() {
        return Collections.emptyList();
    }

    @Override // p158r0.InterfaceC1974b
    /* renamed from: b */
    public final Object mo2192b(Context context) {
        AbstractC1505h.m3492a(new RunnableC0211n(this, 8, context.getApplicationContext()));
        return new C1501d(1);
    }
}
