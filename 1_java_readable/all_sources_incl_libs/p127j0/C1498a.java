package p127j0;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import p096b.RunnableC1117l;

/* renamed from: j0.a */
/* loaded from: classes.dex */
public final class C1498a {

    /* renamed from: a */
    public final Executor f5477a;

    /* renamed from: b */
    public final InterfaceC1502e f5478b;

    /* renamed from: c */
    public final byte[] f5479c;

    /* renamed from: d */
    public final File f5480d;

    /* renamed from: e */
    public final String f5481e;

    /* renamed from: f */
    public boolean f5482f = false;

    /* renamed from: g */
    public C1499b[] f5483g;

    /* renamed from: h */
    public byte[] f5484h;

    public C1498a(AssetManager assetManager, Executor executor, InterfaceC1502e interfaceC1502e, String str, File file) {
        this.f5477a = executor;
        this.f5478b = interfaceC1502e;
        this.f5481e = str;
        this.f5480d = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34) {
            switch (i) {
                case 26:
                    bArr = AbstractC1503f.f5503g;
                    break;
                case 27:
                    bArr = AbstractC1503f.f5502f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = AbstractC1503f.f5501e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = AbstractC1503f.f5500d;
                    break;
            }
        }
        this.f5479c = bArr;
    }

    /* renamed from: a */
    public final FileInputStream m3466a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5478b.mo93h();
            }
            return null;
        }
    }

    /* renamed from: b */
    public final void m3467b(int i, Serializable serializable) {
        this.f5477a.execute(new RunnableC1117l(i, 2, this, serializable));
    }
}
