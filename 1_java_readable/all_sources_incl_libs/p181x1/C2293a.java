package p181x1;

import androidx.room.RoomSQLiteQuery;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.Closeable;
import java.io.EOFException;
import java.io.StringReader;
import java.util.Arrays;
import p127j0.C1501d;
import p164t.AbstractC2059a;

/* renamed from: x1.a */
/* loaded from: classes.dex */
public class C2293a implements Closeable {

    /* renamed from: b */
    public final StringReader f7651b;

    /* renamed from: j */
    public long f7659j;

    /* renamed from: k */
    public int f7660k;

    /* renamed from: l */
    public String f7661l;

    /* renamed from: m */
    public int[] f7662m;

    /* renamed from: o */
    public String[] f7664o;

    /* renamed from: p */
    public int[] f7665p;

    /* renamed from: c */
    public boolean f7652c = false;

    /* renamed from: d */
    public final char[] f7653d = new char[1024];

    /* renamed from: e */
    public int f7654e = 0;

    /* renamed from: f */
    public int f7655f = 0;

    /* renamed from: g */
    public int f7656g = 0;

    /* renamed from: h */
    public int f7657h = 0;

    /* renamed from: i */
    public int f7658i = 0;

    /* renamed from: n */
    public int f7663n = 1;

    static {
        C1501d.f5495c = new C1501d(24);
    }

