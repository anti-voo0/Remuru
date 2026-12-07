package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/contextmenu/u;", "", "Landroidx/compose/foundation/contextmenu/u$a;", "initialStatus", "<init>", "(Landroidx/compose/foundation/contextmenu/u$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/foundation/contextmenu/u$a;", "b", "status", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContextMenuState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuState.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,78:1\n85#2:79\n117#2,2:80\n*S KotlinDebug\n*F\n+ 1 ContextMenuState.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState\n*L\n33#1:79\n33#1:80,2\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7958b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f7959a;

    /* JADX INFO: compiled from: ContextMenuState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/contextmenu/u$a;", "", "<init>", "()V", "b", "a", "Landroidx/compose/foundation/contextmenu/u$a$a;", "Landroidx/compose/foundation/contextmenu/u$a$b;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f7960a = 0;

        /* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContextMenuState.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/contextmenu/u$a$a;", "Landroidx/compose/foundation/contextmenu/u$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @y0(parameters = 1)
        public static final class C0048a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            public static final C0048a f7961b = new C0048a(null);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f7962c = 0;

            private C0048a() {
                super(null);
            }

            @qd.l
            public String toString() {
                return "Closed";
            }
        }

        /* JADX INFO: compiled from: ContextMenuState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/contextmenu/u$a$b;", "Landroidx/compose/foundation/contextmenu/u$a;", "Lo0/g;", "offset", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "a", "()J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @y0(parameters = 1)
        @SourceDebugExtension({"SMAP\nContextMenuState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuState.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState$Status$Open\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,78:1\n273#2:79\n51#3,4:80\n*S KotlinDebug\n*F\n+ 1 ContextMenuState.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState$Status$Open\n*L\n53#1:79\n53#1:80,4\n*E\n"})
        public static final class b extends a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f7963c = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f7964b;

            public /* synthetic */ b(long j10, DefaultConstructorMarker defaultConstructorMarker) {
                this(j10);
            }

            public final long a() {
                return this.f7964b;
            }

            public boolean equals(@qd.m Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof b) {
                    return o0.g.l(this.f7964b, ((b) obj).f7964b);
                }
                return false;
            }

            public int hashCode() {
                return Long.hashCode(this.f7964b);
            }

            @qd.l
            public String toString() {
                return "Open(offset=" + ((Object) o0.g.z(this.f7964b)) + ')';
            }

            private b(long j10) {
                super(null);
                this.f7964b = j10;
                if ((j10 & 9223372034707292159L) != o0.d.f114479d) {
                    return;
                }
                androidx.compose.foundation.internal.g.i("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final a a() {
        return (a) this.f7959a.getValue();
    }

    public final void b(@qd.l a aVar) {
        this.f7959a.setValue(aVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return Intrinsics.g(((u) obj).a(), a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    @qd.l
    public String toString() {
        return "ContextMenuState(status=" + a() + ')';
    }

    public u(@qd.l a aVar) {
        this.f7959a = y8.g(aVar, null, 2, null);
    }

    public /* synthetic */ u(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.C0048a.f7961b : aVar);
    }
}