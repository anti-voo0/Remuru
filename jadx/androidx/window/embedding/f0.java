package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmbeddingAnimationParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002\u0014\u0017B1\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/window/embedding/f0;", "", "Landroidx/window/embedding/e0;", "animationBackground", "Landroidx/window/embedding/f0$a;", "openAnimation", "closeAnimation", "changeAnimation", "<init>", "(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/embedding/e0;", "()Landroidx/window/embedding/e0;", "b", "Landroidx/window/embedding/f0$a;", "d", "()Landroidx/window/embedding/f0$a;", "c", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e0 f64398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a f64399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a f64400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a f64401d;

    /* JADX INFO: compiled from: EmbeddingAnimationParams.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/window/embedding/f0$a;", "", "", "value", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0629a f64402b = new C0629a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64403c = new a(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64404d = new a(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64405a;

        /* JADX INFO: renamed from: androidx.window.embedding.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmbeddingAnimationParams.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/window/embedding/f0$a$a;", "", "<init>", "()V", "", "value", "Landroidx/window/embedding/f0$a;", "a", "(I)Landroidx/window/embedding/f0$a;", "DEFAULT", "Landroidx/window/embedding/f0$a;", "JUMP_CUT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0629a {
            private C0629a() {
            }

            @JvmStatic
            @qd.l
            public final a a(@androidx.annotation.g0(from = 0, to = 1) int i10) {
                a aVar = a.f64403c;
                if (i10 == aVar.b()) {
                    return aVar;
                }
                a aVar2 = a.f64404d;
                if (i10 == aVar2.b()) {
                    return aVar2;
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined value:", i10));
            }

            public C0629a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private a(int i10) {
            this.f64405a = i10;
        }

        @JvmStatic
        @qd.l
        public static final a a(@androidx.annotation.g0(from = 0, to = 1) int i10) {
            return f64402b.a(i10);
        }

        public final int b() {
            return this.f64405a;
        }

        public boolean equals(@qd.m Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof a) && this.f64405a == ((a) obj).f64405a;
        }

        public int hashCode() {
            return this.f64405a * 31;
        }

        @qd.l
        public String toString() {
            int i10 = this.f64405a;
            if (i10 == 0) {
                return "DEFAULT";
            }
            if (i10 == 1) {
                return "JUMP_CUT";
            }
            return "Unknown value: " + this.f64405a;
        }
    }

    /* JADX INFO: compiled from: EmbeddingAnimationParams.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/f0$b;", "", "<init>", "()V", "Landroidx/window/embedding/e0;", "background", "b", "(Landroidx/window/embedding/e0;)Landroidx/window/embedding/f0$b;", "Landroidx/window/embedding/f0$a;", "spec", "e", "(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;", "d", "c", "Landroidx/window/embedding/f0;", "a", "()Landroidx/window/embedding/f0;", "Landroidx/window/embedding/e0;", "animationBackground", "Landroidx/window/embedding/f0$a;", "openAnimation", "closeAnimation", "changeAnimation", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private e0 f64406a = e0.f64390b;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private a f64407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private a f64408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private a f64409d;

        public b() {
            a aVar = a.f64403c;
            this.f64407b = aVar;
            this.f64408c = aVar;
            this.f64409d = aVar;
        }

        @qd.l
        public final f0 a() {
            return new f0(this.f64406a, this.f64407b, this.f64408c, this.f64409d, null);
        }

        @androidx.window.c(version = 5)
        @qd.l
        public final b b(@qd.l e0 background) {
            Intrinsics.p(background, "background");
            this.f64406a = background;
            return this;
        }

        @androidx.window.c(version = 7)
        @qd.l
        public final b c(@qd.l a spec) {
            Intrinsics.p(spec, "spec");
            this.f64409d = spec;
            return this;
        }

        @androidx.window.c(version = 7)
        @qd.l
        public final b d(@qd.l a spec) {
            Intrinsics.p(spec, "spec");
            this.f64408c = spec;
            return this;
        }

        @androidx.window.c(version = 7)
        @qd.l
        public final b e(@qd.l a spec) {
            Intrinsics.p(spec, "spec");
            this.f64407b = spec;
            return this;
        }
    }

    public /* synthetic */ f0(e0 e0Var, a aVar, a aVar2, a aVar3, DefaultConstructorMarker defaultConstructorMarker) {
        this(e0Var, aVar, aVar2, aVar3);
    }

    @qd.l
    public final e0 a() {
        return this.f64398a;
    }

    @qd.l
    public final a b() {
        return this.f64401d;
    }

    @qd.l
    public final a c() {
        return this.f64400c;
    }

    @qd.l
    public final a d() {
        return this.f64399b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.g(this.f64398a, f0Var.f64398a) && Intrinsics.g(this.f64399b, f0Var.f64399b) && Intrinsics.g(this.f64400c, f0Var.f64400c) && Intrinsics.g(this.f64401d, f0Var.f64401d);
    }

    public int hashCode() {
        return this.f64401d.hashCode() + ((this.f64400c.hashCode() + ((this.f64399b.hashCode() + (this.f64398a.hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return f0.class.getSimpleName() + ":{animationBackground=" + this.f64398a + ", openAnimation=" + this.f64399b + ", closeAnimation=" + this.f64400c + ", changeAnimation=" + this.f64401d + " }";
    }

    private f0(e0 e0Var, a aVar, a aVar2, a aVar3) {
        this.f64398a = e0Var;
        this.f64399b = aVar;
        this.f64400c = aVar2;
        this.f64401d = aVar3;
    }

    /* synthetic */ f0(e0 e0Var, a aVar, a aVar2, a aVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? e0.f64390b : e0Var, (i10 & 2) != 0 ? a.f64403c : aVar, (i10 & 4) != 0 ? a.f64403c : aVar2, (i10 & 8) != 0 ? a.f64403c : aVar3);
    }
}