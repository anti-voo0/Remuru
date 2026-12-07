package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.datasource.o;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PriorityDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g1 implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityTaskManager f50065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50066d;

    /* JADX INFO: compiled from: PriorityDataSource.java */
    public static final class a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o.a f50067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final PriorityTaskManager f50068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f50069c;

        public a(o.a aVar, PriorityTaskManager priorityTaskManager, int i10) {
            this.f50067a = aVar;
            this.f50068b = priorityTaskManager;
            this.f50069c = i10;
        }

        @Override // androidx.media3.datasource.o.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g1 a() {
            return new g1(this.f50067a.a(), this.f50068b, this.f50069c);
        }
    }

    public g1(o oVar, PriorityTaskManager priorityTaskManager, int i10) {
        oVar.getClass();
        this.f50064b = oVar;
        priorityTaskManager.getClass();
        this.f50065c = priorityTaskManager;
        this.f50066d = i10;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        this.f50065c.d(this.f50066d);
        return this.f50064b.a(vVar);
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f50064b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        this.f50064b.close();
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f50064b.getUri();
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f50064b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f50065c.d(this.f50066d);
        return this.f50064b.read(bArr, i10, i11);
    }
}