package androidx.compose.animation;

import androidx.compose.animation.a2;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001:\u0005789:;J#\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u0002*\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0007J-\u0010\f\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¢\u0006\u0004\b\f\u0010\rJU\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJs\u0010!\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b!\u0010\"JU\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006<À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/b2;", "Landroidx/compose/ui/layout/b1;", "Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "", "enabled", "z", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "w", "", "zIndexInOverlay", "renderInOverlay", "e0", "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/b2$e;", "sharedContentState", "Landroidx/compose/animation/q;", "animatedVisibilityScope", "Landroidx/compose/animation/y;", "boundsTransform", "Landroidx/compose/animation/b2$b;", "placeholderSize", "renderInOverlayDuringTransition", "Landroidx/compose/animation/b2$a;", "clipInOverlayDuringTransition", "b0", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "Landroidx/compose/animation/b2$c;", "resizeMode", "l0", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "visible", "P", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/j5;", "clipShape", "q0", "(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;", "", "key", "W", "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;", "Landroidx/compose/animation/b2$d;", "config", "L", "(Ljava/lang/Object;Landroidx/compose/animation/b2$d;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;", "S", "()Landroidx/compose/animation/b2$d;", "o", "()Z", "isTransitionActive", "b", "c", "a", "e", "d", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1#3:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n*L\n853#1:1623,6\n*E\n"})
public interface b2 extends androidx.compose.ui.layout.b1 {

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/animation/b2$a;", "", "Landroidx/compose/animation/b2$e;", "sharedContentState", "Lo0/j;", "bounds", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/d4;", "a", "(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.m
        d4 a(@qd.l e eVar, @qd.l o0.j jVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar2);
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/b2$b;", "", "Landroidx/compose/ui/unit/v;", "contentSize", "animatedSize", "a", "(JJ)J", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f6322a = a.f6323a;

