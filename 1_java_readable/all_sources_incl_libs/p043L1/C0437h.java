package p043L1;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0044a;
import p030H1.C0296c;

/* renamed from: L1.h */
/* loaded from: classes.dex */
public final class C0437h {

    /* renamed from: a */
    public final Object f1620a;

    /* renamed from: b */
    public final Object f1621b;

    /* renamed from: c */
    public final Object f1622c;

    /* renamed from: d */
    public final Object f1623d;

    /* renamed from: e */
    public Object f1624e;

    /* renamed from: f */
    public final Object f1625f;

    /* renamed from: g */
    public final Object f1626g;

    /* renamed from: h */
    public Object f1627h;

    /* renamed from: i */
    public final Object f1628i;

    public C0437h(C0296c c0296c, C0044a c0044a) {
        this.f1622c = c0296c;
        this.f1623d = c0044a;
        this.f1625f = new Object();
        this.f1626g = new LinkedBlockingQueue();
        this.f1620a = new AtomicBoolean(false);
        this.f1621b = new AtomicBoolean(false);
        m1028c();
        this.f1628i = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public void m1026a(byte[] bArr) {
        AbstractC1547i.m3505e("pcmData", bArr);
        if (bArr.length >= 16) {
            int length = bArr.length & (-2);
            if (length != bArr.length) {
                bArr = Arrays.copyOf(bArr, length);
                AbstractC1547i.m3504d("copyOf(...)", bArr);
            }
            ((LinkedBlockingQueue) this.f1626g).offer(bArr);
        }
    }

    /* renamed from: b */
    public void m1027b() {
        ((LinkedBlockingQueue) this.f1626g).clear();
        ((AtomicBoolean) this.f1628i).set(true);
        synchronized (this.f1625f) {
            try {
                AudioTrack audioTrack = (AudioTrack) this.f1624e;
                if (audioTrack != null) {
                    if (audioTrack.getState() == 1) {
                        try {
                            audioTrack.pause();
                        } catch (Exception unused) {
                        }
                        try {
                            audioTrack.flush();
                        } catch (Exception unused2) {
                        }
                        try {
                            audioTrack.stop();
                        } catch (Exception unused3) {
                        }
                    }
                }
            } catch (Exception e) {
                Log.e("AudioPlayer", "Error flushing AudioTrack: " + e.getMessage());
            }
        }
        if (((AtomicBoolean) this.f1621b).getAndSet(false)) {
            ((C0296c) this.f1622c).invoke(Boolean.FALSE);
            ((C0044a) this.f1623d).invoke(Float.valueOf(0.0f));
        }
    }

    /* renamed from: c */
    public void m1028c() {
        int max = Math.max(AudioTrack.getMinBufferSize(24000, 4, 2) * 8, 96000);
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
        AudioTrack build2 = new AudioTrack.Builder().setAudioAttributes(build).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setChannelMask(4).setEncoding(2).build()).setBufferSizeInBytes(max).setTransferMode(1).build();
        AbstractC1547i.m3504d("build(...)", build2);
        this.f1624e = build2;
    }

    /* renamed from: d */
    public boolean m1029d() {
        return ((AtomicBoolean) this.f1621b).get() || !((LinkedBlockingQueue) this.f1626g).isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:4:0x0007, B:6:0x000e, B:10:0x0020, B:12:0x0026, B:16:0x002d, B:19:0x0030, B:21:0x0038, B:23:0x004e, B:24:0x0051, B:27:0x005a, B:29:0x0060, B:32:0x0069, B:38:0x0017), top: B:3:0x0007, inners: #2 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1030e(byte[] bArr) {
        synchronized (this.f1625f) {
            try {
                AudioTrack audioTrack = (AudioTrack) this.f1624e;
                if (audioTrack != null) {
                    if (audioTrack.getState() != 1) {
                    }
                    if (audioTrack != null) {
                        if (audioTrack.getState() == 1 && audioTrack.getPlayState() != 3) {
                            try {
                                audioTrack.play();
                            } catch (Exception unused) {
                            }
                        }
                        int write = audioTrack.write(bArr, 0, bArr.length);
                        if (write < 0) {
                            Log.w("AudioPlayer", "AudioTrack write failed (" + write + "). Reinitializing AudioTrack...");
                            try {
                                audioTrack.release();
                            } catch (Exception unused2) {
                            }
                            m1028c();
                            AudioTrack audioTrack2 = (AudioTrack) this.f1624e;
                            if (audioTrack2 != null) {
                                try {
                                    if (audioTrack2.getState() == 1) {
                                        audioTrack2.play();
                                        audioTrack2.write(bArr, 0, bArr.length);
                                    }
                                } catch (Exception e) {
                                    Log.e("AudioPlayer", "Error playing recreated track: " + e.getMessage());
                                }
                            }
                        }
                    }
                }
                m1028c();
                audioTrack = (AudioTrack) this.f1624e;
                if (audioTrack != null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0437h(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.f1620a = linearLayout;
        this.f1622c = imageView;
        this.f1623d = imageView2;
        this.f1624e = imageView3;
        this.f1625f = imageView4;
        this.f1621b = linearLayout2;
        this.f1626g = linearLayout3;
        this.f1627h = textView;
        this.f1628i = textView2;
    }

    public C0437h(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, LinearLayout linearLayout, LinearLayout linearLayout2, EditText editText, RecyclerView recyclerView) {
        this.f1622c = constraintLayout;
        this.f1623d = imageButton;
        this.f1624e = imageButton2;
        this.f1625f = imageButton3;
        this.f1626g = imageButton4;
        this.f1620a = linearLayout;
        this.f1621b = linearLayout2;
        this.f1627h = editText;
        this.f1628i = recyclerView;
    }
}
