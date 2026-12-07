package androidx.media;

import android.content.Context;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.media.g;

/* JADX INFO: compiled from: MediaSessionManagerImplApi21.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(21)
class h extends p {
    h(Context context) {
        super(context);
        this.f47352a = context;
    }

    private boolean d(@o0 g.c cVar) {
        return getContext().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.b(), cVar.a()) == 0;
    }

    @Override // androidx.media.p, androidx.media.g.a
    public boolean a(@o0 g.c cVar) {
        return d(cVar) || super.a(cVar);
    }
}