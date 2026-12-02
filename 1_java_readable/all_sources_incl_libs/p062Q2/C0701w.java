package p062Q2;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* renamed from: Q2.w */
/* loaded from: classes.dex */
public final class C0701w extends C0684f {

    /* renamed from: m */
    public final Socket f2342m;

    public C0701w(Socket socket) {
        this.f2342m = socket;
    }

    @Override // p062Q2.C0684f
    /* renamed from: k */
    public final void mo632k() {
        Socket socket = this.f2342m;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!AbstractC0680b.m1451e(e)) {
                throw e;
            }
            AbstractC0693o.f2321a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
        } catch (Exception e3) {
            AbstractC0693o.f2321a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e3);
        }
    }

    /* renamed from: l */
    public final IOException m1533l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
