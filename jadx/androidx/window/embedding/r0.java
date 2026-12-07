package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmbeddingConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0014\u0011B\u001d\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/r0;", "", "Landroidx/window/embedding/r0$b;", "dimAreaBehavior", "", "isAutoSaveEmbeddingState", "<init>", "(Landroidx/window/embedding/r0$b;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/embedding/r0$b;", "()Landroidx/window/embedding/r0$b;", "b", "Z", "()Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b f64609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f64610b;

    /* JADX INFO: compiled from: EmbeddingConfiguration.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/window/embedding/r0$a;", "", "<init>", "()V", "Landroidx/window/embedding/r0$b;", "area", "c", "(Landroidx/window/embedding/r0$b;)Landroidx/window/embedding/r0$a;", "", "saveState", "b", "(Z)Landroidx/window/embedding/r0$a;", "Landroidx/window/embedding/r0;", "a", "()Landroidx/window/embedding/r0;", "Landroidx/window/embedding/r0$b;", "mDimAreaBehavior", "Z", "mSaveEmbeddingState", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private b f64611a = b.f64614c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f64612b;

        @qd.l
        public final r0 a() {
            return new r0(this.f64611a, this.f64612b, null);
        }

        @androidx.window.c(version = 8)
        @qd.l
        public final a b(boolean z10) {
            this.f64612b = z10;
            return this;
        }

        @androidx.window.c(version = 5)
        @qd.l
        public final a c(@qd.l b area) {
            Intrinsics.p(area, "area");
            this.f64611a = area;
            return this;
        }
    }

    /* JADX INFO: compiled from: EmbeddingConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/window/embedding/r0$b;", "", "", "value", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f64613b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64614c = new b(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64615d = new b(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64616e = new b(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64617a;

        /* JADX INFO: compiled from: EmbeddingConfiguration.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/window/embedding/r0$b$a;", "", "<init>", "()V", "Landroidx/window/embedding/r0$b;", "UNDEFINED", "Landroidx/window/embedding/r0$b;", "ON_ACTIVITY_STACK", "ON_TASK", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private b(@androidx.annotation.g0(from = 0, to = 2) int i10) {
            this.f64617a = i10;
        }

        public final int a() {
            return this.f64617a;
        }

        @qd.l
        public String toString() {
            int i10 = this.f64617a;
            return "DimAreaBehavior=".concat(i10 != 0 ? i10 != 1 ? i10 != 2 ? "UNKNOWN" : "ON_TASK" : "ON_ACTIVITY_STACK" : "UNDEFINED");
        }
    }

    public /* synthetic */ r0(b bVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, z10);
    }

    @qd.l
    public final b a() {
        return this.f64609a;
    }

    public final boolean b() {
        return this.f64610b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Intrinsics.g(this.f64609a, r0Var.f64609a) && this.f64610b == r0Var.f64610b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f64610b) + (this.f64609a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("EmbeddingConfiguration{dimArea=");
        sb2.append(this.f64609a);
        sb2.append(", saveState=");
        return androidx.camera.core.impl.r3.a(sb2, this.f64610b, '}');
    }

    private r0(b bVar, boolean z10) {
        this.f64609a = bVar;
        this.f64610b = z10;
    }

    /* synthetic */ r0(b bVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? b.f64614c : bVar, (i10 & 2) != 0 ? false : z10);
    }
}