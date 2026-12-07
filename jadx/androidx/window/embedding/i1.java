package androidx.window.embedding;

import androidx.annotation.c1;
import androidx.window.embedding.y0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OverlayCreateParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\n\rB\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/window/embedding/i1;", "", "", "tag", "Landroidx/window/embedding/y0;", "overlayAttributes", "<init>", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "b", "Landroidx/window/embedding/y0;", "()Landroidx/window/embedding/y0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f64461c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f64462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final y0 f64463b;

    /* JADX INFO: compiled from: OverlayCreateParams.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/window/embedding/i1$a;", "", "<init>", "()V", "", "tag", "c", "(Ljava/lang/String;)Landroidx/window/embedding/i1$a;", "Landroidx/window/embedding/y0;", "attrs", "b", "(Landroidx/window/embedding/y0;)Landroidx/window/embedding/i1$a;", "Landroidx/window/embedding/i1;", "a", "()Landroidx/window/embedding/i1;", "Ljava/lang/String;", "Landroidx/window/embedding/y0;", "launchAttrs", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOverlayCreateParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayCreateParams.kt\nandroidx/window/embedding/OverlayCreateParams$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f64464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private y0 f64465b;

        @qd.l
        public final i1 a() {
            String strA = this.f64464a;
            if (strA == null) {
                strA = i1.f64461c.a();
            }
            y0 y0VarA = this.f64465b;
            if (y0VarA == null) {
                y0VarA = new y0.a().a();
            }
            return new i1(strA, y0VarA);
        }

        @qd.l
        public final a b(@qd.l y0 attrs) {
            Intrinsics.p(attrs, "attrs");
            this.f64465b = attrs;
            return this;
        }

        @qd.l
        public final a c(@qd.l String tag) {
            Intrinsics.p(tag, "tag");
            this.f64464a = tag;
            return this;
        }
    }

    /* JADX INFO: compiled from: OverlayCreateParams.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/i1$b;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public final String a() {
            return StringsKt.H5(androidx.navigation.o0.a("toString(...)"), new IntRange(0, 32, 1));
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public i1() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @qd.l
    public static final String a() {
        return f64461c.a();
    }

    @qd.l
    public final y0 b() {
        return this.f64463b;
    }

    @qd.l
    public final String c() {
        return this.f64462a;
    }

    @qd.l
    public String toString() {
        return ((ClassReference) Reflection.d(i1.class)).V() + ":{ , tag=" + this.f64462a + ", attrs=" + this.f64463b + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public i1(@qd.l String tag) {
        this(tag, null, 2, 0 == true ? 1 : 0);
        Intrinsics.p(tag, "tag");
    }

    @JvmOverloads
    public i1(@qd.l String tag, @qd.l y0 overlayAttributes) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(overlayAttributes, "overlayAttributes");
        this.f64462a = tag;
        this.f64463b = overlayAttributes;
    }

    public /* synthetic */ i1(String str, y0 y0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f64461c.a() : str, (i10 & 2) != 0 ? new y0.a().a() : y0Var);
    }
}