package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import androidx.annotation.x0;
import androidx.media.g;
import java.util.Objects;

/* JADX INFO: compiled from: MediaSessionManagerImplApi28.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(28)
class o extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    MediaSessionManager f47345h;

    o(Context context) {
        super(context);
        this.f47345h = (MediaSessionManager) context.getSystemService("media_session");
    }

    @Override // androidx.media.h, androidx.media.p, androidx.media.g.a
    public boolean a(g.c cVar) {
        if (cVar instanceof a) {
            return this.f47345h.isTrustedForMediaControl(((a) cVar).f47346a);
        }
        return false;
    }

    /* JADX INFO: compiled from: MediaSessionManagerImplApi28.java */
    static final class a implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaSessionManager.RemoteUserInfo f47346a;

        a(String str, int i10, int i11) {
            this.f47346a = n.a(str, i10, i11);
        }

        @Override // androidx.media.g.c
        public int a() {
            return this.f47346a.getUid();
        }

        @Override // androidx.media.g.c
        public int b() {
            return this.f47346a.getPid();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f47346a.equals(((a) obj).f47346a);
            }
            return false;
        }

        @Override // androidx.media.g.c
        public String getPackageName() {
            return this.f47346a.getPackageName();
        }

        public int hashCode() {
            return Objects.hash(this.f47346a);
        }

        a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f47346a = remoteUserInfo;
        }
    }
}