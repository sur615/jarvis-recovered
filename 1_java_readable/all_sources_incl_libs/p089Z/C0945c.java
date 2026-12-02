package p089Z;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import p075U0.C0752e;

/* renamed from: Z.c */
/* loaded from: classes.dex */
public final class C0945c extends C0752e {
    @Override // p075U0.C0752e
    /* renamed from: t */
    public final Signature[] mo1633t(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
