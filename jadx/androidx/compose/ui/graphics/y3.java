package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Outline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/y3;", "", "<init>", "()V", "Lo0/j;", "a", "()Lo0/j;", "bounds", "b", "c", "Landroidx/compose/ui/graphics/y3$a;", "Landroidx/compose/ui/graphics/y3$b;", "Landroidx/compose/ui/graphics/y3$c;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f33484a = 0;

    /* JADX INFO: compiled from: Outline.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/y3$a;", "Landroidx/compose/ui/graphics/y3;", "Landroidx/compose/ui/graphics/d4;", "path", "<init>", "(Landroidx/compose/ui/graphics/d4;)V", "b", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "Lo0/j;", "a", "()Lo0/j;", "bounds", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a extends y3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f33485c = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final d4 f33486b;

        public a(@qd.l d4 d4Var) {
            super(null);
            this.f33486b = d4Var;
        }

        @Override // androidx.compose.ui.graphics.y3
        @qd.l
        public o0.j a() {
            return this.f33486b.getBounds();
        }

        @qd.l
        public final d4 b() {
            return this.f33486b;
        }
    }

    /* JADX INFO: compiled from: Outline.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/y3$b;", "Landroidx/compose/ui/graphics/y3;", "Lo0/j;", "rect", "<init>", "(Lo0/j;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Lo0/j;", "()Lo0/j;", "a", "bounds", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends y3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f33487c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final o0.j f33488b;

        public b(@qd.l o0.j jVar) {
            super(null);
            this.f33488b = jVar;
        }

        @Override // androidx.compose.ui.graphics.y3
        @qd.l
        public o0.j a() {
            return this.f33488b;
        }

        @qd.l
        public final o0.j b() {
            return this.f33488b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.g(this.f33488b, ((b) obj).f33488b);
        }

        public int hashCode() {
            return this.f33488b.hashCode();
        }
    }

    /* JADX INFO: compiled from: Outline.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/y3$c;", "Landroidx/compose/ui/graphics/y3;", "Lo0/l;", "roundRect", "<init>", "(Lo0/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Lo0/l;", "()Lo0/l;", "Landroidx/compose/ui/graphics/d4;", "c", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "roundRectPath", "Lo0/j;", "a", "()Lo0/j;", "bounds", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/Outline$Rounded\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
    public static final class c extends y3 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f33489d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final o0.l f33490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final d4 f33491c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@qd.l o0.l lVar) {
            super(0 == true ? 1 : 0);
            d4 d4Var = null;
            this.f33490b = lVar;
            if (!o0.m.q(lVar)) {
                d4 d4VarA = c1.a();
                d4.A(d4VarA, lVar, null, 2, null);
                d4Var = d4VarA;
            }
            this.f33491c = d4Var;
        }

        @Override // androidx.compose.ui.graphics.y3
        @qd.l
        public o0.j a() {
            return o0.m.g(this.f33490b);
        }

        @qd.l
        public final o0.l b() {
            return this.f33490b;
        }

        @qd.m
        public final d4 c() {
            return this.f33491c;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.g(this.f33490b, ((c) obj).f33490b);
        }

        public int hashCode() {
            return this.f33490b.hashCode();
        }
    }

    public /* synthetic */ y3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @qd.l
    public abstract o0.j a();

    private y3() {
    }
}