package p173v0;

import android.os.Parcel;
import android.util.SparseIntArray;
import com.jarvis.assistant.data.model.GeminiConstants;
import p010C1.AbstractC0087a;
import p161s.C2012b;

/* renamed from: v0.b */
/* loaded from: classes.dex */
public final class C2208b extends AbstractC2207a {

    /* renamed from: d */
    public final SparseIntArray f7254d;

    /* renamed from: e */
    public final Parcel f7255e;

    /* renamed from: f */
    public final int f7256f;

    /* renamed from: g */
    public final int f7257g;

    /* renamed from: h */
    public final String f7258h;

    /* renamed from: i */
    public int f7259i;

    /* renamed from: j */
    public int f7260j;

    /* renamed from: k */
    public int f7261k;

    public C2208b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), GeminiConstants.RELEASE_API_KEY, new C2012b(), new C2012b(), new C2012b());
    }

    @Override // p173v0.AbstractC2207a
    /* renamed from: a */
    public final C2208b mo4592a() {
        Parcel parcel = this.f7255e;
        int dataPosition = parcel.dataPosition();
        int i = this.f7260j;
        if (i == this.f7256f) {
            i = this.f7257g;
        }
        return new C2208b(parcel, dataPosition, i, AbstractC0087a.m243p(new StringBuilder(), this.f7258h, "  "), this.f7251a, this.f7252b, this.f7253c);
    }

    @Override // p173v0.AbstractC2207a
    /* renamed from: e */
    public final boolean mo4596e(int i) {
        while (this.f7260j < this.f7257g) {
            int i3 = this.f7261k;
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.f7260j;
            Parcel parcel = this.f7255e;
            parcel.setDataPosition(i4);
            int readInt = parcel.readInt();
            this.f7261k = parcel.readInt();
            this.f7260j += readInt;
        }
        return this.f7261k == i;
    }

    @Override // p173v0.AbstractC2207a
    /* renamed from: h */
    public final void mo4599h(int i) {
        int i3 = this.f7259i;
        SparseIntArray sparseIntArray = this.f7254d;
        Parcel parcel = this.f7255e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(dataPosition - i4);
            parcel.setDataPosition(dataPosition);
        }
        this.f7259i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public C2208b(Parcel parcel, int i, int i3, String str, C2012b c2012b, C2012b c2012b2, C2012b c2012b3) {
        super(c2012b, c2012b2, c2012b3);
        this.f7254d = new SparseIntArray();
        this.f7259i = -1;
        this.f7261k = -1;
        this.f7255e = parcel;
        this.f7256f = i;
        this.f7257g = i3;
        this.f7260j = i;
        this.f7258h = str;
    }
}
