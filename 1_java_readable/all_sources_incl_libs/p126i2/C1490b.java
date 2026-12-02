package p126i2;

import java.io.File;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: i2.b */
/* loaded from: classes.dex */
public final class C1490b extends AbstractC1489a {

    /* renamed from: b */
    public boolean f5456b;

    /* renamed from: c */
    public File[] f5457c;

    /* renamed from: d */
    public int f5458d;

    /* renamed from: e */
    public boolean f5459e;

    /* renamed from: f */
    public final /* synthetic */ C1493e f5460f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1490b(C1493e c1493e, File file) {
        super(file);
        this.f5460f = c1493e;
    }

    @Override // p126i2.AbstractC1494f
    /* renamed from: a */
    public final File mo3461a() {
        boolean z2 = this.f5459e;
        File file = this.f5471a;
        C1493e c1493e = this.f5460f;
        if (!z2 && this.f5457c == null) {
            ((C1495g) c1493e.f5470f).getClass();
            File[] listFiles = file.listFiles();
            this.f5457c = listFiles;
            if (listFiles == null) {
                ((C1495g) c1493e.f5470f).getClass();
                this.f5459e = true;
            }
        }
        File[] fileArr = this.f5457c;
        if (fileArr != null && this.f5458d < fileArr.length) {
            AbstractC1547i.m3502b(fileArr);
            int i = this.f5458d;
            this.f5458d = i + 1;
            return fileArr[i];
        }
        if (this.f5456b) {
            ((C1495g) c1493e.f5470f).getClass();
            return null;
        }
        this.f5456b = true;
        return file;
    }
}
