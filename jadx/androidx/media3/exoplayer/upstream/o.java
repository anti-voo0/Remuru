package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: compiled from: LoaderErrorThrower.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface o {

    /* JADX INFO: compiled from: LoaderErrorThrower.java */
    public static final class a implements o {
        @Override // androidx.media3.exoplayer.upstream.o
        public void a(int i10) {
        }

        @Override // androidx.media3.exoplayer.upstream.o
        public void b() {
        }
    }

    void a(int i10) throws IOException;

    void b() throws IOException;
}