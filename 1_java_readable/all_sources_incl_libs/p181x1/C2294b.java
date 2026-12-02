package p181x1;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* renamed from: x1.b */
/* loaded from: classes.dex */
public class C2294b implements Closeable, Flushable {

    /* renamed from: j */
    public static final Pattern f7666j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k */
    public static final String[] f7667k = new String[128];

    /* renamed from: l */
    public static final String[] f7668l;

    /* renamed from: b */
    public final Writer f7669b;

    /* renamed from: c */
    public int[] f7670c;

    /* renamed from: d */
    public int f7671d;

    /* renamed from: e */
    public final String f7672e;

    /* renamed from: f */
    public boolean f7673f;

    /* renamed from: g */
    public boolean f7674g;

    /* renamed from: h */
    public String f7675h;

    /* renamed from: i */
    public boolean f7676i;

    static {
        for (int i = 0; i <= 31; i++) {
            f7667k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f7667k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f7668l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C2294b(Writer writer) {
        int[] iArr = new int[32];
        this.f7670c = iArr;
        this.f7671d = 0;
        if (iArr.length == 0) {
            this.f7670c = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f7670c;
        int i = this.f7671d;
        this.f7671d = i + 1;
        iArr2[i] = 6;
        this.f7672e = ":";
        this.f7676i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f7669b = writer;
    }

    /* renamed from: a */
    public final void m4824a() {
        int m4833p = m4833p();
        if (m4833p == 1) {
            this.f7670c[this.f7671d - 1] = 2;
            m4831n();
            return;
        }
        Writer writer = this.f7669b;
        if (m4833p == 2) {
            writer.append(',');
            m4831n();
        } else {
            if (m4833p == 4) {
                writer.append((CharSequence) this.f7672e);
                this.f7670c[this.f7671d - 1] = 5;
                return;
            }
            if (m4833p != 6) {
                if (m4833p != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f7673f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f7670c[this.f7671d - 1] = 7;
        }
    }

    /* renamed from: b */
    public void m4825b() {
        m4840w();
        m4824a();
        int i = this.f7671d;
        int[] iArr = this.f7670c;
        if (i == iArr.length) {
            this.f7670c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.f7670c;
        int i3 = this.f7671d;
        this.f7671d = i3 + 1;
        iArr2[i3] = 1;
        this.f7669b.write(91);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7669b.close();
        int i = this.f7671d;
        if (i > 1 || (i == 1 && this.f7670c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7671d = 0;
    }

    /* renamed from: f */
    public void m4826f() {
        m4840w();
        m4824a();
        int i = this.f7671d;
        int[] iArr = this.f7670c;
        if (i == iArr.length) {
            this.f7670c = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.f7670c;
        int i3 = this.f7671d;
        this.f7671d = i3 + 1;
        iArr2[i3] = 3;
        this.f7669b.write(123);
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f7671d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f7669b.flush();
    }

    /* renamed from: g */
    public final void m4827g(int i, int i3, char c3) {
        int m4833p = m4833p();
        if (m4833p != i3 && m4833p != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7675h != null) {
            throw new IllegalStateException("Dangling name: " + this.f7675h);
        }
        this.f7671d--;
        if (m4833p == i3) {
            m4831n();
        }
        this.f7669b.write(c3);
    }

    /* renamed from: k */
    public void m4828k() {
        m4827g(1, 2, ']');
    }

    /* renamed from: l */
    public void m4829l() {
        m4827g(3, 5, '}');
    }

    /* renamed from: m */
    public void m4830m(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f7675h != null) {
            throw new IllegalStateException();
        }
        if (this.f7671d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f7675h = str;
    }

    /* renamed from: n */
    public final void m4831n() {
    }

    /* renamed from: o */
    public C2294b m4832o() {
        if (this.f7675h != null) {
            if (!this.f7676i) {
                this.f7675h = null;
                return this;
            }
            m4840w();
        }
        m4824a();
        this.f7669b.write("null");
        return this;
    }

    /* renamed from: p */
    public final int m4833p() {
        int i = this.f7671d;
        if (i != 0) {
            return this.f7670c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4834q(String str) {
        int i;
        String str2;
        String[] strArr = this.f7674g ? f7668l : f7667k;
        Writer writer = this.f7669b;
        writer.write(34);
        int length = str.length();
        int i3 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i = str2 == null ? i + 1 : 0;
                if (i3 < i) {
                    writer.write(str, i3, i - i3);
                }
                writer.write(str2);
                i3 = i + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i) {
                }
                writer.write(str2);
                i3 = i + 1;
            }
        }
        if (i3 < length) {
            writer.write(str, i3, length - i3);
        }
        writer.write(34);
    }

    /* renamed from: r */
    public void m4835r(double d3) {
        m4840w();
        if (this.f7673f || !(Double.isNaN(d3) || Double.isInfinite(d3))) {
            m4824a();
            this.f7669b.append((CharSequence) Double.toString(d3));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d3);
        }
    }

    /* renamed from: s */
    public void m4836s(long j) {
        m4840w();
        m4824a();
        this.f7669b.write(Long.toString(j));
    }

    /* renamed from: t */
    public void m4837t(Number number) {
        if (number == null) {
            m4832o();
            return;
        }
        m4840w();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f7666j.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f7673f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        m4824a();
        this.f7669b.append((CharSequence) obj);
    }

    /* renamed from: u */
    public void m4838u(String str) {
        if (str == null) {
            m4832o();
            return;
        }
        m4840w();
        m4824a();
        m4834q(str);
    }

    /* renamed from: v */
    public void m4839v(boolean z2) {
        m4840w();
        m4824a();
        this.f7669b.write(z2 ? "true" : "false");
    }

    /* renamed from: w */
    public final void m4840w() {
        if (this.f7675h != null) {
            int m4833p = m4833p();
            if (m4833p == 5) {
                this.f7669b.write(44);
            } else if (m4833p != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m4831n();
            this.f7670c[this.f7671d - 1] = 4;
            m4834q(this.f7675h);
            this.f7675h = null;
        }
    }
}
