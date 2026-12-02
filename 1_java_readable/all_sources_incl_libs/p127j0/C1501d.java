package p127j0;

import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.Serializable;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import kotlin.jvm.internal.AbstractC1547i;
import p019E2.C0197c;
import p138m.InterfaceC1679x;
import p138m.MenuC1668m;
import p146o0.C1901e;
import p146o0.InterfaceC1902f;
import p146o0.InterfaceC1903g;
import p150p0.C1929i;
import p157r.AbstractC1970a;
import p157r.AbstractC1972c;
import p157r.C1971b;
import p159r1.C1987m;
import p159r1.InterfaceC1988n;

/* renamed from: j0.d */
/* loaded from: classes.dex */
public final class C1501d implements InterfaceC1502e, InterfaceC1679x, InterfaceC1902f, InterfaceC1988n {

    /* renamed from: c */
    public static C1501d f5495c;

    /* renamed from: b */
    public final /* synthetic */ int f5496b;

    public /* synthetic */ C1501d(int i) {
        this.f5496b = i;
    }

    /* renamed from: d */
    public static Path m3468d(float f3, float f4, float f5, float f6) {
        Path path = new Path();
        path.moveTo(f3, f4);
        path.lineTo(f5, f6);
        return path;
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: a */
    public void mo3396a(MenuC1668m menuC1668m, boolean z2) {
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: b */
    public boolean mo3397b(MenuC1668m menuC1668m) {
        return false;
    }

    /* renamed from: c */
    public Object m3469c(String str, Provider provider) {
        switch (this.f5496b) {
            case 4:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 5:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            case 6:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            case Platform.AIX /* 7 */:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            case Platform.ANDROID /* 8 */:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            case Platform.GNU /* 9 */:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // p146o0.InterfaceC1902f
    public InterfaceC1903g create(C1901e c1901e) {
        AbstractC1547i.m3505e("configuration", c1901e);
        return new C1929i(c1901e.f6528a, c1901e.f6529b, c1901e.f6530c);
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: e */
    public void mo90e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case Platform.AIX /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case Platform.ANDROID /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case Platform.GNU /* 9 */:
            default:
                str = GeminiConstants.RELEASE_API_KEY;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case Platform.NETBSD /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    /* renamed from: f */
    public void m3470f(C0197c c0197c, float f3) {
        C1971b c1971b = (C1971b) ((Drawable) c0197c.f709c);
        AbstractC1970a abstractC1970a = (AbstractC1970a) c0197c.f710d;
        boolean useCompatPadding = abstractC1970a.getUseCompatPadding();
        boolean preventCornerOverlap = abstractC1970a.getPreventCornerOverlap();
        if (f3 != c1971b.f6639e || c1971b.f6640f != useCompatPadding || c1971b.f6641g != preventCornerOverlap) {
            c1971b.f6639e = f3;
            c1971b.f6640f = useCompatPadding;
            c1971b.f6641g = preventCornerOverlap;
            c1971b.m4200b(null);
            c1971b.invalidateSelf();
        }
        if (!abstractC1970a.getUseCompatPadding()) {
            c0197c.m470O(0, 0, 0, 0);
            return;
        }
        C1971b c1971b2 = (C1971b) ((Drawable) c0197c.f709c);
        float f4 = c1971b2.f6639e;
        float f5 = c1971b2.f6635a;
        int ceil = (int) Math.ceil(AbstractC1972c.m4201a(f4, f5, abstractC1970a.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(AbstractC1972c.m4202b(f4, f5, abstractC1970a.getPreventCornerOverlap()));
        c0197c.m470O(ceil, ceil2, ceil, ceil2);
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: h */
    public void mo93h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p159r1.InterfaceC1988n
    /* renamed from: i */
    public Object mo1972i() {
        switch (this.f5496b) {
            case 13:
                return new TreeSet();
            case 14:
                return new LinkedHashSet();
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                return new ArrayDeque();
            case DLLCallback.DLL_FPTRS /* 16 */:
                return new ArrayList();
            case 17:
                return new ConcurrentSkipListMap();
            case 18:
                return new ConcurrentHashMap();
            case 19:
                return new TreeMap();
            case 20:
                return new LinkedHashMap();
            default:
                return new C1987m(true);
        }
    }
}
