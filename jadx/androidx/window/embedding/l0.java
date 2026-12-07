package androidx.window.embedding;

import android.graphics.Rect;
import androidx.annotation.c1;
import androidx.window.layout.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EmbeddingBounds.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0003\"!%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001c\u0010\fJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\tH\u0001¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\tH\u0001¢\u0006\u0004\b!\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b%\u0010(¨\u0006)"}, d2 = {"Landroidx/window/embedding/l0;", "", "Landroidx/window/embedding/l0$a;", "alignment", "Landroidx/window/embedding/l0$c;", "width", "height", "<init>", "(Landroidx/window/embedding/l0$a;Landroidx/window/embedding/l0$c;Landroidx/window/embedding/l0$c;)V", "Landroidx/window/layout/v;", "", "g", "(Landroidx/window/layout/v;)Z", "h", "Landroidx/window/layout/c;", "d", "(Landroidx/window/layout/v;)Landroidx/window/layout/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "windowLayoutInfo", "j", "i", "Landroidx/window/core/c;", "parentContainerBounds", "f", "(Landroidx/window/core/c;Landroidx/window/layout/v;)I", "c", "a", "Landroidx/window/embedding/l0$a;", "()Landroidx/window/embedding/l0$a;", "b", "Landroidx/window/embedding/l0$c;", "e", "()Landroidx/window/embedding/l0$c;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEmbeddingBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingBounds.kt\nandroidx/window/embedding/EmbeddingBounds\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,448:1\n808#2,11:449\n*S KotlinDebug\n*F\n+ 1 EmbeddingBounds.kt\nandroidx/window/embedding/EmbeddingBounds\n*L\n106#1:449,11\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final b f64552d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l0 f64553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l0 f64554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l0 f64555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l0 f64556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l0 f64557i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f64558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f64559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f64560c;

    /* JADX INFO: compiled from: EmbeddingBounds.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0013\b\u0000\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Landroidx/window/embedding/l0$a;", "", "", "value", "<init>", "(I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0632a f64561b = new C0632a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64562c = new a(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64563d = new a(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64564e = new a(2);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64565f = new a(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64566a;

        /* JADX INFO: renamed from: androidx.window.embedding.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmbeddingBounds.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/window/embedding/l0$a$a;", "", "<init>", "()V", "Landroidx/window/embedding/l0$a;", "ALIGN_LEFT", "Landroidx/window/embedding/l0$a;", "ALIGN_TOP", "ALIGN_RIGHT", "ALIGN_BOTTOM", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0632a {
            private C0632a() {
            }

            public C0632a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(@androidx.annotation.g0(from = 0, to = 3) int i10) {
            this.f64566a = i10;
            if (i10 < 0 || i10 >= 4) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public final int a() {
            return this.f64566a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f64566a == ((a) obj).f64566a;
        }

        public int hashCode() {
            return this.f64566a;
        }

        @qd.l
        public String toString() {
            int i10 = this.f64566a;
            if (i10 == 0) {
                return "left";
            }
            if (i10 == 1) {
                return "top";
            }
            if (i10 == 2) {
                return "right";
            }
            if (i10 == 3) {
                return "bottom";
            }
            return "unknown position:" + this.f64566a;
        }
    }

    /* JADX INFO: compiled from: EmbeddingBounds.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Landroidx/window/embedding/l0$b;", "", "<init>", "()V", "Landroidx/window/core/c;", "", "dx", "dy", "a", "(Landroidx/window/core/c;II)Landroidx/window/core/c;", "Landroidx/window/embedding/l0;", "embeddingBounds", "parentContainerBounds", "Landroidx/window/layout/v;", "windowLayoutInfo", "b", "(Landroidx/window/embedding/l0;Landroidx/window/core/c;Landroidx/window/layout/v;)Landroidx/window/core/c;", "Landroidx/window/embedding/k1;", "parentContainerInfo", "c", "(Landroidx/window/embedding/l0;Landroidx/window/embedding/k1;)Landroidx/window/core/c;", "BOUNDS_EXPANDED", "Landroidx/window/embedding/l0;", "BOUNDS_HINGE_TOP", "BOUNDS_HINGE_LEFT", "BOUNDS_HINGE_BOTTOM", "BOUNDS_HINGE_RIGHT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        private final androidx.window.core.c a(androidx.window.core.c cVar, int i10, int i11) {
            return new androidx.window.core.c(cVar.d() + i10, cVar.f() + i11, cVar.e() + i10, cVar.b() + i11);
        }

        @qd.l
        @androidx.annotation.m1
        public final androidx.window.core.c b(@qd.l l0 embeddingBounds, @qd.l androidx.window.core.c parentContainerBounds, @qd.l androidx.window.layout.v windowLayoutInfo) {
            c cVarE;
            c cVarB;
            Intrinsics.p(embeddingBounds, "embeddingBounds");
            Intrinsics.p(parentContainerBounds, "parentContainerBounds");
            Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
            c cVarE2 = embeddingBounds.e();
            c cVar = c.f64568c;
            if (Intrinsics.g(cVarE2, cVar) && Intrinsics.g(embeddingBounds.b(), cVar)) {
                androidx.window.core.c.f64276e.getClass();
                return androidx.window.core.c.a();
            }
            if (embeddingBounds.j(windowLayoutInfo)) {
                c.f64567b.getClass();
                cVarE = new c.d(0.5f);
            } else {
                cVarE = embeddingBounds.e();
            }
            if (embeddingBounds.i(windowLayoutInfo)) {
                c.f64567b.getClass();
                cVarB = new c.d(0.5f);
            } else {
                cVarB = embeddingBounds.b();
            }
            l0 l0Var = new l0(embeddingBounds.a(), cVarE, cVarB);
            int iF = l0Var.f(parentContainerBounds, windowLayoutInfo);
            int iC = l0Var.c(parentContainerBounds, windowLayoutInfo);
            int iG = parentContainerBounds.g();
            int iC2 = parentContainerBounds.c();
            if (iF == iG && iC == iC2) {
                androidx.window.core.c.f64276e.getClass();
                return androidx.window.core.c.a();
            }
            androidx.window.core.c cVar2 = new androidx.window.core.c(0, 0, iF, iC);
            a aVarA = embeddingBounds.a();
            if (Intrinsics.g(aVarA, a.f64563d)) {
                return l0.f64552d.a(cVar2, (iG - iF) / 2, 0);
            }
            if (Intrinsics.g(aVarA, a.f64562c)) {
                return l0.f64552d.a(cVar2, 0, (iC2 - iC) / 2);
            }
            if (Intrinsics.g(aVarA, a.f64565f)) {
                return l0.f64552d.a(cVar2, (iG - iF) / 2, iC2 - iC);
            }
            if (Intrinsics.g(aVarA, a.f64564e)) {
                return l0.f64552d.a(cVar2, iG - iF, (iC2 - iC) / 2);
            }
            throw new IllegalArgumentException("Unknown alignment: " + embeddingBounds.a());
        }

        @qd.l
        public final androidx.window.core.c c(@qd.l l0 embeddingBounds, @qd.l k1 parentContainerInfo) {
            Intrinsics.p(embeddingBounds, "embeddingBounds");
            Intrinsics.p(parentContainerInfo, "parentContainerInfo");
            return b(embeddingBounds, parentContainerInfo.i(), parentContainerInfo.j());
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: EmbeddingBounds.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/window/embedding/l0$c;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final b f64567b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64568c = new d(1.0f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64569d = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64570a;

        /* JADX INFO: compiled from: EmbeddingBounds.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/window/embedding/l0$c$a", "Landroidx/window/embedding/l0$c;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a extends c {
            a() {
                super("hinge");
            }
        }

        /* JADX INFO: compiled from: EmbeddingBounds.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/window/embedding/l0$c$b;", "", "<init>", "()V", "", "value", "Landroidx/window/embedding/l0$c;", "a", "(I)Landroidx/window/embedding/l0$c;", "", "ratio", "b", "(F)Landroidx/window/embedding/l0$c;", "DIMENSION_EXPANDED", "Landroidx/window/embedding/l0$c;", "DIMENSION_HINGE", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            @JvmStatic
            @qd.l
            public final c a(@androidx.annotation.u0 @androidx.annotation.g0(from = 1) int i10) {
                return new C0633c(i10);
            }

            @JvmStatic
            @qd.l
            public final c b(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
                return new d(f10);
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: renamed from: androidx.window.embedding.l0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmbeddingBounds.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0080\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/window/embedding/l0$c$c;", "Landroidx/window/embedding/l0$c;", "", "value", "<init>", "(I)V", "dimen", "d", "(I)I", "e", "I", "()I", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmbeddingBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingBounds.kt\nandroidx/window/embedding/EmbeddingBounds$Dimension$Pixel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,448:1\n1#2:449\n*E\n"})
        public static final class C0633c extends c {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final int f64571e;

            public C0633c(@androidx.annotation.u0 @androidx.annotation.g0(from = 1) int i10) {
                super(android.support.v4.media.a.a("dimension in pixel:", i10));
                this.f64571e = i10;
                if (i10 < 1) {
                    throw new IllegalArgumentException("Pixel value must be a positive integer.");
                }
            }

            public final int d(int i10) {
                return this.f64571e - i10;
            }

            public final int e() {
                return this.f64571e;
            }
        }

        /* JADX INFO: compiled from: EmbeddingBounds.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0080\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/embedding/l0$c$d;", "Landroidx/window/embedding/l0$c;", "", "value", "<init>", "(F)V", "", "dimen", "e", "(I)I", "F", "d", "()F", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmbeddingBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingBounds.kt\nandroidx/window/embedding/EmbeddingBounds$Dimension$Ratio\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,448:1\n1#2:449\n*E\n"})
        public static final class d extends c {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final float f64572e;

            public d(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d) float f10) {
                super("dimension in ratio:" + f10);
                this.f64572e = f10;
                if (f10 <= 0.0d || f10 > 1.0d) {
                    throw new IllegalArgumentException("Ratio must be in range (0.0, 1.0]");
                }
            }

            public final float d() {
                return this.f64572e;
            }

            public final int e(int i10) {
                return (int) (this.f64572e * i10);
            }
        }

        public c(@qd.l String description) {
            Intrinsics.p(description, "description");
            this.f64570a = description;
        }

        @JvmStatic
        @qd.l
        public static final c b(@androidx.annotation.u0 @androidx.annotation.g0(from = 1) int i10) {
            f64567b.getClass();
            return new C0633c(i10);
        }

        @JvmStatic
        @qd.l
        public static final c c(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
            f64567b.getClass();
            return new d(f10);
        }

        @qd.l
        public final String a() {
            return this.f64570a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return Intrinsics.g(this.f64570a, ((c) obj).f64570a);
            }
            return false;
        }

        public int hashCode() {
            return this.f64570a.hashCode();
        }

        @qd.l
        public String toString() {
            return this.f64570a;
        }
    }

    static {
        a aVar = a.f64563d;
        c cVar = c.f64568c;
        f64553e = new l0(aVar, cVar, cVar);
        c cVar2 = c.f64569d;
        f64554f = new l0(aVar, cVar, cVar2);
        f64555g = new l0(a.f64562c, cVar2, cVar);
        f64556h = new l0(a.f64565f, cVar, cVar2);
        f64557i = new l0(a.f64564e, cVar2, cVar);
    }

    public l0(@qd.l a alignment, @qd.l c width, @qd.l c height) {
        Intrinsics.p(alignment, "alignment");
        Intrinsics.p(width, "width");
        Intrinsics.p(height, "height");
        this.f64558a = alignment;
        this.f64559b = width;
        this.f64560c = height;
    }

    private final androidx.window.layout.c d(androidx.window.layout.v vVar) {
        List<androidx.window.layout.a> listA = vVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof androidx.window.layout.c) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (androidx.window.layout.c) arrayList.get(0);
        }
        return null;
    }

    private final boolean g(androidx.window.layout.v vVar) {
        androidx.window.layout.c cVarD = d(vVar);
        if (cVarD == null) {
            return false;
        }
        return Intrinsics.g(cVarD.a(), c.b.f64787d);
    }

    private final boolean h(androidx.window.layout.v vVar) {
        androidx.window.layout.c cVarD = d(vVar);
        if (cVarD == null) {
            return false;
        }
        return Intrinsics.g(cVarD.a(), c.b.f64786c);
    }

    @qd.l
    public final a a() {
        return this.f64558a;
    }

    @qd.l
    public final c b() {
        return this.f64560c;
    }

    @androidx.annotation.u0
    public final int c(@qd.l androidx.window.core.c parentContainerBounds, @qd.l androidx.window.layout.v windowLayoutInfo) {
        Object dVar;
        Intrinsics.p(parentContainerBounds, "parentContainerBounds");
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        int iC = parentContainerBounds.c();
        if (i(windowLayoutInfo)) {
            c.f64567b.getClass();
            dVar = new c.d(0.5f);
        } else {
            dVar = this.f64560c;
        }
        if (dVar instanceof c.d) {
            return ((c.d) dVar).e(iC);
        }
        if (dVar instanceof c.C0633c) {
            return Math.min(iC, ((c.C0633c) dVar).e());
        }
        if (!Intrinsics.g(dVar, c.f64569d)) {
            throw new IllegalArgumentException("Unhandled width dimension=" + this.f64559b);
        }
        androidx.window.layout.c cVarD = d(windowLayoutInfo);
        Intrinsics.m(cVarD);
        Rect bounds = cVarD.getBounds();
        a aVar = this.f64558a;
        if (Intrinsics.g(aVar, a.f64563d)) {
            return bounds.top - parentContainerBounds.f();
        }
        if (Intrinsics.g(aVar, a.f64565f)) {
            return parentContainerBounds.b() - bounds.bottom;
        }
        throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + this + " taskBounds=" + parentContainerBounds + " windowLayoutInfo=" + windowLayoutInfo);
    }

    @qd.l
    public final c e() {
        return this.f64559b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.g(this.f64558a, l0Var.f64558a) && Intrinsics.g(this.f64559b, l0Var.f64559b) && Intrinsics.g(this.f64560c, l0Var.f64560c);
    }

    @androidx.annotation.u0
    public final int f(@qd.l androidx.window.core.c parentContainerBounds, @qd.l androidx.window.layout.v windowLayoutInfo) {
        Object dVar;
        Intrinsics.p(parentContainerBounds, "parentContainerBounds");
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        int iG = parentContainerBounds.g();
        if (j(windowLayoutInfo)) {
            c.f64567b.getClass();
            dVar = new c.d(0.5f);
        } else {
            dVar = this.f64559b;
        }
        if (dVar instanceof c.d) {
            return ((c.d) dVar).e(iG);
        }
        if (dVar instanceof c.C0633c) {
            return Math.min(iG, ((c.C0633c) dVar).e());
        }
        if (!Intrinsics.g(dVar, c.f64569d)) {
            throw new IllegalArgumentException("Unhandled width dimension=" + this.f64559b);
        }
        androidx.window.layout.c cVarD = d(windowLayoutInfo);
        Intrinsics.m(cVarD);
        Rect bounds = cVarD.getBounds();
        a aVar = this.f64558a;
        if (Intrinsics.g(aVar, a.f64562c)) {
            return bounds.left - parentContainerBounds.d();
        }
        if (Intrinsics.g(aVar, a.f64564e)) {
            return parentContainerBounds.e() - bounds.right;
        }
        throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + this + " taskBounds=" + parentContainerBounds + " windowLayoutInfo=" + windowLayoutInfo);
    }

    public int hashCode() {
        return this.f64560c.hashCode() + ((this.f64559b.hashCode() + (this.f64558a.hashCode() * 31)) * 31);
    }

    public final boolean i(@qd.l androidx.window.layout.v windowLayoutInfo) {
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        if (Intrinsics.g(this.f64560c, c.f64569d)) {
            return !g(windowLayoutInfo) || CollectionsKt.Q(a.f64562c, a.f64564e).contains(this.f64558a);
        }
        return false;
    }

    public final boolean j(@qd.l androidx.window.layout.v windowLayoutInfo) {
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        if (Intrinsics.g(this.f64559b, c.f64569d)) {
            return !h(windowLayoutInfo) || CollectionsKt.Q(a.f64563d, a.f64565f).contains(this.f64558a);
        }
        return false;
    }

    @qd.l
    public String toString() {
        return "Bounds:{alignment=" + this.f64558a + ", width=" + this.f64559b + ", height=" + this.f64560c + '}';
    }
}