package p189z1;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import java.util.concurrent.atomic.AtomicBoolean;
import p030H1.C0294a;
import p167t2.C2151m0;

/* renamed from: z1.c */
/* loaded from: classes.dex */
public final class C2400c {

    /* renamed from: a */
    public final C0294a f8109a;

    /* renamed from: b */
    public AudioRecord f8110b;

    /* renamed from: c */
    public AcousticEchoCanceler f8111c;

    /* renamed from: d */
    public NoiseSuppressor f8112d;

    /* renamed from: e */
    public AutomaticGainControl f8113e;

    /* renamed from: f */
    public C2151m0 f8114f;

    /* renamed from: g */
    public final AtomicBoolean f8115g = new AtomicBoolean(false);

    /* renamed from: h */
    public final AtomicBoolean f8116h = new AtomicBoolean(false);

    public C2400c(C0294a c0294a) {
        this.f8109a = c0294a;
    }
}
