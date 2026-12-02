package p054O2;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p040K2.AbstractC0407d;
import p088Y1.C0938r;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2047h;

/* renamed from: O2.c */
/* loaded from: classes.dex */
public final class C0504c implements HostnameVerifier {

    /* renamed from: a */
    public static final C0504c f1902a = new C0504c();

    /* renamed from: a */
    public static List m1129a(X509Certificate x509Certificate, int i) {
        Object obj;
        C0938r c0938r = C0938r.f3124b;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return c0938r;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && AbstractC1547i.m3501a(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return c0938r;
        }
    }

    /* renamed from: b */
    public static boolean m1130b(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(length2, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder m245r = AbstractC0087a.m245r(length2, "endIndex > string.length: ", " > ");
            m245r.append(str.length());
            throw new IllegalArgumentException(m245r.toString().toString());
        }
        long j = 0;
        int i3 = 0;
        while (i3 < length2) {
            char charAt = str.charAt(i3);
            if (charAt < 128) {
                j++;
            } else {
                if (charAt < 2048) {
                    i = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i = 3;
                } else {
                    int i4 = i3 + 1;
                    char charAt2 = i4 < length2 ? str.charAt(i4) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j++;
                        i3 = i4;
                    } else {
                        j += 4;
                        i3 += 2;
                    }
                }
                j += i;
            }
            i3++;
        }
        return length == ((int) j);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:1: B:23:0x0068->B:54:?, LOOP_END, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1131c(String str, X509Certificate x509Certificate) {
        boolean z2;
        int length;
        AbstractC1547i.m3505e("host", str);
        byte[] bArr = AbstractC0170c.f640a;
        C2047h c2047h = AbstractC0170c.f645f;
        c2047h.getClass();
        if (c2047h.f6872b.matcher(str).matches()) {
            String m887p0 = AbstractC0407d.m887p0(str);
            List m1129a = m1129a(x509Certificate, 7);
            if (!m1129a.isEmpty()) {
                Iterator it = m1129a.iterator();
                while (it.hasNext()) {
                    if (AbstractC1547i.m3501a(m887p0, AbstractC0407d.m887p0((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (m1130b(str)) {
                Locale locale = Locale.US;
                str = AbstractC0087a.m244q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            }
            List<String> m1129a2 = m1129a(x509Certificate, 2);
            if (!m1129a2.isEmpty()) {
                for (String str2 : m1129a2) {
                    if (str.length() != 0 && !AbstractC2057r.m4312D0(str, ".", false) && !AbstractC2057r.m4315y0(str, "..") && str2 != null && str2.length() != 0 && !AbstractC2057r.m4312D0(str2, ".", false) && !AbstractC2057r.m4315y0(str2, "..")) {
                        String concat = !AbstractC2057r.m4315y0(str, ".") ? str.concat(".") : str;
                        if (!AbstractC2057r.m4315y0(str2, ".")) {
                            str2 = str2.concat(".");
                        }
                        if (m1130b(str2)) {
                            Locale locale2 = Locale.US;
                            str2 = AbstractC0087a.m244q(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (!AbstractC2049j.m4276G0(str2, "*", false)) {
                            z2 = AbstractC1547i.m3501a(concat, str2);
                        } else if (AbstractC2057r.m4312D0(str2, "*.", false) && AbstractC2049j.m4283N0(str2, '*', 1, false, 4) == -1 && concat.length() >= str2.length() && !"*.".equals(str2)) {
                            String substring = str2.substring(1);
                            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring);
                            if (AbstractC2057r.m4315y0(concat, substring) && ((length = concat.length() - substring.length()) <= 0 || AbstractC2049j.m4288S0(concat, '.', length - 1, 4) == -1)) {
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            return true;
                        }
                    }
                    z2 = false;
                    if (!z2) {
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        AbstractC1547i.m3505e("host", str);
        AbstractC1547i.m3505e("session", sSLSession);
        if (!m1130b(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
            return m1131c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
