package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Landroidx/paging/o1;", "", "", "endOfPaginationReached", "<init>", "(Z)V", "a", "Z", "()Z", "c", "b", "Landroidx/paging/o1$a;", "Landroidx/paging/o1$b;", "Landroidx/paging/o1$c;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f60527a;

    /* JADX INFO: compiled from: LoadState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/paging/o1$a;", "Landroidx/paging/o1;", "", "error", "<init>", "(Ljava/lang/Throwable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends o1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Throwable f60528b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Throwable error) {
            super(false, null);
            Intrinsics.p(error, "error");
            this.f60528b = error;
        }

        @qd.l
        public final Throwable b() {
            return this.f60528b;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a() == aVar.a() && Intrinsics.g(this.f60528b, aVar.f60528b);
        }

        public int hashCode() {
            return this.f60528b.hashCode() + Boolean.hashCode(a());
        }

        @qd.l
        public String toString() {
            return "Error(endOfPaginationReached=" + a() + ", error=" + this.f60528b + ')';
        }
    }

    /* JADX INFO: compiled from: LoadState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/o1$b;", "Landroidx/paging/o1;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends o1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final b f60529b = new b();

        private b() {
            super(false, null);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof b) && a() == ((b) obj).a();
        }

        public int hashCode() {
            return Boolean.hashCode(a());
        }

        @qd.l
        public String toString() {
            return "Loading(endOfPaginationReached=" + a() + ')';
        }
    }

    /* JADX INFO: compiled from: LoadState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/paging/o1$c;", "Landroidx/paging/o1;", "", "endOfPaginationReached", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends o1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f60530b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final c f60531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final c f60532d;

        /* JADX INFO: compiled from: LoadState.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/paging/o1$c$a;", "", "<init>", "()V", "Landroidx/paging/o1$c;", "Complete", "Landroidx/paging/o1$c;", "a", "()Landroidx/paging/o1$c;", "Incomplete", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final c a() {
                return c.f60531c;
            }

            @qd.l
            public final c b() {
                return c.f60532d;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            DefaultConstructorMarker defaultConstructorMarker = null;
            f60531c = new c(true, defaultConstructorMarker);
            f60532d = new c(false, defaultConstructorMarker);
        }

        public c(boolean z10) {
            super(z10, null);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof c) && a() == ((c) obj).a();
        }

        public int hashCode() {
            return Boolean.hashCode(a());
        }

        @qd.l
        public String toString() {
            return "NotLoading(endOfPaginationReached=" + a() + ')';
        }
    }

    public /* synthetic */ o1(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public final boolean a() {
        return this.f60527a;
    }

    private o1(boolean z10) {
        this.f60527a = z10;
    }
}