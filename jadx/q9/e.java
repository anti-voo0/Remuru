package q9;

import android.content.Context;
import com.sand.common.RepeatTimer;

/* JADX INFO: compiled from: SimpleRecordServerCollector.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements com.sand.server.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f118238a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f118239b;

    public void A(RepeatTimer rt) {
        throw new IllegalStateException("Not supported.");
    }

    public long B() {
        return this.f118238a;
    }

    public void C() {
        this.f118238a = System.currentTimeMillis();
    }

    public void D() {
        throw new IllegalStateException("Please use checkIfExceedMaxIdleTime");
    }

    public void E() {
        throw new IllegalStateException("Not supported.");
    }

    public boolean F() {
        return this.f118239b;
    }

    public boolean a() {
        long jB = b();
        return jB > 0 && System.currentTimeMillis() - this.f118238a > jB;
    }

    public long b() {
        return -1L;
    }

    public void v(Context context) {
        throw new IllegalStateException("Not supported.");
    }

    public void w() {
        throw new IllegalStateException("Not supported.");
    }

    public void x(Context context) {
        throw new IllegalStateException("Not supported.");
    }

    public void y(long max_idle_time) {
        throw new IllegalStateException("Not supported.");
    }

    public void z(boolean enable) {
        this.f118239b = enable;
    }
}