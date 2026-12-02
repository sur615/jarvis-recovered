package p189z1;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import org.vosk.Model;
import org.vosk.SpeakerModel;
import p055P.C0526V;
import p070S2.AbstractC0730a;
import p135l0.C1606d;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p178w2.AbstractC2265r;
import p178w2.C2269v;

/* renamed from: z1.j */
/* loaded from: classes.dex */
public abstract class AbstractC2407j {

    /* renamed from: a */
    public static final C2269v f8134a;

    /* renamed from: b */
    public static final C1606d f8135b;

    /* renamed from: c */
    public static final C2269v f8136c;

    /* renamed from: d */
    public static volatile Model f8137d;

    /* renamed from: e */
    public static volatile SpeakerModel f8138e;

    /* renamed from: f */
    public static final AtomicBoolean f8139f;

    static {
        Boolean bool = Boolean.FALSE;
        C2269v m4744b = AbstractC2265r.m4744b(bool);
        f8134a = m4744b;
        f8135b = new C1606d(11, m4744b);
        f8136c = AbstractC2265r.m4744b(bool);
        f8139f = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public static void m4971a(AssetManager assetManager, String str, File file) {
        String[] list = assetManager.list(str);
        if (list != null && list.length != 0) {
            file.mkdirs();
            C0526V m3515c = AbstractC1561w.m3515c(list);
            while (m3515c.hasNext()) {
                String str2 = (String) m3515c.next();
                String m4318b = str.length() == 0 ? str2 : AbstractC2059a.m4318b(str, "/", str2);
                File file2 = new File(file, str2);
                AbstractC1547i.m3502b(m4318b);
                m4971a(assetManager, m4318b, file2);
            }
            return;
        }
        try {
            InputStream open = assetManager.open(str);
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    AbstractC1547i.m3502b(open);
                    byte[] bArr = new byte[8192];
                    for (int read = open.read(bArr); read >= 0; read = open.read(bArr)) {
                        fileOutputStream.write(bArr, 0, read);
                    }
                    AbstractC0730a.m1584l(fileOutputStream, null);
                    AbstractC0730a.m1584l(open, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.w("VoskModelManager", "Could not copy asset " + str + ": " + e.getMessage());
        }
    }

    /* renamed from: b */
    public static void m4972b(Context context, InterfaceC2164t interfaceC2164t) {
        AbstractC1547i.m3505e("scope", interfaceC2164t);
        if ((f8137d == null || f8138e == null) && f8139f.compareAndSet(false, true)) {
            AbstractC2168v.m4514q(interfaceC2164t, AbstractC2103C.f7001b, null, new C2406i(context, null), 2);
        }
    }
}
