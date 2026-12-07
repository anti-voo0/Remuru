package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridItemInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0004\u0082\u0001\u0001\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/x;", "", "", "getIndex", "()I", "index", "getKey", "()Ljava/lang/Object;", "key", "Landroidx/compose/ui/unit/r;", "c", "()J", "offset", "l", "row", "i", "column", "Landroidx/compose/ui/unit/v;", "b", "size", "getContentType", "contentType", "d", "span", "a", "Landroidx/compose/foundation/lazy/grid/w0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f11168a = a.f11171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11169b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11170c = -1;

    /* JADX INFO: compiled from: LazyGridItemInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/grid/x$a;", "", "<init>", "()V", "", "b", "I", "UnknownRow", "c", "UnknownColumn", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f11171a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f11172b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f11173c = -1;

        private a() {
        }
    }

    long b();

    long c();

    int d();

    @qd.m
    Object getContentType();

    int getIndex();

    @qd.l
    Object getKey();

    int i();

    int l();
}