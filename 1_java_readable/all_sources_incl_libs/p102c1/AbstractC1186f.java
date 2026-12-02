package p102c1;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HashSet;
import javax.crypto.AEADBadTagException;
import p032I.InterfaceMenuItemC0327a;
import p041L.C0421d;
import p092a.AbstractC0979a;
import p106d0.C1348U;
import p120h.C1446y;
import p120h.LayoutInflaterFactory2C1409B;
import p138m.MenuItemC1675t;
import p161s.C2021k;

/* renamed from: c1.f */
/* loaded from: classes.dex */
public abstract class AbstractC1186f {

    /* renamed from: a */
    public Object f4022a;

    /* renamed from: b */
    public Object f4023b;

    public AbstractC1186f(Context context) {
        this.f4022a = context;
    }

    /* renamed from: j */
    public static byte[] m2543j(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int remaining = byteBuffer.remaining();
        int i = remaining % 16;
        int i3 = (i == 0 ? remaining : (remaining + 16) - i) + length;
        ByteBuffer order = ByteBuffer.allocate(i3 + 16).order(ByteOrder.LITTLE_ENDIAN);
        order.put(bArr);
        order.position(length);
        order.put(byteBuffer);
        order.position(i3);
        order.putLong(bArr.length);
        order.putLong(remaining);
        return order.array();
    }

    /* renamed from: c */
    public void m2544c() {
        C1446y c1446y = (C1446y) this.f4022a;
        if (c1446y != null) {
            try {
                ((LayoutInflaterFactory2C1409B) this.f4023b).f5198l.unregisterReceiver(c1446y);
            } catch (IllegalArgumentException unused) {
            }
            this.f4022a = null;
        }
    }

    /* renamed from: d */
    public void m2545d() {
        C1348U c1348u = (C1348U) this.f4022a;
        HashSet hashSet = c1348u.f4917e;
        if (hashSet.remove((C0421d) this.f4023b) && hashSet.isEmpty()) {
            c1348u.m3245b();
        }
    }

    /* renamed from: e */
    public abstract IntentFilter mo2546e();

    /* renamed from: f */
    public byte[] m2547f(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int position = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((AbstractC1184d) this.f4023b).m2521a(0, bArr).get(bArr4);
            if (!MessageDigest.isEqual(AbstractC0979a.m2052o(bArr4, m2543j(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(position);
            AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4022a;
            abstractC1184d.getClass();
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
            abstractC1184d.m2526k(bArr, allocate, byteBuffer);
            return allocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    /* renamed from: g */
    public void m2548g(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int position = byteBuffer.position();
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4022a;
        abstractC1184d.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        abstractC1184d.m2526k(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        ((AbstractC1184d) this.f4023b).m2521a(0, bArr).get(bArr4);
        byte[] m2052o = AbstractC0979a.m2052o(bArr4, m2543j(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(m2052o);
    }

    /* renamed from: h */
    public abstract int mo2549h();

    /* renamed from: i */
    public MenuItem m2550i(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC0327a)) {
            return menuItem;
        }
        InterfaceMenuItemC0327a interfaceMenuItemC0327a = (InterfaceMenuItemC0327a) menuItem;
        if (((C2021k) this.f4023b) == null) {
            this.f4023b = new C2021k();
        }
        MenuItem menuItem2 = (MenuItem) ((C2021k) this.f4023b).getOrDefault(interfaceMenuItemC0327a, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC1675t menuItemC1675t = new MenuItemC1675t((Context) this.f4022a, interfaceMenuItemC0327a);
        ((C2021k) this.f4023b).put(interfaceMenuItemC0327a, menuItemC1675t);
        return menuItemC1675t;
    }

    /* renamed from: k */
    public abstract AbstractC1184d mo2542k(int i, byte[] bArr);

    /* renamed from: l */
    public abstract void mo2551l();

    /* renamed from: m */
    public void m2552m() {
        m2544c();
        IntentFilter mo2546e = mo2546e();
        if (mo2546e.countActions() == 0) {
            return;
        }
        if (((C1446y) this.f4022a) == null) {
            this.f4022a = new C1446y(0, this);
        }
        ((LayoutInflaterFactory2C1409B) this.f4023b).f5198l.registerReceiver((C1446y) this.f4022a, mo2546e);
    }

    public AbstractC1186f(C1348U c1348u, C0421d c0421d) {
        this.f4022a = c1348u;
        this.f4023b = c0421d;
    }

    public AbstractC1186f(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B) {
        this.f4023b = layoutInflaterFactory2C1409B;
    }
}
