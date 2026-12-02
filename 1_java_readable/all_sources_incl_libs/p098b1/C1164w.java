package p098b1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p135l0.C1606d;
import p147o1.C1907a;

/* renamed from: b1.w */
/* loaded from: classes.dex */
public final class C1164w extends AbstractC1143b {
    /* renamed from: b */
    public static C1164w m2506b(C1151j c1151j, C1606d c1606d, Integer num) {
        C1151j c1151j2 = C1151j.f3964q;
        if (c1151j != c1151j2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + c1151j + " the value of idRequirement must be non-null");
        }
        if (c1151j == c1151j2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        C1907a c1907a = (C1907a) c1606d.f5726c;
        if (c1907a.f6531a.length != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c1907a.f6531a.length);
        }
        if (c1151j == c1151j2) {
            C1907a.m4156a(new byte[0]);
        } else if (c1151j == C1151j.f3963p) {
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (c1151j != C1151j.f3962o) {
                throw new IllegalStateException("Unknown Variant: " + c1151j);
            }
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new C1164w();
    }
}