        /* JADX INFO: compiled from: SharedTransitionScope.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, d2 = {"Landroidx/compose/animation/b2$b$a;", "", "<init>", "()V", "Landroidx/compose/animation/b2$b;", "b", "Landroidx/compose/animation/b2$b;", "a", "()Landroidx/compose/animation/b2$b;", "AnimatedSize", "c", "ContentSize", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f6323a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private static final b f6324b = C0032a.f6326b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.l
            private static final b f6325c = C0033b.f6327b;

            /* JADX INFO: renamed from: androidx.compose.animation.b2$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SharedTransitionScope.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "<unused var>", "animatedSize", "a", "(JJ)J"}, k = 3, mv = {2, 1, 0})
            static final class C0032a implements b {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0032a f6326b = new C0032a();

                C0032a() {
                }

                @Override // androidx.compose.animation.b2.b
                public final long a(long j10, long j11) {
                    return j11;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.animation.b2$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SharedTransitionScope.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "contentSize", "<unused var>", "a", "(JJ)J"}, k = 3, mv = {2, 1, 0})
            static final class C0033b implements b {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0033b f6327b = new C0033b();

                C0033b() {
                }

                @Override // androidx.compose.animation.b2.b
                public final long a(long j10, long j11) {
                    return j10;
                }
            }

            private a() {
            }

            @qd.l
            public final b a() {
                return f6324b;
            }

            @qd.l
            public final b b() {
                return f6325c;
            }
        }

        long a(long j10, long j11);
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/b2$c;", "", "a", "Landroidx/compose/animation/m1;", "Landroidx/compose/animation/q1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f6328a = a.f6329a;

        /* JADX INFO: compiled from: SharedTransitionScope.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/animation/b2$c$a;", "", "<init>", "()V", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/animation/b2$c;", "b", "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)Landroidx/compose/animation/b2$c;", "Landroidx/compose/animation/b2$c;", "a", "()Landroidx/compose/animation/b2$c;", "RemeasureToBounds", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f6329a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private static final c f6330b = m1.f7377b;

            private a() {
            }

            public static c c(a aVar, androidx.compose.ui.layout.n nVar, androidx.compose.ui.e eVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    nVar = androidx.compose.ui.layout.n.f34236a.g();
                }
                if ((i10 & 2) != 0) {
                    eVar = androidx.compose.ui.e.f31990a.i();
                }
                aVar.getClass();
                return d2.a(nVar, eVar);
            }

            @qd.l
            public final c a() {
                return f6330b;
            }

            @qd.l
            public final c b(@qd.l androidx.compose.ui.layout.n nVar, @qd.l androidx.compose.ui.e eVar) {
                return d2.a(nVar, eVar);
            }
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u00020\t*\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/b2$d;", "", "Landroidx/compose/animation/b2$e;", "Lo0/j;", "targetBoundsBeforeRemoval", "Lo0/n;", "sharedTransitionLayoutSize", "c", "(Landroidx/compose/animation/b2$e;Lo0/j;J)Lo0/j;", "", "a", "(Landroidx/compose/animation/b2$e;)Z", "isEnabled", "b", "()Z", "shouldKeepEnabledForOngoingAnimation", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface d {
        default boolean a(@qd.l e eVar) {
            return true;
        }

        default boolean b() {
            return true;
        }

        @qd.m
        default o0.j c(@qd.l e eVar, @qd.l o0.j jVar, long j10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function0<Boolean> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(b2.this.o());
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function0<Boolean> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(b2.this.o());
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "", "d", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<androidx.compose.ui.unit.v, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f6337b = new h(1);

        h() {
            super(1);
        }

        public final Boolean d(long j10) {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.unit.v vVar) {
            vVar.getClass();
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "it", "", "d", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function2<t2.a, androidx.compose.ui.layout.j0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f6338b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Function0<Boolean> function0) {
            super(2);
            this.f6338b = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t2.a aVar, androidx.compose.ui.layout.j0 j0Var) {
            return this.f6338b.invoke();
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "m", "Landroidx/compose/ui/unit/c;", "c", "Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function3<androidx.compose.ui.layout.h, androidx.compose.ui.layout.e1, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f6339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f6340c;

        /* JADX INFO: compiled from: SharedTransitionScope.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0<Boolean> f6341b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.layout.t2 f6342c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b2 f6343d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function0<Boolean> function0, androidx.compose.ui.layout.t2 t2Var, b2 b2Var) {
                super(1);
                this.f6341b = function0;
                this.f6342c = t2Var;
                this.f6343d = b2Var;
            }

            public final void d(t2.a aVar) {
                if (!this.f6341b.invoke().booleanValue()) {
                    t2.a.P(aVar, this.f6342c, 0, 0, 0.0f, 4, null);
                    return;
                }
                androidx.compose.ui.layout.j0 j0VarX = aVar.X();
                if (j0VarX == null) {
                    t2.a.P(aVar, this.f6342c, 0, 0, 0.0f, 4, null);
                    return;
                }
                b2 b2Var = this.f6343d;
                t2.a.T(aVar, this.f6342c, androidx.compose.ui.unit.s.g(o0.g.v(j0VarX.w0(b2Var.T(aVar), o0.g.v(androidx.compose.ui.layout.b1.Y(b2Var, b2Var.T(aVar), j0VarX, 0L, false, 6, null), androidx.compose.ui.layout.j0.F0(b2Var.T(aVar), j0VarX, 0L, false, 6, null))), androidx.compose.ui.layout.j0.F0(j0VarX, b2Var.T(aVar), 0L, false, 6, null))), 0.0f, 2, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Function0<Boolean> function0, b2 b2Var) {
            super(3);
            this.f6339b = function0;
            this.f6340c = b2Var;
        }

        public final androidx.compose.ui.layout.g1 d(androidx.compose.ui.layout.h hVar, androidx.compose.ui.layout.e1 e1Var, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
            return androidx.compose.ui.layout.h1.h8(hVar, t2VarZ0.w1(), t2VarZ0.t1(), null, new a(this.f6339b, t2VarZ0, this.f6340c), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.layout.g1 r(androidx.compose.ui.layout.h hVar, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
            return d(hVar, e1Var, cVar.x());
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function0<Boolean> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(b2.this.o());
        }
    }

    static androidx.compose.ui.g0 G(b2 b2Var, androidx.compose.ui.g0 g0Var, e eVar, q qVar, n0 n0Var, p0 p0Var, y yVar, c cVar, b bVar, boolean z10, float f10, a aVar, int i10, Object obj) {
        c cVarA;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedBounds");
        }
        n0 n0VarP = (i10 & 4) != 0 ? l0.p(null, 0.0f, 3, null) : n0Var;
        p0 p0VarR = (i10 & 8) != 0 ? l0.r(null, 0.0f, 3, null) : p0Var;
        y yVarC = (i10 & 16) != 0 ? a2.f6305a.c() : yVar;
        if ((i10 & 32) != 0) {
            c.a aVar2 = c.f6328a;
            androidx.compose.ui.layout.n nVarG = androidx.compose.ui.layout.n.f34236a.g();
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            aVar2.getClass();
            cVarA = d2.a(nVarG, eVarI);
        } else {
            cVarA = cVar;
        }
        return b2Var.l0(g0Var, eVar, qVar, n0VarP, p0VarR, yVarC, cVarA, (i10 & 64) != 0 ? b.f6322a.b() : bVar, (i10 & 128) != 0 ? true : z10, (i10 & 256) != 0 ? 0.0f : f10, (i10 & 512) != 0 ? d2.f7073b : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.g0 M(b2 b2Var, androidx.compose.ui.g0 g0Var, float f10, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderInSharedTransitionScopeOverlay");
        }
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            function0 = b2Var.new f();
        }
        return b2Var.e0(g0Var, f10, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.g0 c0(b2 b2Var, androidx.compose.ui.g0 g0Var, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skipToLookaheadSize");
        }
        if ((i10 & 1) != 0) {
            function0 = b2Var.new k();
        }
        return b2Var.z(g0Var, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.g0 h0(b2 b2Var, androidx.compose.ui.g0 g0Var, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skipToLookaheadPosition");
        }
        if ((i10 & 1) != 0) {
            function0 = b2Var.new g();
        }
        return b2Var.w(g0Var, function0);
    }

    static /* synthetic */ androidx.compose.ui.g0 i(b2 b2Var, androidx.compose.ui.g0 g0Var, e eVar, q qVar, y yVar, b bVar, boolean z10, float f10, a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElement");
        }
        if ((i10 & 4) != 0) {
            yVar = a2.f6305a.c();
        }
        y yVar2 = yVar;
        if ((i10 & 8) != 0) {
            bVar = b.f6322a.b();
        }
        return b2Var.b0(g0Var, eVar, qVar, yVar2, bVar, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? 0.0f : f10, (i10 & 64) != 0 ? d2.f7073b : aVar);
    }

    static /* synthetic */ androidx.compose.ui.g0 j0(b2 b2Var, androidx.compose.ui.g0 g0Var, e eVar, boolean z10, y yVar, b bVar, boolean z11, float f10, a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElementWithCallerManagedVisibility");
        }
        if ((i10 & 4) != 0) {
            yVar = a2.f6305a.c();
        }
        y yVar2 = yVar;
        if ((i10 & 8) != 0) {
            bVar = b.f6322a.b();
        }
        return b2Var.P(g0Var, eVar, z10, yVar2, bVar, (i10 & 16) != 0 ? true : z11, (i10 & 32) != 0 ? 0.0f : f10, (i10 & 64) != 0 ? d2.f7073b : aVar);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 48449, key = -148945892, startOffset = 48150)
    @qd.l
    @androidx.compose.runtime.q
    default e L(@qd.l Object obj, @qd.l d dVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-148945892);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-148945892, i10, -1, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:850)");
        }
        boolean zM = h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new e(obj, dVar);
            h0Var.h0(objR0);
        }
        e eVar = (e) objR0;
        eVar.k(dVar);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return eVar;
    }

    @qd.l
    androidx.compose.ui.g0 P(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e eVar, boolean z10, @qd.l y yVar, @qd.l b bVar, boolean z11, float f10, @qd.l a aVar);

    @qd.l
    default d S() {
        return a0.f6304a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 47196, key = 800730162, startOffset = 47048)
    @qd.l
    @androidx.compose.runtime.q
    default e W(@qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(800730162);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(800730162, i10, -1, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:828)");
        }
        e eVarL = L(obj, a2.a.f6308a, h0Var, ((i10 << 3) & 896) | (i10 & 14) | 48);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return eVarL;
    }

    @qd.l
    androidx.compose.ui.g0 b0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e eVar, @qd.l q qVar, @qd.l y yVar, @qd.l b bVar, boolean z10, float f10, @qd.l a aVar);

    @qd.l
    androidx.compose.ui.g0 e0(@qd.l androidx.compose.ui.g0 g0Var, float f10, @qd.l Function0<Boolean> function0);

    @qd.l
    androidx.compose.ui.g0 l0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e eVar, @qd.l q qVar, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l y yVar, @qd.l c cVar, @qd.l b bVar, boolean z10, float f10, @qd.l a aVar);

    boolean o();

    @qd.l
    a q0(@qd.l j5 j5Var);

    @qd.l
    default androidx.compose.ui.g0 w(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function0<Boolean> function0) {
        return androidx.compose.ui.layout.d1.c(g0Var, h.f6337b, new i(function0), new j(function0, this));
    }

    @qd.l
    androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function0<Boolean> function0);

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R/\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010!\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010%\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0013\u0010(\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\b\f\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/animation/b2$e;", "", "key", "Landroidx/compose/animation/b2$d;", "config", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/b2$d;)V", "Landroidx/compose/ui/unit/d0;", "initialVelocity", "", "j", "(J)V", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/animation/b2$d;", "k", "(Landroidx/compose/animation/b2$d;)V", "Landroidx/compose/animation/x1;", "c", "()Landroidx/compose/animation/x1;", "l", "(Landroidx/compose/animation/x1;)V", "internalState", "e", "nonNullInternalState", "", "g", "()Z", "isAnimating", "h", "isEnabledByUser", "i", "isMatchFound", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "clipPathInOverlay", "f", "()Landroidx/compose/animation/b2$e;", "parentSharedContentState", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope$SharedContentState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n85#2:1623\n117#2,2:1624\n85#2:1627\n117#2,2:1628\n1#3:1626\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope$SharedContentState\n*L\n870#1:1623\n870#1:1624,2\n927#1:1627\n927#1:1628,2\n*E\n"})
    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f6331d = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f6332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e5 f6333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e5 f6334c;

        public e(@qd.l Object obj, @qd.l d dVar) {
            this.f6332a = obj;
            this.f6333b = y8.g(dVar, null, 2, null);
            this.f6334c = y8.g(null, null, 2, null);
        }

        private final x1 e() {
            x1 x1VarC = c();
            if (x1VarC != null) {
                return x1VarC;
            }
            throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
        }

        @qd.m
        public final d4 a() {
            return e().f();
        }

        @qd.l
        public final d b() {
            return (d) this.f6333b.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.m
        public final x1 c() {
            return (x1) this.f6334c.getValue();
        }

        @qd.l
        public final Object d() {
            return this.f6332a;
        }

        @qd.m
        public final e f() {
            x1 x1VarA = e().a();
            if (x1VarA != null) {
                return x1VarA.s();
            }
            return null;
        }

        public final boolean g() {
            t tVarD;
            x1 x1VarC = c();
            return ((x1VarC == null || (tVarD = x1VarC.d()) == null) ? null : tVarD.e()) != null;
        }

        public final boolean h() {
            b().getClass();
            return true;
        }

        public final boolean i() {
            w1 w1VarM;
            x1 x1VarC = c();
            if (x1VarC == null || (w1VarM = x1VarC.m()) == null) {
                return false;
            }
            return w1VarM.h();
        }

        public final void j(long j10) {
            x1 x1VarE = e();
            b().getClass();
            x1VarE.m().x(j10);
        }

        public final void k(@qd.l d dVar) {
            this.f6333b.setValue(dVar);
        }

        public final void l(@qd.m x1 x1Var) {
            this.f6334c.setValue(x1Var);
        }

        public /* synthetic */ e(Object obj, d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i10 & 2) != 0 ? a2.a.f6308a : dVar);
        }
    }
}