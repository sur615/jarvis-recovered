package p017E0;

import android.content.ClipData;
import android.location.LocationRequest;
import android.os.VibratorManager;
import android.view.ContentInfo;

/* renamed from: E0.a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0174a {
    /* renamed from: e */
    public static /* bridge */ /* synthetic */ LocationRequest m402e(Object obj) {
        return (LocationRequest) obj;
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ VibratorManager m404g(Object obj) {
        return (VibratorManager) obj;
    }

    /* renamed from: h */
    public static /* synthetic */ ContentInfo.Builder m405h(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    /* renamed from: j */
    public static /* bridge */ /* synthetic */ ContentInfo m407j(Object obj) {
        return (ContentInfo) obj;
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m415r(Object obj) {
        return obj instanceof VibratorManager;
    }
}
