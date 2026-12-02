package p045M;

import java.util.Comparator;

/* renamed from: M.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0456b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b3 = bArr[i];
            byte b4 = bArr2[i];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }
}
