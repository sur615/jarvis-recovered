package p015D2;

import androidx.room.RoomSQLiteQuery;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p084X0.InterfaceC0877A;
import p094a1.AbstractC0983b;
import p094a1.C0996o;
import p098b1.C1151j;
import p098b1.C1152k;
import p098b1.C1155n;
import p098b1.C1158q;
import p098b1.C1160s;
import p098b1.C1164w;
import p122h1.C1465o;
import p125i1.AbstractC1478f;
import p125i1.AbstractC1484l;
import p125i1.C1476d;
import p125i1.C1477e;
import p125i1.C1483k;
import p135l0.C1606d;
import p140m1.C1689B;
import p140m1.C1697J;
import p140m1.C1704Q;
import p140m1.C1715b;
import p140m1.C1747r;
import p140m1.C1754u0;
import p140m1.C1758x;
import p140m1.EnumC1748r0;
import p165t0.AbstractC2085l;
import p165t0.InterfaceC2083j;
import p165t0.InterfaceC2084k;

/* renamed from: D2.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0168a implements InterfaceC0877A, InterfaceC2084k {

    /* renamed from: f */
    public final /* synthetic */ int f637f;

    public /* synthetic */ C0168a(int i) {
        this.f637f = i;
    }

    @Override // p165t0.InterfaceC2084k
    /* renamed from: a */
    public void mo362a(InterfaceC2083j interfaceC2083j, AbstractC2085l abstractC2085l) {
        switch (this.f637f) {
            case 13:
                interfaceC2083j.mo4364b(abstractC2085l);
                break;
            case 14:
                interfaceC2083j.mo4336a(abstractC2085l);
                break;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                interfaceC2083j.mo4337c(abstractC2085l);
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                interfaceC2083j.mo4338d();
                break;
            default:
                interfaceC2083j.mo4339e();
                break;
        }
    }

    /* renamed from: b */
    public AbstractC0983b m363b(C1465o c1465o) {
        C1151j c1151j;
        C1151j c1151j2;
        switch (this.f637f) {
            case 4:
                C0996o c0996o = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
                }
                try {
                    C1747r m3963F = C1747r.m3963F((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3963F.m3968D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C1151j c1151j3 = C1151j.f3952e;
                    int size = m3963F.m3966B().size();
                    if (size != 16 && size != 24 && size != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                    }
                    int m3986A = m3963F.m3967C().m3986A();
                    if (m3986A != 12 && m3986A != 16) {
                        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(m3986A)));
                    }
                    EnumC1748r0 enumC1748r0 = (EnumC1748r0) c1465o.f5397e;
                    int ordinal = enumC1748r0.ordinal();
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r0.m3970b());
                                }
                            }
                        }
                        c1151j3 = C1151j.f3951d;
                    } else {
                        c1151j3 = C1151j.f3950c;
                    }
                    C1152k c1152k = new C1152k(size, m3986A, 16, c1151j3);
                    C0247h c0247h = new C0247h(7);
                    c0247h.f886c = null;
                    c0247h.f887d = null;
                    c0247h.f885b = c1152k;
                    c0247h.f886c = C1606d.m3637o(m3963F.m3966B().m2850j(), c0996o);
                    c0247h.f887d = (Integer) c1465o.f5398f;
                    return c0247h.m594c();
                } catch (C1231F unused) {
                    throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                }
            case 5:
                C0996o c0996o2 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
                }
                try {
                    C1758x m3990D = C1758x.m3990D((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3990D.m3994B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C1151j c1151j4 = C1151j.f3955h;
                    int size2 = m3990D.m3993A().size();
                    if (size2 != 16 && size2 != 24 && size2 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size2)));
                    }
                    EnumC1748r0 enumC1748r02 = (EnumC1748r0) c1465o.f5397e;
                    int ordinal2 = enumC1748r02.ordinal();
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                if (ordinal2 != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r02.m3970b());
                                }
                            }
                        }
                        c1151j4 = C1151j.f3954g;
                    } else {
                        c1151j4 = C1151j.f3953f;
                    }
                    C1155n c1155n = new C1155n(size2, 12, 16, c1151j4);
                    C0247h c0247h2 = new C0247h(8);
                    c0247h2.f886c = null;
                    c0247h2.f887d = null;
                    c0247h2.f885b = c1155n;
                    c0247h2.f886c = C1606d.m3637o(m3990D.m3993A().m2850j(), c0996o2);
                    c0247h2.f887d = (Integer) c1465o.f5398f;
                    return c0247h2.m595d();
                } catch (C1231F unused2) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 6:
                C0996o c0996o3 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
                }
                try {
                    C1689B m3790D = C1689B.m3790D((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3790D.m3794B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C1151j c1151j5 = C1151j.f3958k;
                    int size3 = m3790D.m3793A().size();
                    if (size3 != 16 && size3 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(size3)));
                    }
                    EnumC1748r0 enumC1748r03 = (EnumC1748r0) c1465o.f5397e;
                    int ordinal3 = enumC1748r03.ordinal();
                    if (ordinal3 != 1) {
                        if (ordinal3 != 2) {
                            if (ordinal3 != 3) {
                                if (ordinal3 != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r03.m3970b());
                                }
                            }
                        }
                        c1151j5 = C1151j.f3957j;
                    } else {
                        c1151j5 = C1151j.f3956i;
                    }
                    C1158q c1158q = new C1158q(size3, c1151j5);
                    C0247h c0247h3 = new C0247h(9);
                    c0247h3.f886c = null;
                    c0247h3.f887d = null;
                    c0247h3.f885b = c1158q;
                    c0247h3.f886c = C1606d.m3637o(m3790D.m3793A().m2850j(), c0996o3);
                    c0247h3.f887d = (Integer) c1465o.f5398f;
                    return c0247h3.m596e();
                } catch (C1231F unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            case Platform.AIX /* 7 */:
                C0996o c0996o4 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    C1697J m3810D = C1697J.m3810D((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3810D.m3814B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    EnumC1748r0 enumC1748r04 = (EnumC1748r0) c1465o.f5397e;
                    int ordinal4 = enumC1748r04.ordinal();
                    if (ordinal4 != 1) {
                        if (ordinal4 != 2) {
                            if (ordinal4 == 3) {
                                c1151j = C1151j.f3961n;
                            } else if (ordinal4 != 4) {
                                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r04.m3970b());
                            }
                        }
                        c1151j = C1151j.f3960m;
                    } else {
                        c1151j = C1151j.f3959l;
                    }
                    return C1160s.m2505b(c1151j, C1606d.m3637o(m3810D.m3813A().m2850j(), c0996o4), (Integer) c1465o.f5398f);
                } catch (C1231F unused4) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
            case Platform.ANDROID /* 8 */:
                C0996o c0996o5 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    C1754u0 m3978D = C1754u0.m3978D((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3978D.m3982B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    EnumC1748r0 enumC1748r05 = (EnumC1748r0) c1465o.f5397e;
                    int ordinal5 = enumC1748r05.ordinal();
                    if (ordinal5 != 1) {
                        if (ordinal5 != 2) {
                            if (ordinal5 == 3) {
                                c1151j2 = C1151j.f3964q;
                            } else if (ordinal5 != 4) {
                                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r05.m3970b());
                            }
                        }
                        c1151j2 = C1151j.f3963p;
                    } else {
                        c1151j2 = C1151j.f3962o;
                    }
                    return C1164w.m2506b(c1151j2, C1606d.m3637o(m3978D.m3981A().m2850j(), c0996o5), (Integer) c1465o.f5398f);
                } catch (C1231F unused5) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                }
            case Platform.GNU /* 9 */:
            default:
                C0996o c0996o6 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    C1704Q m3826G = C1704Q.m3826G((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3826G.m3831E() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0040j c0040j = new C0040j();
                    c0040j.f117b = null;
                    c0040j.f118c = null;
                    c0040j.f119d = null;
                    c0040j.f120e = C1476d.f5429o;
                    c0040j.f117b = Integer.valueOf(m3826G.m3829C().size());
                    c0040j.f118c = Integer.valueOf(m3826G.m3830D().m3844C());
                    c0040j.f119d = AbstractC1484l.m3458a(m3826G.m3830D().m3843B());
                    c0040j.f120e = AbstractC1484l.m3459b((EnumC1748r0) c1465o.f5397e);
                    C1483k m140d = c0040j.m140d();
                    C0247h c0247h4 = new C0247h(14);
                    c0247h4.f886c = null;
                    c0247h4.f887d = null;
                    c0247h4.f885b = m140d;
                    c0247h4.f886c = C1606d.m3637o(m3826G.m3829C().m2850j(), c0996o6);
                    c0247h4.f887d = (Integer) c1465o.f5398f;
                    return c0247h4.m599h();
                } catch (C1231F | IllegalArgumentException unused6) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
            case 10:
                C0996o c0996o7 = C0996o.f3257a;
                if (!((String) c1465o.f5393a).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
                }
                try {
                    C1715b m3856F = C1715b.m3856F((AbstractC1269j) c1465o.f5395c, C1285r.m2953a());
                    if (m3856F.m3861D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0247h c0247h5 = new C0247h(13);
                    c0247h5.f885b = null;
                    c0247h5.f886c = null;
                    c0247h5.f887d = C1476d.f5420f;
                    c0247h5.m612y(m3856F.m3859B().size());
                    int m3879A = m3856F.m3860C().m3879A();
                    if (m3879A < 10 || 16 < m3879A) {
                        throw new GeneralSecurityException(AbstractC0087a.m237j(m3879A, "Invalid tag size for AesCmacParameters: "));
                    }
                    c0247h5.f886c = Integer.valueOf(m3879A);
                    c0247h5.f887d = AbstractC1478f.m3456a((EnumC1748r0) c1465o.f5397e);
                    C1477e m598g = c0247h5.m598g();
                    C0247h c0247h6 = new C0247h(12);
                    c0247h6.f886c = null;
                    c0247h6.f887d = null;
                    c0247h6.f885b = m598g;
                    c0247h6.f886c = C1606d.m3637o(m3856F.m3859B().m2850j(), c0996o7);
                    c0247h6.f887d = (Integer) c1465o.f5398f;
                    return c0247h6.m597f();
                } catch (C1231F | IllegalArgumentException unused7) {
                    throw new GeneralSecurityException("Parsing AesCmacKey failed");
                }
        }
    }
}
