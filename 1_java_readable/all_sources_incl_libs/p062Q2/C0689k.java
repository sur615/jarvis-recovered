package p062Q2;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;
import p066R2.AbstractC0724b;
import p088Y1.AbstractC0928h;
import p163s2.AbstractC2040a;
import p163s2.AbstractC2057r;

/* renamed from: Q2.k */
/* loaded from: classes.dex */
public class C0689k implements Serializable, Comparable {

    /* renamed from: e */
    public static final C0689k f2307e = new C0689k(new byte[0]);

    /* renamed from: b */
    public final byte[] f2308b;

    /* renamed from: c */
    public transient int f2309c;

    /* renamed from: d */
    public transient String f2310d;

    public C0689k(byte[] bArr) {
        AbstractC1547i.m3505e("data", bArr);
        this.f2308b = bArr;
    }

    /* renamed from: a */
    public String mo1487a() {
        byte[] bArr = AbstractC0679a.f2282a;
        byte[] bArr2 = this.f2308b;
        AbstractC1547i.m3505e("<this>", bArr2);
        AbstractC1547i.m3505e("map", bArr);
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i3 = 0;
        while (i < length) {
            byte b3 = bArr2[i];
            int i4 = i + 2;
            byte b4 = bArr2[i + 1];
            i += 3;
            byte b5 = bArr2[i4];
            bArr3[i3] = bArr[(b3 & 255) >> 2];
            bArr3[i3 + 1] = bArr[((b3 & 3) << 4) | ((b4 & 255) >> 4)];
            int i5 = i3 + 3;
            bArr3[i3 + 2] = bArr[((b4 & 15) << 2) | ((b5 & 255) >> 6)];
            i3 += 4;
            bArr3[i5] = bArr[b5 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b6 = bArr2[i];
            bArr3[i3] = bArr[(b6 & 255) >> 2];
            bArr3[i3 + 1] = bArr[(b6 & 3) << 4];
            bArr3[i3 + 2] = 61;
            bArr3[i3 + 3] = 61;
        } else if (length2 == 2) {
            int i6 = i + 1;
            byte b7 = bArr2[i];
            byte b8 = bArr2[i6];
            bArr3[i3] = bArr[(b7 & 255) >> 2];
            bArr3[i3 + 1] = bArr[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            bArr3[i3 + 2] = bArr[(b8 & 15) << 2];
            bArr3[i3 + 3] = 61;
        }
        return new String(bArr3, AbstractC2040a.f6851a);
    }

    /* renamed from: b */
    public C0689k mo1488b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f2308b, 0, mo1489c());
        byte[] digest = messageDigest.digest();
        AbstractC1547i.m3502b(digest);
        return new C0689k(digest);
    }

