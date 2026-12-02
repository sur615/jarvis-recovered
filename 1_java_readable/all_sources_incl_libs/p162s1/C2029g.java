package p162s1;

import androidx.room.RoomSQLiteQuery;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p010C1.AbstractC0087a;
import p151p1.AbstractC1937f;
import p151p1.AbstractC1947p;
import p151p1.C1936e;
import p151p1.C1938g;
import p151p1.C1939h;
import p151p1.C1940i;
import p151p1.C1941j;
import p159r1.C1983i;
import p159r1.C1984j;
import p159r1.C1985k;
import p159r1.C1986l;
import p164t.AbstractC2059a;
import p168u.AbstractC2179e;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.g */
/* loaded from: classes.dex */
public final class C2029g extends AbstractC1947p {

    /* renamed from: b */
    public static final C2028f f6789b = new C2028f(new C2029g(0), 0);

    /* renamed from: a */
    public final /* synthetic */ int f6790a;

    public /* synthetic */ C2029g(int i) {
        this.f6790a = i;
    }

    /* renamed from: c */
    public static AbstractC1937f m4263c(C2293a c2293a, int i) {
        int m4564a = AbstractC2179e.m4564a(i);
        if (m4564a == 5) {
            return new C1941j(c2293a.m4823z());
        }
        if (m4564a == 6) {
            return new C1941j(new C1983i(c2293a.m4823z()));
        }
        if (m4564a == 7) {
            return new C1941j(Boolean.valueOf(c2293a.m4815r()));
        }
        if (m4564a != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(AbstractC2059a.m4323g(i)));
        }
        c2293a.m4821x();
        return C1939h.f6608b;
    }

    /* renamed from: d */
    public static void m4264d(C2294b c2294b, AbstractC1937f abstractC1937f) {
        if (abstractC1937f == null || (abstractC1937f instanceof C1939h)) {
            c2294b.m4832o();
            return;
        }
        boolean z2 = abstractC1937f instanceof C1941j;
        if (z2) {
            if (!z2) {
                throw new IllegalStateException("Not a JSON Primitive: " + abstractC1937f);
            }
            C1941j c1941j = (C1941j) abstractC1937f;
            Serializable serializable = c1941j.f6610b;
            if (serializable instanceof Number) {
                c2294b.m4837t(c1941j.m4191f());
                return;
            } else if (serializable instanceof Boolean) {
                c2294b.m4839v(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(c1941j.m4192g()));
                return;
            } else {
                c2294b.m4838u(c1941j.m4192g());
                return;
            }
        }
        boolean z3 = abstractC1937f instanceof C1936e;
        if (z3) {
            c2294b.m4825b();
            if (!z3) {
                throw new IllegalStateException("Not a JSON Array: " + abstractC1937f);
            }
            Iterator it = ((C1936e) abstractC1937f).f6607b.iterator();
            while (it.hasNext()) {
                m4264d(c2294b, (AbstractC1937f) it.next());
            }
            c2294b.m4828k();
            return;
        }
        boolean z4 = abstractC1937f instanceof C1940i;
        if (!z4) {
            throw new IllegalArgumentException("Couldn't write " + abstractC1937f.getClass());
        }
        c2294b.m4826f();
        if (!z4) {
            throw new IllegalStateException("Not a JSON Object: " + abstractC1937f);
        }
        Iterator it2 = ((C1985k) ((C1940i) abstractC1937f).f6609b.entrySet()).iterator();
        while (((C1984j) it2).hasNext()) {
            C1986l m4218b = ((C1984j) it2).m4218b();
            c2294b.m4830m((String) m4218b.getKey());
            m4264d(c2294b, (AbstractC1937f) m4218b.getValue());
        }
        c2294b.m4829l();
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        AbstractC1937f c1936e;
        AbstractC1937f c1936e2;
        boolean z2;
        switch (this.f6790a) {
            case 0:
                int m4796B = c2293a.m4796B();
                int m4564a = AbstractC2179e.m4564a(m4796B);
                if (m4564a == 5 || m4564a == 6) {
                    return new C1983i(c2293a.m4823z());
                }
                if (m4564a == 8) {
                    c2293a.m4821x();
                    return null;
                }
                throw new C1938g("Expecting number, got: " + AbstractC2059a.m4323g(m4796B) + "; at path " + c2293a.m4811n(false));
            case 1:
                ArrayList arrayList = new ArrayList();
                c2293a.m4804a();
                while (c2293a.m4812o()) {
                    try {
                        arrayList.add(Integer.valueOf(c2293a.m4817t()));
                    } catch (NumberFormatException e) {
                        throw new C1938g(e);
                    }
                }
                c2293a.m4808k();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 2:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                try {
                    return Long.valueOf(c2293a.m4818u());
                } catch (NumberFormatException e3) {
                    throw new C1938g(e3);
                }
            case 3:
                if (c2293a.m4796B() != 9) {
                    return Float.valueOf((float) c2293a.m4816s());
                }
                c2293a.m4821x();
                return null;
            case 4:
                if (c2293a.m4796B() != 9) {
                    return Double.valueOf(c2293a.m4816s());
                }
                c2293a.m4821x();
                return null;
            case 5:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z = c2293a.m4823z();
                if (m4823z.length() == 1) {
                    return Character.valueOf(m4823z.charAt(0));
                }
                StringBuilder m246s = AbstractC0087a.m246s("Expecting character, got: ", m4823z, "; at ");
                m246s.append(c2293a.m4811n(true));
                throw new C1938g(m246s.toString());
            case 6:
                int m4796B2 = c2293a.m4796B();
                if (m4796B2 != 9) {
                    return m4796B2 == 8 ? Boolean.toString(c2293a.m4815r()) : c2293a.m4823z();
                }
                c2293a.m4821x();
                return null;
            case Platform.AIX /* 7 */:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z2 = c2293a.m4823z();
                try {
                    return new BigDecimal(m4823z2);
                } catch (NumberFormatException e4) {
                    StringBuilder m246s2 = AbstractC0087a.m246s("Failed parsing '", m4823z2, "' as BigDecimal; at path ");
                    m246s2.append(c2293a.m4811n(true));
                    throw new C1938g(m246s2.toString(), e4);
                }
            case Platform.ANDROID /* 8 */:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z3 = c2293a.m4823z();
                try {
                    return new BigInteger(m4823z3);
                } catch (NumberFormatException e5) {
                    StringBuilder m246s3 = AbstractC0087a.m246s("Failed parsing '", m4823z3, "' as BigInteger; at path ");
                    m246s3.append(c2293a.m4811n(true));
                    throw new C1938g(m246s3.toString(), e5);
                }
            case Platform.GNU /* 9 */:
                if (c2293a.m4796B() != 9) {
                    return new C1983i(c2293a.m4823z());
                }
                c2293a.m4821x();
                return null;
            case 10:
                if (c2293a.m4796B() != 9) {
                    return new StringBuilder(c2293a.m4823z());
                }
                c2293a.m4821x();
                return null;
            case Platform.NETBSD /* 11 */:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 12:
                if (c2293a.m4796B() != 9) {
                    return new StringBuffer(c2293a.m4823z());
                }
                c2293a.m4821x();
                return null;
            case 13:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z4 = c2293a.m4823z();
                if ("null".equals(m4823z4)) {
                    return null;
                }
                return new URL(m4823z4);
            case 14:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                try {
                    String m4823z5 = c2293a.m4823z();
                    if ("null".equals(m4823z5)) {
                        return null;
                    }
                    return new URI(m4823z5);
                } catch (URISyntaxException e6) {
                    throw new C1938g(e6);
                }
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                if (c2293a.m4796B() != 9) {
                    return InetAddress.getByName(c2293a.m4823z());
                }
                c2293a.m4821x();
                return null;
            case DLLCallback.DLL_FPTRS /* 16 */:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z6 = c2293a.m4823z();
                try {
                    return UUID.fromString(m4823z6);
                } catch (IllegalArgumentException e7) {
                    StringBuilder m246s4 = AbstractC0087a.m246s("Failed parsing '", m4823z6, "' as UUID; at path ");
                    m246s4.append(c2293a.m4811n(true));
                    throw new C1938g(m246s4.toString(), e7);
                }
            case 17:
                String m4823z7 = c2293a.m4823z();
                try {
                    return Currency.getInstance(m4823z7);
                } catch (IllegalArgumentException e8) {
                    StringBuilder m246s5 = AbstractC0087a.m246s("Failed parsing '", m4823z7, "' as Currency; at path ");
                    m246s5.append(c2293a.m4811n(true));
                    throw new C1938g(m246s5.toString(), e8);
                }
            case 18:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                c2293a.m4805b();
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (c2293a.m4796B() != 4) {
                    String m4819v = c2293a.m4819v();
                    int m4817t = c2293a.m4817t();
                    if ("year".equals(m4819v)) {
                        i3 = m4817t;
                    } else if ("month".equals(m4819v)) {
                        i4 = m4817t;
                    } else if ("dayOfMonth".equals(m4819v)) {
                        i5 = m4817t;
                    } else if ("hourOfDay".equals(m4819v)) {
                        i6 = m4817t;
                    } else if ("minute".equals(m4819v)) {
                        i7 = m4817t;
                    } else if ("second".equals(m4819v)) {
                        i8 = m4817t;
                    }
                }
                c2293a.m4809l();
                return new GregorianCalendar(i3, i4, i5, i6, i7, i8);
            case 19:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c2293a.m4823z(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (nextToken2 == null && nextToken3 == null) ? new Locale(nextToken) : nextToken3 == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, nextToken3);
            case 20:
                int m4796B3 = c2293a.m4796B();
                int m4564a2 = AbstractC2179e.m4564a(m4796B3);
                if (m4564a2 == 0) {
                    c2293a.m4804a();
                    c1936e = new C1936e();
                } else if (m4564a2 != 2) {
                    c1936e = null;
                } else {
                    c2293a.m4805b();
                    c1936e = new C1940i();
                }
                if (c1936e == null) {
                    return m4263c(c2293a, m4796B3);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (c2293a.m4812o()) {
                        String m4819v2 = c1936e instanceof C1940i ? c2293a.m4819v() : null;
                        int m4796B4 = c2293a.m4796B();
                        int m4564a3 = AbstractC2179e.m4564a(m4796B4);
                        if (m4564a3 == 0) {
                            c2293a.m4804a();
                            c1936e2 = new C1936e();
                        } else if (m4564a3 != 2) {
                            c1936e2 = null;
                        } else {
                            c2293a.m4805b();
                            c1936e2 = new C1940i();
                        }
                        boolean z3 = c1936e2 != null;
                        if (c1936e2 == null) {
                            c1936e2 = m4263c(c2293a, m4796B4);
                        }
                        if (c1936e instanceof C1936e) {
                            ((C1936e) c1936e).f6607b.add(c1936e2);
                        } else {
                            ((C1940i) c1936e).f6609b.put(m4819v2, c1936e2);
                        }
                        if (z3) {
                            arrayDeque.addLast(c1936e);
                            c1936e = c1936e2;
                        }
                    } else {
                        if (c1936e instanceof C1936e) {
                            c2293a.m4808k();
                        } else {
                            c2293a.m4809l();
                        }
                        if (arrayDeque.isEmpty()) {
                            return c1936e;
                        }
                        c1936e = (AbstractC1937f) arrayDeque.removeLast();
                    }
                }
            case 21:
                BitSet bitSet = new BitSet();
                c2293a.m4804a();
                int m4796B5 = c2293a.m4796B();
                int i9 = 0;
                while (m4796B5 != 2) {
                    int m4564a4 = AbstractC2179e.m4564a(m4796B5);
                    if (m4564a4 == 5 || m4564a4 == 6) {
                        int m4817t2 = c2293a.m4817t();
                        if (m4817t2 == 0) {
                            z2 = false;
                        } else {
                            if (m4817t2 != 1) {
                                StringBuilder m245r = AbstractC0087a.m245r(m4817t2, "Invalid bitset value ", ", expected 0 or 1; at path ");
                                m245r.append(c2293a.m4811n(true));
                                throw new C1938g(m245r.toString());
                            }
                            z2 = true;
                        }
                    } else {
                        if (m4564a4 != 7) {
                            throw new C1938g("Invalid bitset value type: " + AbstractC2059a.m4323g(m4796B5) + "; at path " + c2293a.m4811n(false));
                        }
                        z2 = c2293a.m4815r();
                    }
                    if (z2) {
                        bitSet.set(i9);
                    }
                    i9++;
                    m4796B5 = c2293a.m4796B();
                }
                c2293a.m4808k();
                return bitSet;
            case 22:
                int m4796B6 = c2293a.m4796B();
                if (m4796B6 != 9) {
                    return m4796B6 == 6 ? Boolean.valueOf(Boolean.parseBoolean(c2293a.m4823z())) : Boolean.valueOf(c2293a.m4815r());
                }
                c2293a.m4821x();
                return null;
            case 23:
                if (c2293a.m4796B() != 9) {
                    return Boolean.valueOf(c2293a.m4823z());
                }
                c2293a.m4821x();
                return null;
            case 24:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                try {
                    int m4817t3 = c2293a.m4817t();
                    if (m4817t3 <= 255 && m4817t3 >= -128) {
                        return Byte.valueOf((byte) m4817t3);
                    }
                    StringBuilder m245r2 = AbstractC0087a.m245r(m4817t3, "Lossy conversion from ", " to byte; at path ");
                    m245r2.append(c2293a.m4811n(true));
                    throw new C1938g(m245r2.toString());
                } catch (NumberFormatException e9) {
                    throw new C1938g(e9);
                }
            case 25:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                try {
                    int m4817t4 = c2293a.m4817t();
                    if (m4817t4 <= 65535 && m4817t4 >= -32768) {
                        return Short.valueOf((short) m4817t4);
                    }
                    StringBuilder m245r3 = AbstractC0087a.m245r(m4817t4, "Lossy conversion from ", " to short; at path ");
                    m245r3.append(c2293a.m4811n(true));
                    throw new C1938g(m245r3.toString());
                } catch (NumberFormatException e10) {
                    throw new C1938g(e10);
                }
            case 26:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                try {
                    return Integer.valueOf(c2293a.m4817t());
                } catch (NumberFormatException e11) {
                    throw new C1938g(e11);
                }
            case 27:
                try {
                    return new AtomicInteger(c2293a.m4817t());
                } catch (NumberFormatException e12) {
                    throw new C1938g(e12);
                }
            default:
                return new AtomicBoolean(c2293a.m4815r());
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        switch (this.f6790a) {
            case 0:
                c2294b.m4837t((Number) obj);
                return;
            case 1:
                c2294b.m4825b();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i = 0; i < length; i++) {
                    c2294b.m4836s(r6.get(i));
                }
                c2294b.m4828k();
                return;
            case 2:
                Number number = (Number) obj;
                if (number == null) {
                    c2294b.m4832o();
                    return;
                } else {
                    c2294b.m4836s(number.longValue());
                    return;
                }
            case 3:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    c2294b.m4832o();
                    return;
                }
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(number2.floatValue());
                }
                c2294b.m4837t(number2);
                return;
            case 4:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    c2294b.m4832o();
                    return;
                } else {
                    c2294b.m4835r(number3.doubleValue());
                    return;
                }
            case 5:
                Character ch = (Character) obj;
                c2294b.m4838u(ch == null ? null : String.valueOf(ch));
                return;
            case 6:
                c2294b.m4838u((String) obj);
                return;
            case Platform.AIX /* 7 */:
                c2294b.m4837t((BigDecimal) obj);
                return;
            case Platform.ANDROID /* 8 */:
                c2294b.m4837t((BigInteger) obj);
                return;
            case Platform.GNU /* 9 */:
                c2294b.m4837t((C1983i) obj);
                return;
            case 10:
                StringBuilder sb = (StringBuilder) obj;
                c2294b.m4838u(sb == null ? null : sb.toString());
                return;
            case Platform.NETBSD /* 11 */:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 12:
                StringBuffer stringBuffer = (StringBuffer) obj;
                c2294b.m4838u(stringBuffer == null ? null : stringBuffer.toString());
                return;
            case 13:
                URL url = (URL) obj;
                c2294b.m4838u(url == null ? null : url.toExternalForm());
                return;
            case 14:
                URI uri = (URI) obj;
                c2294b.m4838u(uri == null ? null : uri.toASCIIString());
                return;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                InetAddress inetAddress = (InetAddress) obj;
                c2294b.m4838u(inetAddress == null ? null : inetAddress.getHostAddress());
                return;
            case DLLCallback.DLL_FPTRS /* 16 */:
                UUID uuid = (UUID) obj;
                c2294b.m4838u(uuid == null ? null : uuid.toString());
                return;
            case 17:
                c2294b.m4838u(((Currency) obj).getCurrencyCode());
                return;
            case 18:
                if (((Calendar) obj) == null) {
                    c2294b.m4832o();
                    return;
                }
                c2294b.m4826f();
                c2294b.m4830m("year");
                c2294b.m4836s(r6.get(1));
                c2294b.m4830m("month");
                c2294b.m4836s(r6.get(2));
                c2294b.m4830m("dayOfMonth");
                c2294b.m4836s(r6.get(5));
                c2294b.m4830m("hourOfDay");
                c2294b.m4836s(r6.get(11));
                c2294b.m4830m("minute");
                c2294b.m4836s(r6.get(12));
                c2294b.m4830m("second");
                c2294b.m4836s(r6.get(13));
                c2294b.m4829l();
                return;
            case 19:
                Locale locale = (Locale) obj;
                c2294b.m4838u(locale == null ? null : locale.toString());
                return;
            case 20:
                m4264d(c2294b, (AbstractC1937f) obj);
                return;
            case 21:
                BitSet bitSet = (BitSet) obj;
                c2294b.m4825b();
                int length2 = bitSet.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    c2294b.m4836s(bitSet.get(i3) ? 1L : 0L);
                }
                c2294b.m4828k();
                return;
            case 22:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    c2294b.m4832o();
                    return;
                }
                c2294b.m4840w();
                c2294b.m4824a();
                c2294b.f7669b.write(bool.booleanValue() ? "true" : "false");
                return;
            case 23:
                Boolean bool2 = (Boolean) obj;
                c2294b.m4838u(bool2 == null ? "null" : bool2.toString());
                return;
            case 24:
                if (((Number) obj) == null) {
                    c2294b.m4832o();
                    return;
                } else {
                    c2294b.m4836s(r6.byteValue());
                    return;
                }
            case 25:
                if (((Number) obj) == null) {
                    c2294b.m4832o();
                    return;
                } else {
                    c2294b.m4836s(r6.shortValue());
                    return;
                }
            case 26:
                if (((Number) obj) == null) {
                    c2294b.m4832o();
                    return;
                } else {
                    c2294b.m4836s(r6.intValue());
                    return;
                }
            case 27:
                c2294b.m4836s(((AtomicInteger) obj).get());
                return;
            default:
                c2294b.m4839v(((AtomicBoolean) obj).get());
                return;
        }
    }
}
