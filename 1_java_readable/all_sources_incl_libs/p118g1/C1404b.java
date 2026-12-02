package p118g1;

import android.content.Context;
import android.preference.PreferenceManager;
import p094a1.C0987f;

/* renamed from: g1.b */
/* loaded from: classes.dex */
public final class C1404b {

    /* renamed from: b */
    public static final Object f5138b = new Object();

    /* renamed from: a */
    public final C0987f f5139a;

    public C1404b(C1403a c1403a) {
        Context context = c1403a.f5131a;
        String str = c1403a.f5132b;
        String str2 = c1403a.f5133c;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            applicationContext.getSharedPreferences(str2, 0).edit();
        }
        this.f5139a = c1403a.f5137g;
    }
}
