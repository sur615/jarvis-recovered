package p142n0;

import android.security.keystore.KeyGenParameterSpec;
import com.sun.jna.Function;

/* renamed from: n0.c */
/* loaded from: classes.dex */
public abstract class AbstractC1874c {

    /* renamed from: a */
    public static final Object f6485a;

    static {
        new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(Function.MAX_NARGS).build();
        f6485a = new Object();
    }
}
