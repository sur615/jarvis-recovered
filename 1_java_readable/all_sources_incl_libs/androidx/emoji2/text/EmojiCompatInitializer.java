package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.InterfaceC1055v;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p004B.C0031a;
import p089Z.C0952j;
import p089Z.C0953k;
import p089Z.C0961s;
import p158r0.C1973a;
import p158r0.InterfaceC1974b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC1974b {
    @Override // p158r0.InterfaceC1974b
    /* renamed from: a */
    public final List mo2191a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p158r0.InterfaceC1974b
    /* renamed from: b */
    public final Object mo2192b(Context context) {
        Object obj;
        C0961s c0961s = new C0961s(new C0031a(context));
        c0961s.f3137c = 1;
        if (C0952j.f3141k == null) {
            synchronized (C0952j.f3140j) {
                try {
                    if (C0952j.f3141k == null) {
                        C0952j.f3141k = new C0952j(c0961s);
                    }
                } finally {
                }
            }
        }
        C1973a m4203c = C1973a.m4203c(context);
        m4203c.getClass();
        synchronized (C1973a.f6648e) {
            try {
                obj = m4203c.f6649a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = m4203c.m4205b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        C1057x mo2203e = ((InterfaceC1055v) obj).mo2203e();
        mo2203e.m2241a(new C0953k(this, mo2203e));
        return Boolean.TRUE;
    }
}
