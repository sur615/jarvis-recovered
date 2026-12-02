package p126i2;

import java.io.File;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: i2.d */
/* loaded from: classes.dex */
public final class C1492d extends AbstractC1489a {

    /* renamed from: b */
    public boolean f5462b;

    /* renamed from: c */
    public File[] f5463c;

    /* renamed from: d */
    public int f5464d;

    /* renamed from: e */
    public final /* synthetic */ C1493e f5465e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1492d(C1493e c1493e, File file) {
        super(file);
        this.f5465e = c1493e;
    }

    @Override // p126i2.AbstractC1494f
    /* renamed from: a */
    public final File mo3461a() {
        boolean z2 = this.f5462b;
        File file = this.f5471a;
        C1493e c1493e = this.f5465e;
        if (!z2) {
            ((C1495g) c1493e.f5470f).getClass();
            this.f5462b = true;
            return file;
        }
        File[] fileArr = this.f5463c;
        if (fileArr != null && this.f5464d >= fileArr.length) {
            ((C1495g) c1493e.f5470f).getClass();
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.f5463c = listFiles;
            if (listFiles == null) {
                ((C1495g) c1493e.f5470f).getClass();
            }
            File[] fileArr2 = this.f5463c;
            if (fileArr2 == null || fileArr2.length == 0) {
                ((C1495g) c1493e.f5470f).getClass();
                return null;
            }
        }
        File[] fileArr3 = this.f5463c;
        AbstractC1547i.m3502b(fileArr3);
        int i = this.f5464d;
        this.f5464d = i + 1;
        return fileArr3[i];
    }
}
