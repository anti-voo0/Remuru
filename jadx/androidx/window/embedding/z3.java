package androidx.window.embedding;

import android.annotation.SuppressLint;
import androidx.window.core.m;
import androidx.window.embedding.f0;
import androidx.window.embedding.z3;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SplitAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u00182\u00020\u0001:\u0004\u001c\u001e\u001a\u0016B1\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, d2 = {"Landroidx/window/embedding/z3;", "", "Landroidx/window/embedding/z3$d;", "splitType", "Landroidx/window/embedding/z3$c;", "layoutDirection", "Landroidx/window/embedding/f0;", "animationParams", "Landroidx/window/embedding/l;", "dividerAttributes", "<init>", "(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/embedding/z3$d;", "e", "()Landroidx/window/embedding/z3$d;", "b", "Landroidx/window/embedding/z3$c;", "d", "()Landroidx/window/embedding/z3$c;", "c", "Landroidx/window/embedding/f0;", "()Landroidx/window/embedding/f0;", "Landroidx/window/embedding/l;", "()Landroidx/window/embedding/l;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d f64686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f64687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final f0 f64688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final l f64689d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f64685f = "z3";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f64684e = new b();

    /* JADX INFO: compiled from: SplitAttributes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/window/embedding/z3$b;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SplitAttributes.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Landroidx/window/embedding/z3$c;", "", "", "description", "", "value", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "b", "I", "c", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f64694c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64695d = new c("LOCALE", 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64696e = new c("LEFT_TO_RIGHT", 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64697f = new c("RIGHT_TO_LEFT", 2);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64698g = new c("TOP_TO_BOTTOM", 3);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64699h = new c("BOTTOM_TO_TOP", 4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64701b;

        /* JADX INFO: compiled from: SplitAttributes.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Landroidx/window/embedding/z3$c$a;", "", "<init>", "()V", "", "value", "Landroidx/window/embedding/z3$c;", "a", "(I)Landroidx/window/embedding/z3$c;", "LOCALE", "Landroidx/window/embedding/z3$c;", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "TOP_TO_BOTTOM", "BOTTOM_TO_TOP", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @JvmStatic
            @qd.l
            public final c a(@androidx.annotation.g0(from = 0, to = 4) int i10) {
                c cVar = c.f64696e;
                if (i10 == cVar.b()) {
                    return cVar;
                }
                c cVar2 = c.f64697f;
                if (i10 == cVar2.b()) {
                    return cVar2;
                }
                c cVar3 = c.f64695d;
                if (i10 == cVar3.b()) {
                    return cVar3;
                }
                c cVar4 = c.f64698g;
                if (i10 == cVar4.b()) {
                    return cVar4;
                }
                c cVar5 = c.f64699h;
                if (i10 == cVar5.b()) {
                    return cVar5;
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined value:", i10));
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private c(String str, int i10) {
            this.f64700a = str;
            this.f64701b = i10;
        }

        @JvmStatic
        @qd.l
        public static final c a(@androidx.annotation.g0(from = 0, to = 4) int i10) {
            return f64694c.a(i10);
        }

        public final int b() {
            return this.f64701b;
        }

        public boolean equals(@qd.m Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f64700a, cVar.f64700a) && this.f64701b == cVar.f64701b;
        }

        public int hashCode() {
            return (this.f64700a.hashCode() * 31) + this.f64701b;
        }

        @qd.l
        public String toString() {
            return this.f64700a;
        }
    }

    /* JADX INFO: compiled from: SplitAttributes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/z3$d;", "", "", "description", "", "value", "<init>", "(Ljava/lang/String;F)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "b", "F", "()F", "c", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f64702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64705f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f64707b;

        /* JADX INFO: compiled from: SplitAttributes.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/window/embedding/z3$d$a;", "", "<init>", "()V", "", "ratio", "Landroidx/window/embedding/z3$d;", "c", "(F)Landroidx/window/embedding/z3$d;", "value", "b", "SPLIT_TYPE_EXPAND", "Landroidx/window/embedding/z3$d;", "SPLIT_TYPE_EQUAL", "SPLIT_TYPE_HINGE", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean d(float f10, float f11) {
                double d10 = f10;
                return 0.0d <= d10 && d10 <= 1.0d && !ArraysKt.B8(new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}, Float.valueOf(f10));
            }

            @qd.l
            @SuppressLint({"Range"})
            public final d b(@androidx.annotation.x(from = 0.0d, to = 1.0d, toInclusive = false) float f10) {
                d dVar = d.f64703d;
                return f10 == dVar.b() ? dVar : c(f10);
            }

            @JvmStatic
            @qd.l
            public final d c(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) final float f10) {
                m.a aVar = androidx.window.core.m.f64311a;
                Float fValueOf = Float.valueOf(f10);
                String str = z3.f64685f;
                Intrinsics.o(str, "access$getTAG$cp(...)");
                Object objA = m.a.b(aVar, fValueOf, str, androidx.window.core.o.STRICT, null, 4, null).c("Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1.", new Function1() { // from class: androidx.window.embedding.a4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(z3.d.a.d(f10, ((Float) obj).floatValue()));
                    }
                }).a();
                Intrinsics.m(objA);
                float fFloatValue = ((Number) objA).floatValue();
                return new d("ratio:" + fFloatValue, fFloatValue);
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            a aVar = new a();
            f64702c = aVar;
            f64703d = new d("expandContainers", 0.0f);
            f64704e = aVar.c(0.5f);
            f64705f = new d("hinge", -1.0f);
        }

        public d(@qd.l String description, float f10) {
            Intrinsics.p(description, "description");
            this.f64706a = description;
            this.f64707b = f10;
        }

        @JvmStatic
        @qd.l
        public static final d c(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
            return f64702c.c(f10);
        }

        @qd.l
        public final String a() {
            return this.f64706a;
        }

        public final float b() {
            return this.f64707b;
        }

        public boolean equals(@qd.m Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f64707b == dVar.f64707b && Intrinsics.g(this.f64706a, dVar.f64706a);
        }

        public int hashCode() {
            return (Float.hashCode(this.f64707b) * 31) + this.f64706a.hashCode();
        }

        @qd.l
        public String toString() {
            return this.f64706a;
        }
    }

    public /* synthetic */ z3(d dVar, c cVar, f0 f0Var, l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, cVar, f0Var, lVar);
    }

    @qd.l
    public final f0 b() {
        return this.f64688c;
    }

    @qd.l
    public final l c() {
        return this.f64689d;
    }

    @qd.l
    public final c d() {
        return this.f64687b;
    }

    @qd.l
    public final d e() {
        return this.f64686a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return Intrinsics.g(this.f64686a, z3Var.f64686a) && Intrinsics.g(this.f64687b, z3Var.f64687b) && Intrinsics.g(this.f64688c, z3Var.f64688c) && Intrinsics.g(this.f64689d, z3Var.f64689d);
    }

    public int hashCode() {
        return this.f64689d.hashCode() + ((this.f64688c.hashCode() + ((this.f64687b.hashCode() + (this.f64686a.hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return z3.class.getSimpleName() + ":{splitType=" + this.f64686a + ", layoutDir=" + this.f64687b + ", animationParams=" + this.f64688c + ", dividerAttributes=" + this.f64689d + " }";
    }

    private z3(d dVar, c cVar, f0 f0Var, l lVar) {
        this.f64686a = dVar;
        this.f64687b = cVar;
        this.f64688c = f0Var;
        this.f64689d = lVar;
    }

    /* JADX INFO: compiled from: SplitAttributes.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/window/embedding/z3$a;", "", "<init>", "()V", "Landroidx/window/embedding/z3;", "original", "(Landroidx/window/embedding/z3;)V", "Landroidx/window/embedding/z3$d;", "type", "e", "(Landroidx/window/embedding/z3$d;)Landroidx/window/embedding/z3$a;", "Landroidx/window/embedding/z3$c;", "layoutDirection", "d", "(Landroidx/window/embedding/z3$c;)Landroidx/window/embedding/z3$a;", "Landroidx/window/embedding/f0;", "params", "b", "(Landroidx/window/embedding/f0;)Landroidx/window/embedding/z3$a;", "Landroidx/window/embedding/l;", "dividerAttributes", "c", "(Landroidx/window/embedding/l;)Landroidx/window/embedding/z3$a;", "a", "()Landroidx/window/embedding/z3;", "Landroidx/window/embedding/z3$d;", "splitType", "Landroidx/window/embedding/z3$c;", "Landroidx/window/embedding/f0;", "animationParams", "Landroidx/window/embedding/l;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSplitAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitAttributes.kt\nandroidx/window/embedding/SplitAttributes$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n1#2:479\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private d f64690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private c f64691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private f0 f64692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private l f64693d;

        public a() {
            this.f64690a = d.f64704e;
            this.f64691b = c.f64695d;
            this.f64692c = new f0.b().a();
            this.f64693d = l.f64533e;
        }

        @qd.l
        public final z3 a() {
            return new z3(this.f64690a, this.f64691b, this.f64692c, this.f64693d, null);
        }

        @androidx.window.c(version = 5)
        @qd.l
        public final a b(@qd.l f0 params) {
            Intrinsics.p(params, "params");
            this.f64692c = params;
            return this;
        }

        @androidx.window.c(version = 6)
        @qd.l
        public final a c(@qd.l l dividerAttributes) {
            Intrinsics.p(dividerAttributes, "dividerAttributes");
            this.f64693d = dividerAttributes;
            return this;
        }

        @qd.l
        public final a d(@qd.l c layoutDirection) {
            Intrinsics.p(layoutDirection, "layoutDirection");
            this.f64691b = layoutDirection;
            return this;
        }

        @qd.l
        public final a e(@qd.l d type) {
            Intrinsics.p(type, "type");
            this.f64690a = type;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@qd.l z3 original) {
            this();
            Intrinsics.p(original, "original");
            e(original.e());
            d(original.d());
            b(original.b());
            c(original.c());
        }
    }

    /* synthetic */ z3(d dVar, c cVar, f0 f0Var, l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? d.f64704e : dVar, (i10 & 2) != 0 ? c.f64695d : cVar, (i10 & 4) != 0 ? new f0.b().a() : f0Var, (i10 & 8) != 0 ? l.f64533e : lVar);
    }
}