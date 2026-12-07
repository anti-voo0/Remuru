package androidx.camera.camera2;

import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.r2;
import androidx.camera.camera2.internal.w2;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.f0;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.t3;
import java.util.Set;
import l.a;
import l.b;
import l.c;

/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config {

    @c1({c1.a.LIBRARY})
    public static final class DefaultProvider implements f0.b {
        @Override // androidx.camera.core.f0.b
        @o0
        public f0 getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    private Camera2Config() {
    }

    public static /* synthetic */ t3 a(Context context) {
        return new w2(context);
    }

    public static b0 b(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new r2(context, obj, set);
        } catch (CameraUnavailableException e10) {
            throw new InitializationException(e10);
        }
    }

    @o0
    public static f0 c() {
        a aVar = new a();
        b bVar = new b();
        c cVar = new c();
        f0.a aVar2 = new f0.a();
        aVar2.o(aVar);
        aVar2.r(bVar);
        aVar2.z(cVar);
        return aVar2.b();
    }
}