    public C2293a(StringReader stringReader) {
        int[] iArr = new int[32];
        this.f7662m = iArr;
        iArr[0] = 6;
        this.f7664o = new String[32];
        this.f7665p = new int[32];
        this.f7651b = stringReader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        m4806f();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m4795A() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i = 0;
        do {
            int i3 = 0;
            while (true) {
                int i4 = this.f7654e;
                int i5 = i4 + i3;
                int i6 = this.f7655f;
                cArr = this.f7653d;
                if (i5 < i6) {
                    char c3 = cArr[i4 + i3];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i3 >= cArr.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i3, 16));
                    }
                    sb2.append(cArr, this.f7654e, i3);
                    this.f7654e += i3;
                } else if (m4810m(i3 + 1)) {
                }
            }
            i = i3;
            if (sb2 != null) {
                sb = new String(cArr, this.f7654e, i);
            } else {
                sb2.append(cArr, this.f7654e, i);
                sb = sb2.toString();
            }
            this.f7654e += i;
            return sb;
        } while (m4810m(1));
        if (sb2 != null) {
        }
        this.f7654e += i;
        return sb;
    }

    /* renamed from: B */
    public final int m4796B() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case Platform.AIX /* 7 */:
                return 9;
            case Platform.ANDROID /* 8 */:
            case Platform.GNU /* 9 */:
            case 10:
            case Platform.NETBSD /* 11 */:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
            case DLLCallback.DLL_FPTRS /* 16 */:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: C */
    public final void m4797C(int i) {
        int i3 = this.f7663n;
        int[] iArr = this.f7662m;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.f7662m = Arrays.copyOf(iArr, i4);
            this.f7665p = Arrays.copyOf(this.f7665p, i4);
            this.f7664o = (String[]) Arrays.copyOf(this.f7664o, i4);
        }
        int[] iArr2 = this.f7662m;
        int i5 = this.f7663n;
        this.f7663n = i5 + 1;
        iArr2[i5] = i;
    }

    /* renamed from: D */
    public final char m4798D() {
        int i;
        if (this.f7654e == this.f7655f && !m4810m(1)) {
            m4803I("Unterminated escape sequence");
            throw null;
        }
        int i3 = this.f7654e;
        int i4 = i3 + 1;
        this.f7654e = i4;
        char[] cArr = this.f7653d;
        char c3 = cArr[i3];
        if (c3 == '\n') {
            this.f7656g++;
            this.f7657h = i4;
        } else if (c3 != '\"' && c3 != '\'' && c3 != '/' && c3 != '\\') {
            if (c3 == 'b') {
                return '\b';
            }
            if (c3 == 'f') {
                return '\f';
            }
            if (c3 == 'n') {
                return '\n';
            }
            if (c3 == 'r') {
                return '\r';
            }
            if (c3 == 't') {
                return '\t';
            }
            if (c3 != 'u') {
                m4803I("Invalid escape sequence");
                throw null;
            }
            if (i3 + 5 > this.f7655f && !m4810m(4)) {
                m4803I("Unterminated escape sequence");
                throw null;
            }
            int i5 = this.f7654e;
            int i6 = i5 + 4;
            char c4 = 0;
            while (i5 < i6) {
                char c5 = cArr[i5];
                char c6 = (char) (c4 << 4);
                if (c5 >= '0' && c5 <= '9') {
                    i = c5 - '0';
                } else if (c5 >= 'a' && c5 <= 'f') {
                    i = c5 - 'W';
                } else {
                    if (c5 < 'A' || c5 > 'F') {
                        throw new NumberFormatException("\\u".concat(new String(cArr, this.f7654e, 4)));
                    }
                    i = c5 - '7';
                }
                c4 = (char) (i + c6);
                i5++;
            }
            this.f7654e += 4;
            return c4;
        }
        return c3;
    }

    /* renamed from: E */
    public final void m4799E(char c3) {
        do {
            int i = this.f7654e;
            int i3 = this.f7655f;
            while (i < i3) {
                int i4 = i + 1;
                char c4 = this.f7653d[i];
                if (c4 == c3) {
                    this.f7654e = i4;
                    return;
                }
                if (c4 == '\\') {
                    this.f7654e = i4;
                    m4798D();
                    i = this.f7654e;
                    i3 = this.f7655f;
                } else {
                    if (c4 == '\n') {
                        this.f7656g++;
                        this.f7657h = i4;
                    }
                    i = i4;
                }
            }
            this.f7654e = i;
        } while (m4810m(1));
        m4803I("Unterminated string");
        throw null;
    }

    /* renamed from: F */
    public final void m4800F() {
        char c3;
        do {
            if (this.f7654e >= this.f7655f && !m4810m(1)) {
                return;
            }
            int i = this.f7654e;
            int i3 = i + 1;
            this.f7654e = i3;
            c3 = this.f7653d[i];
            if (c3 == '\n') {
                this.f7656g++;
                this.f7657h = i3;
                return;
            }
        } while (c3 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        m4806f();
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4801G() {
        do {
            int i = 0;
            while (true) {
                int i3 = this.f7654e;
                if (i3 + i < this.f7655f) {
                    char c3 = this.f7653d[i3 + i];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.f7654e = i3 + i;
                }
            }
            this.f7654e += i;
            return;
        } while (m4810m(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: H */
    public final void m4802H() {
        int i = 0;
        do {
            int i3 = this.f7658i;
            if (i3 == 0) {
                i3 = m4807g();
            }
            switch (i3) {
                case 1:
                    m4797C(3);
                    i++;
                    this.f7658i = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.f7664o[this.f7663n - 1] = null;
                    }
                    this.f7663n--;
                    i--;
                    this.f7658i = 0;
                    break;
                case 3:
                    m4797C(1);
                    i++;
                    this.f7658i = 0;
                    break;
                case 4:
                    this.f7663n--;
                    i--;
                    this.f7658i = 0;
                    break;
                case 5:
                case 6:
                case Platform.AIX /* 7 */:
                case Platform.NETBSD /* 11 */:
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                default:
                    this.f7658i = 0;
                    break;
                case Platform.ANDROID /* 8 */:
                    m4799E('\'');
                    this.f7658i = 0;
                    break;
                case Platform.GNU /* 9 */:
                    m4799E('\"');
                    this.f7658i = 0;
                    break;
                case 10:
                    m4801G();
                    this.f7658i = 0;
                    break;
                case 12:
                    m4799E('\'');
                    if (i == 0) {
                        this.f7664o[this.f7663n - 1] = "<skipped>";
                    }
                    this.f7658i = 0;
                    break;
                case 13:
                    m4799E('\"');
                    if (i == 0) {
                        this.f7664o[this.f7663n - 1] = "<skipped>";
                    }
                    this.f7658i = 0;
                    break;
                case 14:
                    m4801G();
                    if (i == 0) {
                        this.f7664o[this.f7663n - 1] = "<skipped>";
                    }
                    this.f7658i = 0;
                    break;
                case DLLCallback.DLL_FPTRS /* 16 */:
                    this.f7654e += this.f7660k;
                    this.f7658i = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.f7665p;
        int i4 = this.f7663n - 1;
        iArr[i4] = iArr[i4] + 1;
    }

    /* renamed from: I */
    public final void m4803I(String str) {
        throw new C2295c(str + m4814q());
    }

    /* renamed from: a */
    public final void m4804a() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 3) {
            m4797C(1);
            this.f7665p[this.f7663n - 1] = 0;
            this.f7658i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
    }

    /* renamed from: b */
    public final void m4805b() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 1) {
            m4797C(3);
            this.f7658i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7658i = 0;
        this.f7662m[0] = 8;
        this.f7663n = 1;
        this.f7651b.close();
    }

    /* renamed from: f */
    public final void m4806f() {
        if (this.f7652c) {
            return;
        }
        m4803I("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0210, code lost:
    
        if (m4813p(r1) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0199, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0213, code lost:
    
        if (r6 != 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0215, code lost:
    
        if (r11 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x021b, code lost:
    
        if (r7 != Long.MIN_VALUE) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021d, code lost:
    
        if (r15 == 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0224, code lost:
    
        if (r7 != 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0226, code lost:
    
        if (r15 != 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0228, code lost:
    
        if (r15 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022b, code lost:
    
        r7 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022c, code lost:
    
        r19.f7659j = r7;
        r19.f7654e += r9;
        r10 = 15;
        r19.f7658i = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0220, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0238, code lost:
    
        if (r6 == r1) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023b, code lost:
    
        if (r6 == 4) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023e, code lost:
    
        if (r6 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0240, code lost:
    
        r19.f7660k = r9;
        r10 = 16;
        r19.f7658i = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0276 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e6  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4807g() {
        int i;
        int m4820w;
        int i3;
        int m4820w2;
        int i4;
        String str;
        String str2;
        int i5;
        char c3;
        int i6;
        int i7;
        int[] iArr = this.f7662m;
        int i8 = 1;
        int i9 = this.f7663n - 1;
        int i10 = iArr[i9];
        char[] cArr = this.f7653d;
        if (i10 == 1) {
            iArr[i9] = 2;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    i = 4;
                } else if (i10 == 5) {
                    i = 4;
                } else if (i10 == 4) {
                    iArr[i9] = 5;
                    int m4820w3 = m4820w(true);
                    if (m4820w3 != 58) {
                        if (m4820w3 != 61) {
                            m4803I("Expected ':'");
                            throw null;
                        }
                        m4806f();
                        if (this.f7654e < this.f7655f || m4810m(1)) {
                            int i11 = this.f7654e;
                            if (cArr[i11] == '>') {
                                this.f7654e = i11 + 1;
                            }
                        }
                    }
                } else {
                    if (i10 != 6) {
                        if (i10 == 7) {
                            i3 = 0;
                            if (m4820w(false) == -1) {
                                this.f7658i = 17;
                                return 17;
                            }
                            m4806f();
                            this.f7654e--;
                        } else {
                            i3 = 0;
                            if (i10 == 8) {
                                throw new IllegalStateException("JsonReader is closed");
                            }
                        }
                        m4820w2 = m4820w(true);
                        if (m4820w2 != 34) {
                            this.f7658i = 9;
                            return 9;
                        }
                        if (m4820w2 == 39) {
                            m4806f();
                            this.f7658i = 8;
                            return 8;
                        }
                        if (m4820w2 == 44 || m4820w2 == 59) {
                            i4 = 1;
                        } else {
                            if (m4820w2 == 91) {
                                this.f7658i = 3;
                                return 3;
                            }
                            if (m4820w2 == 93) {
                                i4 = 1;
                                if (i10 == 1) {
                                    this.f7658i = 4;
                                    return 4;
                                }
                            } else {
                                if (m4820w2 == 123) {
                                    this.f7658i = 1;
                                    return 1;
                                }
                                int i12 = this.f7654e - 1;
                                this.f7654e = i12;
                                char c4 = cArr[i12];
                                if (c4 == 't' || c4 == 'T') {
                                    str = "true";
                                    str2 = "TRUE";
                                    i5 = 5;
                                } else if (c4 == 'f' || c4 == 'F') {
                                    str = "false";
                                    str2 = "FALSE";
                                    i5 = 6;
                                } else {
                                    if (c4 == 'n' || c4 == 'N') {
                                        str = "null";
                                        str2 = "NULL";
                                        i5 = 7;
                                    }
                                    i5 = i3;
                                    if (i5 == 0) {
                                        return i5;
                                    }
                                    int i13 = this.f7654e;
                                    int i14 = this.f7655f;
                                    int i15 = i3;
                                    int i16 = i15;
                                    int i17 = i16;
                                    boolean z2 = true;
                                    long j = 0;
                                    while (true) {
                                        if (i13 + i16 == i14) {
                                            if (i16 == cArr.length) {
                                                break;
                                            }
                                            if (!m4810m(i16 + 1)) {
                                                break;
                                            }
                                            int i18 = this.f7654e;
                                            i14 = this.f7655f;
                                            i13 = i18;
                                        }
                                        char c5 = cArr[i13 + i16];
                                        if (c5 != '+') {
                                            if (c5 == 'E' || c5 == 'e') {
                                                i6 = i14;
                                                if (i15 != 2 && i15 != 4) {
                                                    break;
                                                }
                                                i15 = 5;
                                                i16++;
                                                i14 = i6;
                                                i8 = 1;
                                            } else if (c5 == '-') {
                                                i6 = i14;
                                                if (i15 == 0) {
                                                    i15 = 1;
                                                    i17 = 1;
                                                    i16++;
                                                    i14 = i6;
                                                    i8 = 1;
                                                } else {
                                                    if (i15 != 5) {
                                                        break;
                                                    }
                                                    i15 = 6;
                                                    i16++;
                                                    i14 = i6;
                                                    i8 = 1;
                                                }
                                            } else if (c5 == '.') {
                                                i6 = i14;
                                                if (i15 != 2) {
                                                    break;
                                                }
                                                i15 = 3;
                                                i16++;
                                                i14 = i6;
                                                i8 = 1;
                                            } else {
                                                if (c5 < '0' || c5 > '9') {
                                                    break;
                                                }
                                                if (i15 == i8 || i15 == 0) {
                                                    i6 = i14;
                                                    j = -(c5 - '0');
                                                    i15 = 2;
                                                } else if (i15 != 2) {
                                                    i6 = i14;
                                                    if (i15 == 3) {
                                                        i15 = 4;
                                                    } else if (i15 == 5 || i15 == 6) {
                                                        i15 = 7;
                                                    }
                                                } else {
                                                    if (j == 0) {
                                                        break;
                                                    }
                                                    i6 = i14;
                                                    long j3 = (10 * j) - (c5 - '0');
                                                    z2 &= j > -922337203685477580L || (j == -922337203685477580L && j3 < j);
                                                    j = j3;
                                                }
                                                i16++;
                                                i14 = i6;
                                                i8 = 1;
                                            }
                                            if (i7 == 0) {
                                                return i7;
                                            }
                                            if (!m4813p(cArr[this.f7654e])) {
                                                m4803I("Expected value");
                                                throw null;
                                            }
                                            m4806f();
                                            this.f7658i = 10;
                                            return 10;
                                        }
                                        i6 = i14;
                                        if (i15 != 5) {
                                            break;
                                        }
                                        i15 = 6;
                                        i16++;
                                        i14 = i6;
                                        i8 = 1;
                                    }
                                    i7 = 0;
                                    if (i7 == 0) {
                                    }
                                }
                                int length = str.length();
                                int i19 = 1;
                                while (true) {
                                    if (i19 < length) {
                                        if ((this.f7654e + i19 >= this.f7655f && !m4810m(i19 + 1)) || ((c3 = cArr[this.f7654e + i19]) != str.charAt(i19) && c3 != str2.charAt(i19))) {
                                            break;
                                        }
                                        i19++;
                                    } else if ((this.f7654e + length >= this.f7655f && !m4810m(length + 1)) || !m4813p(cArr[this.f7654e + length])) {
                                        this.f7654e += length;
                                        this.f7658i = i5;
                                    }
                                }
                                i5 = i3;
                                if (i5 == 0) {
                                }
                            }
                        }
                        if (i10 != i4 && i10 != 2) {
                            m4803I("Unexpected value");
                            throw null;
                        }
                        m4806f();
                        this.f7654e -= i4;
                        this.f7658i = 7;
                        return 7;
                    }
                    if (this.f7652c) {
                        m4820w(true);
                        int i20 = this.f7654e;
                        this.f7654e = i20 - 1;
                        if (i20 + 4 <= this.f7655f || m4810m(5)) {
                            int i21 = this.f7654e;
                            if (cArr[i21] == ')' && cArr[i21 + 1] == ']' && cArr[i21 + 2] == '}' && cArr[i21 + 3] == '\'' && cArr[i21 + 4] == '\n') {
                                this.f7654e = i21 + 5;
                            }
                        }
                    }
                    this.f7662m[this.f7663n - 1] = 7;
                }
                iArr[i9] = i;
                if (i10 == 5 && (m4820w = m4820w(true)) != 44) {
                    if (m4820w != 59) {
                        if (m4820w == 125) {
                            this.f7658i = 2;
                            return 2;
                        }
                        m4803I("Unterminated object");
                        throw null;
                    }
                    m4806f();
                }
                int m4820w4 = m4820w(true);
                if (m4820w4 == 34) {
                    this.f7658i = 13;
                    return 13;
                }
                if (m4820w4 == 39) {
                    m4806f();
                    this.f7658i = 12;
                    return 12;
                }
                if (m4820w4 == 125) {
                    if (i10 != 5) {
                        this.f7658i = 2;
                        return 2;
                    }
                    m4803I("Expected name");
                    throw null;
                }
                m4806f();
                this.f7654e--;
                if (m4813p((char) m4820w4)) {
                    this.f7658i = 14;
                    return 14;
                }
                m4803I("Expected name");
                throw null;
            }
            int m4820w5 = m4820w(true);
            if (m4820w5 != 44) {
                if (m4820w5 != 59) {
                    if (m4820w5 == 93) {
                        this.f7658i = 4;
                        return 4;
                    }
                    m4803I("Unterminated array");
                    throw null;
                }
                m4806f();
            }
        }
        i3 = 0;
        m4820w2 = m4820w(true);
        if (m4820w2 != 34) {
        }
    }

    /* renamed from: k */
    public final void m4808k() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
        int i3 = this.f7663n;
        this.f7663n = i3 - 1;
        int[] iArr = this.f7665p;
        int i4 = i3 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f7658i = 0;
    }

    /* renamed from: l */
    public final void m4809l() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
        int i3 = this.f7663n;
        int i4 = i3 - 1;
        this.f7663n = i4;
        this.f7664o[i4] = null;
        int[] iArr = this.f7665p;
        int i5 = i3 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.f7658i = 0;
    }

    /* renamed from: m */
    public final boolean m4810m(int i) {
        int i3;
        int i4;
        int i5 = this.f7657h;
        int i6 = this.f7654e;
        this.f7657h = i5 - i6;
        int i7 = this.f7655f;
        char[] cArr = this.f7653d;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.f7655f = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.f7655f = 0;
        }
        this.f7654e = 0;
        do {
            int i9 = this.f7655f;
            int read = this.f7651b.read(cArr, i9, cArr.length - i9);
            if (read == -1) {
                return false;
            }
            i3 = this.f7655f + read;
            this.f7655f = i3;
            if (this.f7656g == 0 && (i4 = this.f7657h) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.f7654e++;
                this.f7657h = i4 + 1;
                i++;
            }
        } while (i3 < i);
        return true;
    }

    /* renamed from: n */
    public final String m4811n(boolean z2) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i3 = this.f7663n;
            if (i >= i3) {
                return sb.toString();
            }
            int i4 = this.f7662m[i];
            if (i4 == 1 || i4 == 2) {
                int i5 = this.f7665p[i];
                if (z2 && i5 > 0 && i == i3 - 1) {
                    i5--;
                }
                sb.append('[');
                sb.append(i5);
                sb.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append('.');
                String str = this.f7664o[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    /* renamed from: o */
    public final boolean m4812o() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        return (i == 2 || i == 4 || i == 17) ? false : true;
    }

    /* renamed from: p */
    public final boolean m4813p(char c3) {
        if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
            return false;
        }
        if (c3 != '#') {
            if (c3 == ',') {
                return false;
            }
            if (c3 != '/' && c3 != '=') {
                if (c3 == '{' || c3 == '}' || c3 == ':') {
                    return false;
                }
                if (c3 != ';') {
                    switch (c3) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m4806f();
        return false;
    }

    /* renamed from: q */
    public final String m4814q() {
        return " at line " + (this.f7656g + 1) + " column " + ((this.f7654e - this.f7657h) + 1) + " path " + m4811n(false);
    }

    /* renamed from: r */
    public final boolean m4815r() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 5) {
            this.f7658i = 0;
            int[] iArr = this.f7665p;
            int i3 = this.f7663n - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (i != 6) {
            throw new IllegalStateException("Expected a boolean but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
        this.f7658i = 0;
        int[] iArr2 = this.f7665p;
        int i4 = this.f7663n - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return false;
    }

    /* renamed from: s */
    public final double m4816s() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 15) {
            this.f7658i = 0;
            int[] iArr = this.f7665p;
            int i3 = this.f7663n - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f7659j;
        }
        if (i == 16) {
            this.f7661l = new String(this.f7653d, this.f7654e, this.f7660k);
            this.f7654e += this.f7660k;
        } else if (i == 8 || i == 9) {
            this.f7661l = m4822y(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.f7661l = m4795A();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
        this.f7658i = 11;
        double parseDouble = Double.parseDouble(this.f7661l);
        if (!this.f7652c && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new C2295c("JSON forbids NaN and infinities: " + parseDouble + m4814q());
        }
        this.f7661l = null;
        this.f7658i = 0;
        int[] iArr2 = this.f7665p;
        int i4 = this.f7663n - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return parseDouble;
    }

    /* renamed from: t */
    public final int m4817t() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 15) {
            long j = this.f7659j;
            int i3 = (int) j;
            if (j != i3) {
                throw new NumberFormatException("Expected an int but was " + this.f7659j + m4814q());
            }
            this.f7658i = 0;
            int[] iArr = this.f7665p;
            int i4 = this.f7663n - 1;
            iArr[i4] = iArr[i4] + 1;
            return i3;
        }
        if (i == 16) {
            this.f7661l = new String(this.f7653d, this.f7654e, this.f7660k);
            this.f7654e += this.f7660k;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                throw new IllegalStateException("Expected an int but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
            }
            if (i == 10) {
                this.f7661l = m4795A();
            } else {
                this.f7661l = m4822y(i == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f7661l);
                this.f7658i = 0;
                int[] iArr2 = this.f7665p;
                int i5 = this.f7663n - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f7658i = 11;
        double parseDouble = Double.parseDouble(this.f7661l);
        int i6 = (int) parseDouble;
        if (i6 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f7661l + m4814q());
        }
        this.f7661l = null;
        this.f7658i = 0;
        int[] iArr3 = this.f7665p;
        int i7 = this.f7663n - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    public final String toString() {
        return C2293a.class.getSimpleName() + m4814q();
    }

    /* renamed from: u */
    public final long m4818u() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 15) {
            this.f7658i = 0;
            int[] iArr = this.f7665p;
            int i3 = this.f7663n - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f7659j;
        }
        if (i == 16) {
            this.f7661l = new String(this.f7653d, this.f7654e, this.f7660k);
            this.f7654e += this.f7660k;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                throw new IllegalStateException("Expected a long but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
            }
            if (i == 10) {
                this.f7661l = m4795A();
            } else {
                this.f7661l = m4822y(i == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f7661l);
                this.f7658i = 0;
                int[] iArr2 = this.f7665p;
                int i4 = this.f7663n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f7658i = 11;
        double parseDouble = Double.parseDouble(this.f7661l);
        long j = (long) parseDouble;
        if (j != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f7661l + m4814q());
        }
        this.f7661l = null;
        this.f7658i = 0;
        int[] iArr3 = this.f7665p;
        int i5 = this.f7663n - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j;
    }

    /* renamed from: v */
    public final String m4819v() {
        String m4822y;
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 14) {
            m4822y = m4795A();
        } else if (i == 12) {
            m4822y = m4822y('\'');
        } else {
            if (i != 13) {
                throw new IllegalStateException("Expected a name but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
            }
            m4822y = m4822y('\"');
        }
        this.f7658i = 0;
        this.f7664o[this.f7663n - 1] = m4822y;
        return m4822y;
    }

    /* renamed from: w */
    public final int m4820w(boolean z2) {
        int i = this.f7654e;
        int i3 = this.f7655f;
        while (true) {
            if (i == i3) {
                this.f7654e = i;
                if (!m4810m(1)) {
                    if (!z2) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m4814q());
                }
                i = this.f7654e;
                i3 = this.f7655f;
            }
            int i4 = i + 1;
            char[] cArr = this.f7653d;
            char c3 = cArr[i];
            if (c3 == '\n') {
                this.f7656g++;
                this.f7657h = i4;
            } else if (c3 != ' ' && c3 != '\r' && c3 != '\t') {
                if (c3 == '/') {
                    this.f7654e = i4;
                    if (i4 == i3) {
                        this.f7654e = i;
                        boolean m4810m = m4810m(2);
                        this.f7654e++;
                        if (!m4810m) {
                            return c3;
                        }
                    }
                    m4806f();
                    int i5 = this.f7654e;
                    char c4 = cArr[i5];
                    if (c4 == '*') {
                        this.f7654e = i5 + 1;
                        while (true) {
                            if (this.f7654e + 2 > this.f7655f && !m4810m(2)) {
                                m4803I("Unterminated comment");
                                throw null;
                            }
                            int i6 = this.f7654e;
                            if (cArr[i6] != '\n') {
                                for (int i7 = 0; i7 < 2; i7++) {
                                    if (cArr[this.f7654e + i7] != "*/".charAt(i7)) {
                                        break;
                                    }
                                }
                                i = this.f7654e + 2;
                                i3 = this.f7655f;
                                break;
                            }
                            this.f7656g++;
                            this.f7657h = i6 + 1;
                            this.f7654e++;
                        }
                    } else {
                        if (c4 != '/') {
                            return c3;
                        }
                        this.f7654e = i5 + 1;
                        m4800F();
                        i = this.f7654e;
                        i3 = this.f7655f;
                    }
                } else {
                    if (c3 != '#') {
                        this.f7654e = i4;
                        return c3;
                    }
                    this.f7654e = i4;
                    m4806f();
                    m4800F();
                    i = this.f7654e;
                    i3 = this.f7655f;
                }
            }
            i = i4;
        }
    }

    /* renamed from: x */
    public final void m4821x() {
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i != 7) {
            throw new IllegalStateException("Expected null but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
        }
        this.f7658i = 0;
        int[] iArr = this.f7665p;
        int i3 = this.f7663n - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f7654e = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r5, r3, r2 - r3);
        r10.f7654e = r2;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m4822y(char c3) {
        char[] cArr;
        int i;
        StringBuilder sb = null;
        do {
            int i3 = this.f7654e;
            int i4 = this.f7655f;
            while (true) {
                int i5 = i4;
                int i6 = i3;
                while (true) {
                    cArr = this.f7653d;
                    if (i3 >= i5) {
                        break;
                    }
                    int i7 = i3 + 1;
                    char c4 = cArr[i3];
                    if (c4 == c3) {
                        this.f7654e = i7;
                        int i8 = (i7 - i6) - 1;
                        if (sb == null) {
                            return new String(cArr, i6, i8);
                        }
                        sb.append(cArr, i6, i8);
                        return sb.toString();
                    }
                    if (c4 == '\\') {
                        break;
                    }
                    if (c4 == '\n') {
                        this.f7656g++;
                        this.f7657h = i7;
                    }
                    i3 = i7;
                }
                sb.append(cArr, i6, i);
                sb.append(m4798D());
                i3 = this.f7654e;
                i4 = this.f7655f;
            }
        } while (m4810m(1));
        m4803I("Unterminated string");
        throw null;
    }

    /* renamed from: z */
    public final String m4823z() {
        String str;
        int i = this.f7658i;
        if (i == 0) {
            i = m4807g();
        }
        if (i == 10) {
            str = m4795A();
        } else if (i == 8) {
            str = m4822y('\'');
        } else if (i == 9) {
            str = m4822y('\"');
        } else if (i == 11) {
            str = this.f7661l;
            this.f7661l = null;
        } else if (i == 15) {
            str = Long.toString(this.f7659j);
        } else {
            if (i != 16) {
                throw new IllegalStateException("Expected a string but was " + AbstractC2059a.m4323g(m4796B()) + m4814q());
            }
            str = new String(this.f7653d, this.f7654e, this.f7660k);
            this.f7654e += this.f7660k;
        }
        this.f7658i = 0;
        int[] iArr = this.f7665p;
        int i3 = this.f7663n - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }
}
