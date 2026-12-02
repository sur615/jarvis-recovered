package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p173v0.AbstractC2207a;
import p173v0.C2208b;
import p173v0.InterfaceC2209c;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC2207a abstractC2207a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC2209c interfaceC2209c = remoteActionCompat.f3516a;
        if (abstractC2207a.mo4596e(1)) {
            interfaceC2209c = abstractC2207a.m4598g();
        }
        remoteActionCompat.f3516a = (IconCompat) interfaceC2209c;
        CharSequence charSequence = remoteActionCompat.f3517b;
        if (abstractC2207a.mo4596e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C2208b) abstractC2207a).f7255e);
        }
        remoteActionCompat.f3517b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f3518c;
        if (abstractC2207a.mo4596e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C2208b) abstractC2207a).f7255e);
        }
        remoteActionCompat.f3518c = charSequence2;
        remoteActionCompat.f3519d = (PendingIntent) abstractC2207a.m4597f(remoteActionCompat.f3519d, 4);
        boolean z2 = remoteActionCompat.f3520e;
        if (abstractC2207a.mo4596e(5)) {
            z2 = ((C2208b) abstractC2207a).f7255e.readInt() != 0;
        }
        remoteActionCompat.f3520e = z2;
        boolean z3 = remoteActionCompat.f3521f;
        if (abstractC2207a.mo4596e(6)) {
            z3 = ((C2208b) abstractC2207a).f7255e.readInt() != 0;
        }
        remoteActionCompat.f3521f = z3;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC2207a abstractC2207a) {
        abstractC2207a.getClass();
        IconCompat iconCompat = remoteActionCompat.f3516a;
        abstractC2207a.mo4599h(1);
        abstractC2207a.m4600i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f3517b;
        abstractC2207a.mo4599h(2);
        Parcel parcel = ((C2208b) abstractC2207a).f7255e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f3518c;
        abstractC2207a.mo4599h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f3519d;
        abstractC2207a.mo4599h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f3520e;
        abstractC2207a.mo4599h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f3521f;
        abstractC2207a.mo4599h(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
