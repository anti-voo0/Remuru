package androidx.camera.camera2.interop;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
@n
public class m implements u2 {
    private final w0 M;

    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements androidx.camera.core.w0<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h2 f4100a = h2.s0();

        public static boolean b(a aVar, w0 w0Var, w0.a aVar2) {
            aVar.f4100a.o(aVar2, w0Var.j(aVar2), w0Var.c(aVar2));
            return true;
        }

        @c1({c1.a.LIBRARY})
        @o0
        public static a l(@o0 final w0 w0Var) {
            final a aVar = new a();
            w0Var.d("camera2.captureRequest.option.", new w0.b() { // from class: androidx.camera.camera2.interop.l
                @Override // androidx.camera.core.impl.w0.b
                public final boolean a(w0.a aVar2) {
                    m.a.b(this.f4098a, w0Var, aVar2);
                    return true;
                }
            });
            return aVar;
        }

        @Override // androidx.camera.core.w0
        @o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m build() {
            return new m(m2.r0(this.f4100a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @o0
        public <ValueT> a f(@o0 CaptureRequest.Key<ValueT> key) {
            this.f4100a.c0(androidx.camera.camera2.impl.a.r0(key));
            return this;
        }

        @Override // androidx.camera.core.w0
        @c1({c1.a.LIBRARY})
        @o0
        public g2 j() {
            return this.f4100a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @o0
        public <ValueT> a m(@o0 CaptureRequest.Key<ValueT> key, @o0 ValueT valuet) {
            this.f4100a.U(androidx.camera.camera2.impl.a.r0(key), valuet);
            return this;
        }
    }

    @c1({c1.a.LIBRARY})
    public m(@o0 w0 w0Var) {
        this.M = w0Var;
    }

    @Override // androidx.camera.core.impl.u2
    @c1({c1.a.LIBRARY})
    @o0
    public w0 getConfig() {
        return this.M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    public <ValueT> ValueT p0(@o0 CaptureRequest.Key<ValueT> key) {
        return (ValueT) this.M.f(androidx.camera.camera2.impl.a.r0(key), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    @c1({c1.a.LIBRARY})
    public <ValueT> ValueT q0(@o0 CaptureRequest.Key<ValueT> key, @q0 ValueT valuet) {
        return (ValueT) this.M.f(androidx.camera.camera2.impl.a.r0(key), valuet);
    }
}