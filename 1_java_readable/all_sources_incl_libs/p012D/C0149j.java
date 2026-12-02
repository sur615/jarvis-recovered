package p012D;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: D.j */
/* loaded from: classes.dex */
public final class C0149j {

    /* renamed from: a */
    public final Bundle f618a;

    /* renamed from: b */
    public IconCompat f619b;

    /* renamed from: c */
    public final boolean f620c;

    /* renamed from: d */
    public final boolean f621d;

    /* renamed from: e */
    public final CharSequence f622e;

    /* renamed from: f */
    public final PendingIntent f623f;

    public C0149j(PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.f621d = true;
        this.f619b = null;
        this.f622e = AbstractC0145f.m310d("Stop");
        this.f623f = pendingIntent;
        this.f618a = bundle;
        this.f620c = true;
        this.f621d = true;
    }
}
