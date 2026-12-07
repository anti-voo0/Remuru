package androidx.compose.foundation.content.internal;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: ReceiveContentConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/content/internal/b;", "Landroidx/compose/foundation/content/internal/c;", "Lv/g;", "receiveContentNode", "<init>", "(Lv/g;)V", "Lv/e;", "d", "()Lv/e;", "c", "Lv/g;", "e", "()Lv/g;", "Lv/e;", "a", "receiveContentListener", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7855e = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final v.g f7856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final v.e f7857d = new a();

    /* JADX INFO: compiled from: ReceiveContentConfiguration.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\r¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/content/internal/b$a", "Lv/e;", "", "b", "()V", "d", "a", "e", "Lv/h;", "transferableContent", "c", "(Lv/h;)Lv/h;", "", "I", "nodeEnterCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements v.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7858a;

        a() {
        }

        @Override // v.e
        public void a() {
            int i10 = this.f7858a + 1;
            this.f7858a = i10;
            if (i10 == 1) {
                b.this.e().tc().a();
            }
            v.e eVarD = b.this.d();
            if (eVarD != null) {
                eVarD.a();
            }
        }

        @Override // v.e
        public void b() {
            this.f7858a = 0;
            b.this.e().tc().b();
        }

        @Override // v.e
        public v.h c(v.h hVar) {
            v.h hVarC = b.this.e().tc().c(hVar);
            if (hVarC == null) {
                return null;
            }
            v.e eVarD = b.this.d();
            return eVarD == null ? hVarC : eVarD.c(hVarC);
        }

        @Override // v.e
        public void d() {
            b.this.e().tc().d();
            this.f7858a = 0;
        }

        @Override // v.e
        public void e() {
            int i10 = this.f7858a;
            int i11 = i10 - 1;
            if (i11 < 0) {
                i11 = 0;
            }
            this.f7858a = i11;
            if (i11 == 0 && i10 > 0) {
                b.this.e().tc().e();
            }
            v.e eVarD = b.this.d();
            if (eVarD != null) {
                eVarD.e();
            }
        }
    }

    public b(@l v.g gVar) {
        this.f7856c = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v.e d() {
        c cVarD = f.d(this.f7856c);
        if (cVarD != null) {
            return cVarD.a();
        }
        return null;
    }

    @Override // androidx.compose.foundation.content.internal.c
    @l
    public v.e a() {
        return this.f7857d;
    }

    @l
    public final v.g e() {
        return this.f7856c;
    }
}