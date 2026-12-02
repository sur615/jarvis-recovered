package p127j0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p010C1.AbstractC0087a;
import p075U0.C0752e;

/* renamed from: j0.f */
/* loaded from: classes.dex */
public abstract class AbstractC1503f {

    /* renamed from: a */
    public static final C0752e f5497a = new C0752e();

    /* renamed from: b */
    public static final byte[] f5498b = {112, 114, 111, 0};

    /* renamed from: c */
    public static final byte[] f5499c = {112, 114, 109, 0};

    /* renamed from: d */
    public static final byte[] f5500d = {48, 49, 53, 0};

    /* renamed from: e */
    public static final byte[] f5501e = {48, 49, 48, 0};

    /* renamed from: f */
    public static final byte[] f5502f = {48, 48, 57, 0};

    /* renamed from: g */
    public static final byte[] f5503g = {48, 48, 53, 0};

    /* renamed from: h */
    public static final byte[] f5504h = {48, 48, 49, 0};

    /* renamed from: i */
    public static final byte[] f5505i = {48, 48, 49, 0};

    /* renamed from: j */
    public static final byte[] f5506j = {48, 48, 50, 0};

    /* renamed from: a */
    public static byte[] m3471a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* renamed from: b */
    public static byte[] m3472b(C1499b[] c1499bArr, byte[] bArr) {
        int i = 0;
        for (C1499b c1499b : c1499bArr) {
            i += ((((c1499b.f5491g * 2) + 7) & (-8)) / 8) + (c1499b.f5489e * 2) + m3474d(bArr, c1499b.f5485a, c1499b.f5486b).getBytes(StandardCharsets.UTF_8).length + 16 + c1499b.f5490f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, f5502f)) {
            for (C1499b c1499b2 : c1499bArr) {
                m3486p(byteArrayOutputStream, c1499b2, m3474d(bArr, c1499b2.f5485a, c1499b2.f5486b));
                m3488r(byteArrayOutputStream, c1499b2);
                int[] iArr = c1499b2.f5492h;
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    int i5 = iArr[i3];
                    m3491u(byteArrayOutputStream, i5 - i4);
                    i3++;
                    i4 = i5;
                }
                m3487q(byteArrayOutputStream, c1499b2);
            }
        } else {
            for (C1499b c1499b3 : c1499bArr) {
                m3486p(byteArrayOutputStream, c1499b3, m3474d(bArr, c1499b3.f5485a, c1499b3.f5486b));
            }
            for (C1499b c1499b4 : c1499bArr) {
                m3488r(byteArrayOutputStream, c1499b4);
                int[] iArr2 = c1499b4.f5492h;
                int length2 = iArr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length2) {
                    int i8 = iArr2[i6];
                    m3491u(byteArrayOutputStream, i8 - i7);
                    i6++;
                    i7 = i8;
                }
                m3487q(byteArrayOutputStream, c1499b4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    /* renamed from: c */
    public static boolean m3473c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z2 = true;
        for (File file2 : listFiles) {
            z2 = m3473c(file2) && z2;
        }
        return z2;
    }

    /* renamed from: d */
    public static String m3474d(byte[] bArr, String str, String str2) {
        byte[] bArr2 = f5504h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f5503g;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return AbstractC0087a.m243p(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    /* renamed from: e */
    public static void m3475e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    public static byte[] m3476f(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i3 = 0;
        while (i3 < i) {
            int read = inputStream.read(bArr, i3, i - i3);
            if (read < 0) {
                throw new IllegalStateException(AbstractC0087a.m237j(i, "Not enough bytes to read: "));
            }
            i3 += read;
        }
        return bArr;
    }

    /* renamed from: g */
    public static int[] m3477g(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += (int) m3483m(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m3478h(FileInputStream fileInputStream, int i, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i4);
        } finally {
            inflater.end();
        }
    }

    /* renamed from: i */
    public static C1499b[] m3479i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C1499b[] c1499bArr) {
        byte[] bArr3 = f5505i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f5506j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int m3483m = (int) m3483m(fileInputStream, 2);
            byte[] m3478h = m3478h(fileInputStream, (int) m3483m(fileInputStream, 4), (int) m3483m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m3478h);
            try {
                C1499b[] m3481k = m3481k(byteArrayInputStream, bArr2, m3483m, c1499bArr);
                byteArrayInputStream.close();
                return m3481k;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f5500d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int m3483m2 = (int) m3483m(fileInputStream, 1);
        byte[] m3478h2 = m3478h(fileInputStream, (int) m3483m(fileInputStream, 4), (int) m3483m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(m3478h2);
        try {
            C1499b[] m3480j = m3480j(byteArrayInputStream2, m3483m2, c1499bArr);
            byteArrayInputStream2.close();
            return m3480j;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* renamed from: j */
    public static C1499b[] m3480j(ByteArrayInputStream byteArrayInputStream, int i, C1499b[] c1499bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C1499b[0];
        }
        if (i != c1499bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i3 = 0; i3 < i; i3++) {
            int m3483m = (int) m3483m(byteArrayInputStream, 2);
            iArr[i3] = (int) m3483m(byteArrayInputStream, 2);
            strArr[i3] = new String(m3476f(byteArrayInputStream, m3483m), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i; i4++) {
            C1499b c1499b = c1499bArr[i4];
            if (!c1499b.f5486b.equals(strArr[i4])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i5 = iArr[i4];
            c1499b.f5489e = i5;
            c1499b.f5492h = m3477g(byteArrayInputStream, i5);
        }
        return c1499bArr;
    }

    /* renamed from: k */
    public static C1499b[] m3481k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, C1499b[] c1499bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C1499b[0];
        }
        if (i != c1499bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i3 = 0; i3 < i; i3++) {
            m3483m(byteArrayInputStream, 2);
            String str = new String(m3476f(byteArrayInputStream, (int) m3483m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long m3483m = m3483m(byteArrayInputStream, 4);
            int m3483m2 = (int) m3483m(byteArrayInputStream, 2);
            C1499b c1499b = null;
            if (c1499bArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i4 = 0;
                while (true) {
                    if (i4 >= c1499bArr.length) {
                        break;
                    }
                    if (c1499bArr[i4].f5486b.equals(substring)) {
                        c1499b = c1499bArr[i4];
                        break;
                    }
                    i4++;
                }
            }
            if (c1499b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c1499b.f5488d = m3483m;
            int[] m3477g = m3477g(byteArrayInputStream, m3483m2);
            if (Arrays.equals(bArr, f5504h)) {
                c1499b.f5489e = m3483m2;
                c1499b.f5492h = m3477g;
            }
        }
        return c1499bArr;
    }

    /* renamed from: l */
    public static C1499b[] m3482l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, f5501e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int m3483m = (int) m3483m(fileInputStream, 1);
        byte[] m3478h = m3478h(fileInputStream, (int) m3483m(fileInputStream, 4), (int) m3483m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m3478h);
        try {
            C1499b[] m3484n = m3484n(byteArrayInputStream, str, m3483m);
            byteArrayInputStream.close();
            return m3484n;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: m */
    public static long m3483m(InputStream inputStream, int i) {
        byte[] m3476f = m3476f(inputStream, i);
        long j = 0;
        for (int i3 = 0; i3 < i; i3++) {
            j += (m3476f[i3] & 255) << (i3 * 8);
        }
        return j;
    }

    /* renamed from: n */
    public static C1499b[] m3484n(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new C1499b[0];
        }
        C1499b[] c1499bArr = new C1499b[i];
        for (int i3 = 0; i3 < i; i3++) {
            int m3483m = (int) m3483m(byteArrayInputStream, 2);
            int m3483m2 = (int) m3483m(byteArrayInputStream, 2);
            c1499bArr[i3] = new C1499b(str, new String(m3476f(byteArrayInputStream, m3483m), StandardCharsets.UTF_8), m3483m(byteArrayInputStream, 4), m3483m2, (int) m3483m(byteArrayInputStream, 4), (int) m3483m(byteArrayInputStream, 4), new int[m3483m2], new TreeMap());
        }
        for (int i4 = 0; i4 < i; i4++) {
            C1499b c1499b = c1499bArr[i4];
            int available = byteArrayInputStream.available() - c1499b.f5490f;
            int i5 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = c1499b.f5493i;
                if (available2 <= available) {
                    break;
                }
                i5 += (int) m3483m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i5), 1);
                for (int m3483m3 = (int) m3483m(byteArrayInputStream, 2); m3483m3 > 0; m3483m3--) {
                    m3483m(byteArrayInputStream, 2);
                    int m3483m4 = (int) m3483m(byteArrayInputStream, 1);
                    if (m3483m4 != 6 && m3483m4 != 7) {
                        while (m3483m4 > 0) {
                            m3483m(byteArrayInputStream, 1);
                            for (int m3483m5 = (int) m3483m(byteArrayInputStream, 1); m3483m5 > 0; m3483m5--) {
                                m3483m(byteArrayInputStream, 2);
                            }
                            m3483m4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c1499b.f5492h = m3477g(byteArrayInputStream, c1499b.f5489e);
            int i6 = c1499b.f5491g;
            BitSet valueOf = BitSet.valueOf(m3476f(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = valueOf.get(i7) ? 2 : 0;
                if (valueOf.get(i7 + i6)) {
                    i8 |= 4;
                }
                if (i8 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                }
            }
        }
        return c1499bArr;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: o */
    public static boolean m3485o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C1499b[] c1499bArr) {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f5500d;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f5501e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] m3472b = m3472b(c1499bArr, bArr3);
                m3490t(byteArrayOutputStream, c1499bArr.length, 1);
                m3490t(byteArrayOutputStream, m3472b.length, 4);
                byte[] m3471a = m3471a(m3472b);
                m3490t(byteArrayOutputStream, m3471a.length, 4);
                byteArrayOutputStream.write(m3471a);
                return true;
            }
            byte[] bArr4 = f5503g;
            if (Arrays.equals(bArr, bArr4)) {
                m3490t(byteArrayOutputStream, c1499bArr.length, 1);
                for (C1499b c1499b : c1499bArr) {
                    int size = c1499b.f5493i.size() * 4;
                    String m3474d = m3474d(bArr4, c1499b.f5485a, c1499b.f5486b);
                    Charset charset = StandardCharsets.UTF_8;
                    m3491u(byteArrayOutputStream, m3474d.getBytes(charset).length);
                    m3491u(byteArrayOutputStream, c1499b.f5492h.length);
                    m3490t(byteArrayOutputStream, size, 4);
                    m3490t(byteArrayOutputStream, c1499b.f5487c, 4);
                    byteArrayOutputStream.write(m3474d.getBytes(charset));
                    Iterator it = c1499b.f5493i.keySet().iterator();
                    while (it.hasNext()) {
                        m3491u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m3491u(byteArrayOutputStream, 0);
                    }
                    for (int i3 : c1499b.f5492h) {
                        m3491u(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = f5502f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] m3472b2 = m3472b(c1499bArr, bArr5);
                m3490t(byteArrayOutputStream, c1499bArr.length, 1);
                m3490t(byteArrayOutputStream, m3472b2.length, 4);
                byte[] m3471a2 = m3471a(m3472b2);
                m3490t(byteArrayOutputStream, m3471a2.length, 4);
                byteArrayOutputStream.write(m3471a2);
                return true;
            }
            byte[] bArr6 = f5504h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m3491u(byteArrayOutputStream, c1499bArr.length);
            for (C1499b c1499b2 : c1499bArr) {
                String m3474d2 = m3474d(bArr6, c1499b2.f5485a, c1499b2.f5486b);
                Charset charset2 = StandardCharsets.UTF_8;
                m3491u(byteArrayOutputStream, m3474d2.getBytes(charset2).length);
                TreeMap treeMap = c1499b2.f5493i;
                m3491u(byteArrayOutputStream, treeMap.size());
                m3491u(byteArrayOutputStream, c1499b2.f5492h.length);
                m3490t(byteArrayOutputStream, c1499b2.f5487c, 4);
                byteArrayOutputStream.write(m3474d2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m3491u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : c1499b2.f5492h) {
                    m3491u(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m3491u(byteArrayOutputStream2, c1499bArr.length);
            int i5 = 2;
            int i6 = 2;
            for (C1499b c1499b3 : c1499bArr) {
                m3490t(byteArrayOutputStream2, c1499b3.f5487c, 4);
                m3490t(byteArrayOutputStream2, c1499b3.f5488d, 4);
                m3490t(byteArrayOutputStream2, c1499b3.f5491g, 4);
                String m3474d3 = m3474d(bArr2, c1499b3.f5485a, c1499b3.f5486b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = m3474d3.getBytes(charset3).length;
                m3491u(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(m3474d3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            C1510m c1510m = new C1510m(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c1510m);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < c1499bArr.length) {
                try {
                    C1499b c1499b4 = c1499bArr[i7];
                    m3491u(byteArrayOutputStream3, i7);
                    m3491u(byteArrayOutputStream3, c1499b4.f5489e);
                    i8 = i8 + 4 + (c1499b4.f5489e * 2);
                    int[] iArr = c1499b4.f5492h;
                    int length3 = iArr.length;
                    int i9 = i;
                    while (i < length3) {
                        int i10 = iArr[i];
                        m3491u(byteArrayOutputStream3, i10 - i9);
                        i++;
                        i9 = i10;
                    }
                    i7++;
                    i = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            C1510m c1510m2 = new C1510m(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c1510m2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < c1499bArr.length) {
                try {
                    C1499b c1499b5 = c1499bArr[i11];
                    Iterator it3 = c1499b5.f5493i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        m3487q(byteArrayOutputStream4, c1499b5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            m3488r(byteArrayOutputStream4, c1499b5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            m3491u(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + i5 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m3490t(byteArrayOutputStream3, length4, 4);
                            m3491u(byteArrayOutputStream3, i13);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i14 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                            i5 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            C1510m c1510m3 = new C1510m(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c1510m3);
            long j3 = 4;
            long size2 = j3 + j3 + 4 + (arrayList2.size() * 16);
            m3490t(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                C1510m c1510m4 = (C1510m) arrayList2.get(i15);
                int i16 = c1510m4.f5515a;
                if (i16 == 1) {
                    j = 0;
                } else if (i16 == 2) {
                    j = 1;
                } else if (i16 == 3) {
                    j = 2;
                } else if (i16 == 4) {
                    j = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                m3490t(byteArrayOutputStream, j, 4);
                m3490t(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = c1510m4.f5516b;
                if (c1510m4.f5517c) {
                    long length5 = bArr7.length;
                    byte[] m3471a3 = m3471a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(m3471a3);
                    m3490t(byteArrayOutputStream, m3471a3.length, 4);
                    m3490t(byteArrayOutputStream, length5, 4);
                    length = m3471a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m3490t(byteArrayOutputStream, bArr7.length, 4);
                    m3490t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i15++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* renamed from: p */
    public static void m3486p(ByteArrayOutputStream byteArrayOutputStream, C1499b c1499b, String str) {
        Charset charset = StandardCharsets.UTF_8;
        m3491u(byteArrayOutputStream, str.getBytes(charset).length);
        m3491u(byteArrayOutputStream, c1499b.f5489e);
        m3490t(byteArrayOutputStream, c1499b.f5490f, 4);
        m3490t(byteArrayOutputStream, c1499b.f5487c, 4);
        m3490t(byteArrayOutputStream, c1499b.f5491g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* renamed from: q */
    public static void m3487q(ByteArrayOutputStream byteArrayOutputStream, C1499b c1499b) {
        byte[] bArr = new byte[(((c1499b.f5491g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c1499b.f5493i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i3 = intValue + c1499b.f5491g;
                int i4 = i3 / 8;
                bArr[i4] = (byte) ((1 << (i3 % 8)) | bArr[i4]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: r */
    public static void m3488r(ByteArrayOutputStream byteArrayOutputStream, C1499b c1499b) {
        int i = 0;
        for (Map.Entry entry : c1499b.f5493i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m3491u(byteArrayOutputStream, intValue - i);
                m3491u(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bd, code lost:
    
        if (r5 == null) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c9  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m3489s(Context context, Executor executor, InterfaceC1502e interfaceC1502e, boolean z2) {
        boolean z3;
        ?? r6;
        IOException iOException;
        int i;
        C1499b[] c1499bArr;
        C1499b[] c1499bArr2;
        C1498a c1498a;
        C1499b[] c1499bArr3;
        byte[] bArr;
        boolean z4;
        boolean z5;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream m3466a;
        boolean z6;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z2) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z6 = readLong == packageInfo.lastUpdateTime;
                            if (z6) {
                                interfaceC1502e.mo90e(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z6) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        AbstractC1509l.m3499c(context, false);
                        return;
                    }
                }
                z6 = false;
                if (z6) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i3 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C1498a c1498a2 = new C1498a(assets, executor, interfaceC1502e, name, file2);
            byte[] bArr2 = c1498a2.f5479c;
            if (bArr2 == null) {
                c1498a2.m3467b(3, Integer.valueOf(i3));
            } else {
                if (!file2.exists()) {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        z3 = true;
                        c1498a2.m3467b(4, null);
                    }
                } else if (!file2.canWrite()) {
                    c1498a2.m3467b(4, null);
                }
                c1498a2.f5482f = true;
                byte[] bArr3 = f5498b;
                try {
                    try {
                        r6 = c1498a2.m3466a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        interfaceC1502e.mo90e(6, e);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        c1499bArr2 = c1498a2.f5483g;
                        if (c1499bArr2 != null) {
                        }
                        c1498a = c1498a2;
                        InterfaceC1502e interfaceC1502e2 = c1498a.f5478b;
                        c1499bArr3 = c1498a.f5483g;
                        ?? r62 = r6;
                        if (c1499bArr3 != null) {
                        }
                        bArr = c1498a.f5484h;
                        if (bArr != null) {
                        }
                        if (z5) {
                        }
                        AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                    } catch (IOException e3) {
                        interfaceC1502e.mo90e(7, e3);
                        r6 = 0;
                        if (r6 != 0) {
                        }
                        c1499bArr2 = c1498a2.f5483g;
                        if (c1499bArr2 != null) {
                        }
                        c1498a = c1498a2;
                        InterfaceC1502e interfaceC1502e22 = c1498a.f5478b;
                        c1499bArr3 = c1498a.f5483g;
                        ?? r622 = r6;
                        if (c1499bArr3 != null) {
                        }
                        bArr = c1498a.f5484h;
                        if (bArr != null) {
                        }
                        if (z5) {
                        }
                        AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                    }
                    if (r6 != 0) {
                        try {
                        } catch (IOException e4) {
                            i = 7;
                            interfaceC1502e.mo90e(7, e4);
                            try {
                                r6.close();
                            } catch (IOException e5) {
                                iOException = e5;
                                interfaceC1502e.mo90e(i, iOException);
                                c1499bArr = null;
                                r6 = r6;
                                c1498a2.f5483g = c1499bArr;
                                c1499bArr2 = c1498a2.f5483g;
                                if (c1499bArr2 != null) {
                                }
                                c1498a = c1498a2;
                                InterfaceC1502e interfaceC1502e222 = c1498a.f5478b;
                                c1499bArr3 = c1498a.f5483g;
                                ?? r6222 = r6;
                                if (c1499bArr3 != null) {
                                }
                                bArr = c1498a.f5484h;
                                if (bArr != null) {
                                }
                                if (z5) {
                                }
                                AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                            }
                            c1499bArr = null;
                            r6 = r6;
                            c1498a2.f5483g = c1499bArr;
                            c1499bArr2 = c1498a2.f5483g;
                            if (c1499bArr2 != null) {
                            }
                            c1498a = c1498a2;
                            InterfaceC1502e interfaceC1502e2222 = c1498a.f5478b;
                            c1499bArr3 = c1498a.f5483g;
                            ?? r62222 = r6;
                            if (c1499bArr3 != null) {
                            }
                            bArr = c1498a.f5484h;
                            if (bArr != null) {
                            }
                            if (z5) {
                            }
                            AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                        } catch (IllegalStateException e6) {
                            try {
                                interfaceC1502e.mo90e(8, e6);
                                try {
                                    r6.close();
                                } catch (IOException e7) {
                                    iOException = e7;
                                    i = 7;
                                    interfaceC1502e.mo90e(i, iOException);
                                    c1499bArr = null;
                                    r6 = r6;
                                    c1498a2.f5483g = c1499bArr;
                                    c1499bArr2 = c1498a2.f5483g;
                                    if (c1499bArr2 != null) {
                                    }
                                    c1498a = c1498a2;
                                    InterfaceC1502e interfaceC1502e22222 = c1498a.f5478b;
                                    c1499bArr3 = c1498a.f5483g;
                                    ?? r622222 = r6;
                                    if (c1499bArr3 != null) {
                                    }
                                    bArr = c1498a.f5484h;
                                    if (bArr != null) {
                                    }
                                    if (z5) {
                                    }
                                    AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                                }
                                c1499bArr = null;
                                r6 = r6;
                                c1498a2.f5483g = c1499bArr;
                                c1499bArr2 = c1498a2.f5483g;
                                if (c1499bArr2 != null) {
                                }
                                c1498a = c1498a2;
                                InterfaceC1502e interfaceC1502e222222 = c1498a.f5478b;
                                c1499bArr3 = c1498a.f5483g;
                                ?? r6222222 = r6;
                                if (c1499bArr3 != null) {
                                }
                                bArr = c1498a.f5484h;
                                if (bArr != null) {
                                }
                                if (z5) {
                                }
                                AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    r6.close();
                                    throw th2;
                                } catch (IOException e8) {
                                    interfaceC1502e.mo90e(7, e8);
                                    throw th2;
                                }
                            }
                        }
                        if (!Arrays.equals(bArr3, m3476f(r6, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        c1499bArr = m3482l(r6, m3476f(r6, 4), c1498a2.f5481e);
                        try {
                            r6.close();
                            r6 = r6;
                        } catch (IOException e9) {
                            IOException iOException2 = e9;
                            interfaceC1502e.mo90e(7, iOException2);
                            r6 = iOException2;
                        }
                        c1498a2.f5483g = c1499bArr;
                    }
                    c1499bArr2 = c1498a2.f5483g;
                    if (c1499bArr2 != null) {
                        int i4 = Build.VERSION.SDK_INT;
                        r6 = 34;
                        r6 = 34;
                        r6 = 34;
                        if (i4 <= 34) {
                            switch (i4) {
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                    try {
                                        m3466a = c1498a2.m3466a(assets, "dexopt/baseline.profm");
                                    } catch (FileNotFoundException e10) {
                                        interfaceC1502e.mo90e(9, e10);
                                    } catch (IOException e11) {
                                        interfaceC1502e.mo90e(7, e11);
                                    } catch (IllegalStateException e12) {
                                        c1498a2.f5483g = null;
                                        interfaceC1502e.mo90e(8, e12);
                                    }
                                    if (m3466a == null) {
                                        if (m3466a != null) {
                                            m3466a.close();
                                        }
                                        c1498a = null;
                                        break;
                                    } else {
                                        try {
                                            boolean equals = Arrays.equals(f5499c, m3476f(m3466a, 4));
                                            if (!equals) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            c1498a2.f5483g = m3479i(m3466a, m3476f(m3466a, 4), bArr2, c1499bArr2);
                                            m3466a.close();
                                            c1498a = c1498a2;
                                            r6 = equals;
                                            break;
                                        } finally {
                                        }
                                    }
                                default:
                                    c1498a = c1498a2;
                                    InterfaceC1502e interfaceC1502e2222222 = c1498a.f5478b;
                                    c1499bArr3 = c1498a.f5483g;
                                    ?? r62222222 = r6;
                                    if (c1499bArr3 != null) {
                                        byte[] bArr4 = c1498a.f5479c;
                                        r62222222 = bArr4;
                                        if (bArr4 != null) {
                                            if (!c1498a.f5482f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byteArrayOutputStream.write(bArr3);
                                                    byteArrayOutputStream.write(bArr4);
                                                } finally {
                                                }
                                            } catch (IOException e13) {
                                                interfaceC1502e2222222.mo90e(7, e13);
                                            } catch (IllegalStateException e14) {
                                                interfaceC1502e2222222.mo90e(8, e14);
                                            }
                                            if (m3485o(byteArrayOutputStream, bArr4, c1499bArr3)) {
                                                c1498a.f5484h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                c1498a.f5483g = null;
                                                r62222222 = bArr4;
                                            } else {
                                                interfaceC1502e2222222.mo90e(5, null);
                                                c1498a.f5483g = null;
                                                byteArrayOutputStream.close();
                                                r62222222 = bArr4;
                                            }
                                        }
                                    }
                                    bArr = c1498a.f5484h;
                                    if (bArr != null) {
                                        z5 = false;
                                        z3 = true;
                                    } else {
                                        try {
                                            if (!c1498a.f5482f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(c1498a.f5480d);
                                                        try {
                                                            try {
                                                                byte[] bArr5 = new byte[512];
                                                                while (true) {
                                                                    int read = byteArrayInputStream.read(bArr5);
                                                                    if (read > 0) {
                                                                        fileOutputStream.write(bArr5, 0, read);
                                                                    } else {
                                                                        z3 = true;
                                                                        try {
                                                                            c1498a.m3467b(1, null);
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            c1498a.f5484h = null;
                                                                            c1498a.f5483g = null;
                                                                            z5 = true;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            try {
                                                                                fileOutputStream.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                Throwable th7 = th;
                                                                try {
                                                                    byteArrayInputStream.close();
                                                                    throw th7;
                                                                } catch (Throwable th8) {
                                                                    th7.addSuppressed(th8);
                                                                    throw th7;
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                    }
                                                } catch (FileNotFoundException e15) {
                                                    e = e15;
                                                    r62222222 = 1;
                                                    c1498a.m3467b(6, e);
                                                    z4 = r62222222;
                                                    z5 = false;
                                                    z3 = z4;
                                                    if (z5) {
                                                    }
                                                    AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                                                } catch (IOException e16) {
                                                    e = e16;
                                                    r62222222 = 1;
                                                    c1498a.m3467b(7, e);
                                                    z4 = r62222222;
                                                    z5 = false;
                                                    z3 = z4;
                                                    if (z5) {
                                                    }
                                                    AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                                                }
                                            } catch (FileNotFoundException e17) {
                                                e = e17;
                                                c1498a.m3467b(6, e);
                                                z4 = r62222222;
                                                z5 = false;
                                                z3 = z4;
                                                if (z5) {
                                                }
                                                AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                                            } catch (IOException e18) {
                                                e = e18;
                                                c1498a.m3467b(7, e);
                                                z4 = r62222222;
                                                z5 = false;
                                                z3 = z4;
                                                if (z5) {
                                                }
                                                AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                                            }
                                        } finally {
                                            c1498a.f5484h = null;
                                            c1498a.f5483g = null;
                                        }
                                    }
                                    if (z5) {
                                        m3475e(packageInfo, filesDir);
                                    }
                                    AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                            }
                        }
                    }
                    c1498a = c1498a2;
                    InterfaceC1502e interfaceC1502e22222222 = c1498a.f5478b;
                    c1499bArr3 = c1498a.f5483g;
                    ?? r622222222 = r6;
                    if (c1499bArr3 != null) {
                    }
                    bArr = c1498a.f5484h;
                    if (bArr != null) {
                    }
                    if (z5) {
                    }
                    AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
                } catch (Throwable th11) {
                    th = th11;
                }
            }
            z3 = true;
            z5 = false;
            AbstractC1509l.m3499c(context, (z5 || !z2) ? false : z3);
        } catch (PackageManager.NameNotFoundException e19) {
            interfaceC1502e.mo90e(7, e19);
            AbstractC1509l.m3499c(context, false);
        }
    }

    /* renamed from: t */
    public static void m3490t(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ((j >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: u */
    public static void m3491u(ByteArrayOutputStream byteArrayOutputStream, int i) {
        m3490t(byteArrayOutputStream, i, 2);
    }
}