    /* renamed from: c */
    public int mo1489c() {
        return this.f2308b.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compareTo(Object obj) {
        C0689k c0689k = (C0689k) obj;
        AbstractC1547i.m3505e("other", c0689k);
        int mo1489c = mo1489c();
        int mo1489c2 = c0689k.mo1489c();
        int min = Math.min(mo1489c, mo1489c2);
        for (int i = 0; i < min; i++) {
            int mo1492f = mo1492f(i) & 255;
            int mo1492f2 = c0689k.mo1492f(i) & 255;
            if (mo1492f == mo1492f2) {
            }
        }
        if (mo1489c == mo1489c2) {
            return 0;
        }
    }

    /* renamed from: d */
    public String mo1490d() {
        byte[] bArr = this.f2308b;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b3 : bArr) {
            int i3 = i + 1;
            char[] cArr2 = AbstractC0724b.f2408a;
            cArr[i] = cArr2[(b3 >> 4) & 15];
            i += 2;
            cArr[i3] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: e */
    public byte[] mo1491e() {
        return this.f2308b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0689k) {
            C0689k c0689k = (C0689k) obj;
            int mo1489c = c0689k.mo1489c();
            byte[] bArr = this.f2308b;
            if (mo1489c == bArr.length && c0689k.mo1494h(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public byte mo1492f(int i) {
        return this.f2308b[i];
    }

    /* renamed from: g */
    public boolean mo1493g(int i, C0689k c0689k) {
        AbstractC1547i.m3505e("other", c0689k);
        return c0689k.mo1494h(0, this.f2308b, 0, i);
    }

    /* renamed from: h */
    public boolean mo1494h(int i, byte[] bArr, int i3, int i4) {
        AbstractC1547i.m3505e("other", bArr);
        if (i >= 0) {
            byte[] bArr2 = this.f2308b;
            if (i <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && AbstractC0680b.m1447a(i, i3, i4, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f2309c;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.f2308b);
        this.f2309c = hashCode;
        return hashCode;
    }

    /* renamed from: i */
    public C0689k mo1495i() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f2308b;
            if (i >= bArr.length) {
                return this;
            }
            byte b3 = bArr[i];
            if (b3 >= 65 && b3 <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC1547i.m3504d("copyOf(this, size)", copyOf);
                copyOf[i] = (byte) (b3 + 32);
                for (int i3 = i + 1; i3 < copyOf.length; i3++) {
                    byte b4 = copyOf[i3];
                    if (b4 >= 65 && b4 <= 90) {
                        copyOf[i3] = (byte) (b4 + 32);
                    }
                }
                return new C0689k(copyOf);
            }
            i++;
        }
    }

    /* renamed from: j */
    public final String m1496j() {
        String str = this.f2310d;
        if (str != null) {
            return str;
        }
        byte[] mo1491e = mo1491e();
        AbstractC1547i.m3505e("<this>", mo1491e);
        String str2 = new String(mo1491e, AbstractC2040a.f6851a);
        this.f2310d = str2;
        return str2;
    }

    /* renamed from: k */
    public void mo1497k(C0686h c0686h, int i) {
        AbstractC1547i.m3505e("buffer", c0686h);
        c0686h.m1482v(0, i, this.f2308b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00e8, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0120, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0124, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00c8, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0163, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x016a, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x015c, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x019b, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x019e, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01a1, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0130, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01a4, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008b, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b6, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007a, code lost:
    
        if (r6 == 64) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f0, code lost:
    
        if (r6 == 64) goto L180;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        byte b3;
        int i;
        byte[] bArr = this.f2308b;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            if (i3 >= length) {
                break;
            }
            byte b4 = bArr[i3];
            if (b4 >= 0) {
                int i6 = i5 + 1;
                if (i5 == 64) {
                    break;
                }
                if ((b4 != 10 && b4 != 13 && ((b4 >= 0 && b4 < 32) || (Byte.MAX_VALUE <= b4 && b4 < 160))) || b4 == 65533) {
                    break;
                }
                i4 += b4 < 65536 ? 1 : 2;
                i3++;
                while (true) {
                    i5 = i6;
                    if (i3 < length && (b3 = bArr[i3]) >= 0) {
                        i3++;
                        i6 = i5 + 1;
                        if (i5 == 64) {
                            break loop0;
                        }
                        if ((b3 != 10 && b3 != 13 && ((b3 >= 0 && b3 < 32) || (Byte.MAX_VALUE <= b3 && b3 < 160))) || b3 == 65533) {
                            break loop0;
                        }
                        i4 += b3 < 65536 ? 1 : 2;
                    }
                }
            } else if ((b4 >> 5) == -2) {
                int i7 = i3 + 1;
                if (length > i7) {
                    byte b5 = bArr[i7];
                    if ((b5 & 192) == 128) {
                        int i8 = (b5 ^ 3968) ^ (b4 << 6);
                        if (i8 >= 128) {
                            i = i5 + 1;
                            if (i5 == 64) {
                                break;
                            }
                            if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                break;
                            }
                            i4 += i8 < 65536 ? 1 : 2;
                            i3 += 2;
                            i5 = i;
                        }
                    }
                }
            } else if ((b4 >> 4) == -2) {
                int i9 = i3 + 2;
                if (length > i9) {
                    byte b6 = bArr[i3 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i9];
                        if ((b7 & 192) == 128) {
                            int i10 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b4 << 12);
                            if (i10 >= 2048) {
                                if (55296 > i10 || i10 >= 57344) {
                                    i = i5 + 1;
                                    if (i5 == 64) {
                                        break;
                                    }
                                    if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                        break;
                                    }
                                    i4 += i10 < 65536 ? 1 : 2;
                                    i3 += 3;
                                    i5 = i;
                                }
                            }
                        }
                    }
                }
            } else if ((b4 >> 3) == -2) {
                int i11 = i3 + 3;
                if (length > i11) {
                    byte b8 = bArr[i3 + 1];
                    if ((b8 & 192) == 128) {
                        byte b9 = bArr[i3 + 2];
                        if ((b9 & 192) == 128) {
                            byte b10 = bArr[i11];
                            if ((b10 & 192) == 128) {
                                int i12 = (((b10 ^ 3678080) ^ (b9 << 6)) ^ (b8 << 12)) ^ (b4 << 18);
                                if (i12 <= 1114111) {
                                    if (55296 > i12 || i12 >= 57344) {
                                        if (i12 >= 65536) {
                                            i = i5 + 1;
                                            if (i5 == 64) {
                                                break;
                                            }
                                            if ((i12 != 10 && i12 != 13 && ((i12 >= 0 && i12 < 32) || (127 <= i12 && i12 < 160))) || i12 == 65533) {
                                                break;
                                            }
                                            i4 += i12 < 65536 ? 1 : 2;
                                            i3 += 4;
                                            i5 = i;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (i4 != -1) {
            String m1496j = m1496j();
            String substring = m1496j.substring(0, i4);
            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
            String m4311C0 = AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(substring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i4 >= m1496j.length()) {
                return "[text=" + m4311C0 + ']';
            }
            return "[size=" + bArr.length + " text=" + m4311C0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + mo1490d() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 <= bArr.length) {
            sb.append((64 == bArr.length ? this : new C0689k(AbstractC0928h.m1902X(0, 64, bArr))).mo1490d());
            sb.append("…]");
            return sb.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
    }
}
