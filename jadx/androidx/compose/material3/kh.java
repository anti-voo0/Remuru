package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IconButtonDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0006J7\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\rJ\u0013\u0010\u0014\u001a\u00020\u0004*\u00020\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001f\u0010\u0018JK\u0010 \u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010\u001cJ\u0013\u0010!\u001a\u00020\u0016*\u00020\u000eH\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u0006J7\u0010$\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u0016H\u0007¢\u0006\u0004\b%\u0010\u0018JK\u0010&\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b&\u0010\u001cJ\u000f\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010\u0006J7\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010\rJ\u000f\u0010)\u001a\u00020\u0016H\u0007¢\u0006\u0004\b)\u0010\u0018JK\u0010*\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b*\u0010\u001cJ\u000f\u0010+\u001a\u00020\u0004H\u0007¢\u0006\u0004\b+\u0010\u0006J7\u0010,\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b,\u0010\rJ\u001b\u0010-\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\u0004H\u0007¢\u0006\u0004\b.\u0010\u0006J7\u0010/\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b/\u0010\rJ\u0013\u00100\u001a\u00020\u0004*\u00020\u000eH\u0000¢\u0006\u0004\b0\u0010\u0015J\u000f\u00101\u001a\u00020\u0016H\u0007¢\u0006\u0004\b1\u0010\u0018JK\u00102\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b2\u0010\u001cJ\u001b\u00103\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b3\u0010\u001eJ\u000f\u00104\u001a\u00020\u0016H\u0007¢\u0006\u0004\b4\u0010\u0018JK\u00105\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b5\u0010\u001cJ\u0013\u00106\u001a\u00020\u0016*\u00020\u000eH\u0000¢\u0006\u0004\b6\u0010\"J!\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0007¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0007¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020:2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020:2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b@\u0010?J\u0019\u0010D\u001a\u00020C2\b\b\u0002\u0010B\u001a\u00020AH\u0000¢\u0006\u0004\bD\u0010ER\u0018\u0010G\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0015R\u0018\u0010I\u001a\u00020\u0016*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\"R\u0018\u0010K\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0015R\u0018\u0010M\u001a\u00020\u0016*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\"R\u0011\u0010Q\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010S\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0011\u0010U\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\bT\u0010P¨\u0006V"}, d2 = {"Landroidx/compose/material3/kh;", "", "<init>", "()V", "Landroidx/compose/material3/jh;", "x", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "y", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;", "Landroidx/compose/material3/o6;", "localContentColor", "a", "(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;", "z", "A", "b", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;", "Landroidx/compose/material3/oi;", "B", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;", "checkedContainerColor", "checkedContentColor", "C", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;", "c", "(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;", "D", "E", "d", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;", "i", "j", "k", "l", "m", "n", "o", "p", "G", "H", "e", "J", "K", "f", "M", "N", "g", "P", "Q", "h", "", "enabled", "checked", "Landroidx/compose/foundation/l1;", "L", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;", "O", "F", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;", "I", "Landroidx/compose/material3/kh$a;", "widthOption", "Landroidx/compose/ui/unit/m;", "R", "(I)J", "q", "defaultFilledIconButtonColors", "r", "defaultFilledIconToggleButtonColors", "s", "defaultFilledTonalIconButtonColors", "t", "defaultFilledTonalIconToggleButtonColors", "Landroidx/compose/ui/graphics/j5;", "w", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "standardShape", "u", "filledShape", "v", "outlinedShape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nIconButtonDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,916:1\n75#2:917\n75#2:918\n75#2:919\n75#2:921\n75#2:922\n75#2:923\n75#2:924\n75#2:925\n75#2:926\n75#2:927\n75#2:928\n75#2:929\n75#2:930\n1#3:920\n1282#4,6:931\n1282#4,6:937\n49#5:943\n49#5:944\n49#5:945\n49#5:947\n113#6:946\n*S KotlinDebug\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n*L\n44#1:917\n74#1:918\n80#1:919\n166#1:921\n197#1:922\n205#1:923\n515#1:924\n543#1:925\n549#1:926\n638#1:927\n669#1:928\n677#1:929\n820#1:930\n827#1:931,6\n845#1:937,6\n871#1:943\n874#1:944\n877#1:945\n881#1:947\n878#1:946\n*E\n"})
public final class kh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final kh f24333a = new kh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24334b = 0;

    /* JADX INFO: compiled from: IconButtonDefaults.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/kh$a;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @JvmInline
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0188a f24335b = new C0188a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f24336c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f24337d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f24338e = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24339a;

        /* JADX INFO: renamed from: androidx.compose.material3.kh$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IconButtonDefaults.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/material3/kh$a$a;", "", "<init>", "()V", "Landroidx/compose/material3/kh$a;", "Narrow", "I", "a", "()I", "Uniform", "b", "Wide", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0188a {
            private C0188a() {
            }

            public final int a() {
                return a.f24336c;
            }

            public final int b() {
                return a.f24337d;
            }

            public final int c() {
                return a.f24338e;
            }

            public C0188a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ a(int i10) {
            this.f24339a = i10;
        }

        public static final /* synthetic */ a d(int i10) {
            return new a(i10);
        }

        private static int e(int i10) {
            return i10;
        }

        public static boolean f(int i10, Object obj) {
            return (obj instanceof a) && i10 == ((a) obj).f24339a;
        }

        public static final boolean g(int i10, int i11) {
            return i10 == i11;
        }

        public static int h(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String i(int i10) {
            return i10 == f24336c ? "Narrow" : i10 == f24337d ? "Uniform" : i10 == f24338e ? "Wide" : "Unknown";
        }

        public boolean equals(Object obj) {
            return f(this.f24339a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f24339a);
        }

        public final /* synthetic */ int j() {
            return this.f24339a;
        }

        @qd.l
        public String toString() {
            return i(this.f24339a);
        }
    }

    private kh() {
    }

    public static long S(kh khVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            a.f24335b.getClass();
            i10 = a.f24337d;
        }
        return khVar.R(i10);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh A(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(j14, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1036440437, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:132)");
        }
        jh jhVarC = b(qj.f26453a.a(h0Var, 6)).c(j10, j14, j15, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi B(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1355771567);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1355771567, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:164)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        oi oiVarC = c(qj.f26453a.a(h0Var, 6), jM);
        if (ULong.o(oiVarC.h(), jM)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return oiVarC;
        }
        oi oiVarD = oi.d(oiVarC, 0L, jM, 0L, androidx.compose.ui.graphics.h2.w(jM, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 53, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return oiVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi C(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long jW;
        long j19;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        long jM = (i11 & 2) != 0 ? ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M() : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            long j22 = jM;
            jW = androidx.compose.ui.graphics.h2.w(j22, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null);
            j18 = j22;
        } else {
            j18 = jM;
            jW = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j15;
        }
        if (androidx.compose.runtime.j0.G()) {
            j21 = j16;
            androidx.compose.runtime.j0.Q(1402082449, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:203)");
        } else {
            j21 = j16;
        }
        long j23 = j21;
        oi oiVarC = c(qj.f26453a.a(h0Var, 6), ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M()).c(j23, j18, j17, jW, j19, j20);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi D(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1755001127, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:241)");
        }
        oi oiVarD = d(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi E(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long jW;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            long j22 = j17;
            jW = androidx.compose.ui.graphics.h2.w(j22, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null);
            j19 = j22;
        } else {
            j19 = j17;
            jW = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j15;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1027328773, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:267)");
        }
        long j23 = j19;
        oi oiVarC = d(qj.f26453a.a(h0Var, 6)).c(j16, j23, j18, jW, j20, j21);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 F(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1270640488, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButtonDefaults.kt:818)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        if (!z10) {
            jM = androidx.compose.ui.graphics.h2.w(jM, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null);
        }
        boolean zU = h0Var.U(jM);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.foundation.m1.a(c0.n2.f67572a.i(), jM);
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.l1 l1Var = (androidx.compose.foundation.l1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh G(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1591384183);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1591384183, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:513)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        jh jhVarE = e(qj.f26453a.a(h0Var, 6), jM);
        if (ULong.o(jhVarE.f(), jM)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return jhVarE;
        }
        jh jhVarD = jh.d(jhVarE, 0L, jM, 0L, androidx.compose.ui.graphics.h2.w(jM, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null), 5, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return jhVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh H(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        long jM = (i11 & 2) != 0 ? ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M() : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(jM, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1335916251, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:547)");
        }
        jh jhVarC = e(qj.f26453a.a(h0Var, 6), ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M()).c(j10, jM, j14, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 I(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2139728858, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantBorder (IconButtonDefaults.kt:836)");
        }
        c0.w1 w1Var = c0.w1.f68178a;
        long jR = r6.r(w1Var.g(), h0Var, 6);
        if (!z10) {
            jR = androidx.compose.ui.graphics.h2.w(jR, w1Var.c(), 0.0f, 0.0f, 0.0f, 14, null);
        }
        boolean zU = h0Var.U(jR);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.foundation.m1.a(c0.n2.f67572a.i(), jR);
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.l1 l1Var = (androidx.compose.foundation.l1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh J(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-899469399, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:581)");
        }
        jh jhVarF = f(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarF;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh K(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(j14, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-278201933, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:603)");
        }
        jh jhVarC = f(qj.f26453a.a(h0Var, 6)).c(j10, j14, j15, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.m
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 L(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1933433512);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1933433512, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButtonDefaults.kt:786)");
        }
        if (z11) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return null;
        }
        androidx.compose.foundation.l1 l1VarF = F(z10, h0Var, (i10 & 14) | ((i10 >> 3) & org.objectweb.asm.w.Y1));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return l1VarF;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi M(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-834376945);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-834376945, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:636)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        oi oiVarG = g(qj.f26453a.a(h0Var, 6), jM);
        if (ULong.o(oiVarG.h(), jM)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return oiVarG;
        }
        oi oiVarD = oi.d(oiVarG, 0L, jM, 0L, androidx.compose.ui.graphics.h2.w(jM, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 53, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return oiVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi N(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long jW;
        long j19;
        long j20;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        long jM = (i11 & 2) != 0 ? ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M() : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            long j21 = jM;
            jW = androidx.compose.ui.graphics.h2.w(j21, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null);
            j18 = j21;
        } else {
            j18 = jM;
            jW = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        long jG = (i11 & 32) != 0 ? r6.g(j19, h0Var, (i10 >> 12) & 14) : j15;
        if (androidx.compose.runtime.j0.G()) {
            j20 = j16;
            androidx.compose.runtime.j0.Q(-514625005, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:675)");
        } else {
            j20 = j16;
        }
        long j22 = j20;
        oi oiVarC = g(qj.f26453a.a(h0Var, 6), ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M()).c(j22, j18, j17, jW, j19, jG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    @qd.m
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 O(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(394022990);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(394022990, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantBorder (IconButtonDefaults.kt:801)");
        }
        if (z11) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return null;
        }
        androidx.compose.foundation.l1 l1VarI = I(z10, h0Var, (i10 & 14) | ((i10 >> 3) & org.objectweb.asm.w.Y1));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return l1VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi P(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1236236887, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:719)");
        }
        oi oiVarH = h(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarH;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi Q(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long jW;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            long j22 = j17;
            jW = androidx.compose.ui.graphics.h2.w(j22, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null);
            j19 = j22;
        } else {
            j19 = j17;
            jW = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        long jG = (i11 & 32) != 0 ? r6.g(j20, h0Var, (i10 >> 12) & 14) : j15;
        if (androidx.compose.runtime.j0.G()) {
            j21 = j16;
            androidx.compose.runtime.j0.Q(-142016199, i10, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:745)");
        } else {
            j21 = j16;
        }
        long j23 = j21;
        oi oiVarC = h(qj.f26453a.a(h0Var, 6)).c(j23, j19, j18, jW, j20, jG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    public final long R(int i10) {
        float f10;
        float fM;
        float fN;
        a.C0188a c0188a = a.f24335b;
        c0188a.getClass();
        if (i10 == a.f24336c) {
            c0.n2 n2Var = c0.n2.f67572a;
            fM = n2Var.g();
            fN = n2Var.h();
        } else {
            c0188a.getClass();
            if (i10 == a.f24337d) {
                c0.n2 n2Var2 = c0.n2.f67572a;
                fM = n2Var2.d();
                fN = n2Var2.d();
            } else {
                c0188a.getClass();
                if (i10 != a.f24338e) {
                    f10 = 0;
                    c0.n2 n2Var3 = c0.n2.f67572a;
                    return androidx.compose.ui.unit.j.b(n2Var3.f() + f10, n2Var3.a());
                }
                c0.n2 n2Var4 = c0.n2.f67572a;
                fM = n2Var4.m();
                fN = n2Var4.n();
            }
        }
        f10 = fN + fM;
        c0.n2 n2Var32 = c0.n2.f67572a;
        return androidx.compose.ui.unit.j.b(n2Var32.f() + f10, n2Var32.a());
    }

    @qd.l
    public final jh a(@qd.l o6 o6Var, long j10) {
        jh jhVarY = o6Var.y();
        if (jhVarY != null) {
            return jhVarY;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        jh jhVar = new jh(j11, j10, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(j10, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.q1(jhVar);
        return jhVar;
    }

    @qd.l
    public final jh b(@qd.l o6 o6Var) {
        jh jhVarZ = o6Var.z();
        if (jhVarZ != null) {
            return jhVarZ;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.u2 u2Var = c0.u2.f68038a;
        long jO = r6.o(o6Var, u2Var.a());
        aVar.getClass();
        jh jhVar = new jh(j10, jO, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u2Var.b()), u2Var.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.r1(jhVar);
        return jhVar;
    }

    @qd.l
    public final oi c(@qd.l o6 o6Var, long j10) {
        oi oiVarA = o6Var.A();
        if (oiVarA != null) {
            return oiVarA;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        long j12 = androidx.compose.ui.graphics.h2.f32506n;
        c0.u2 u2Var = c0.u2.f68038a;
        long jW = androidx.compose.ui.graphics.h2.w(j10, u2Var.c(), 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        oi oiVar = new oi(j11, j10, j12, jW, androidx.compose.ui.graphics.h2.f32506n, r6.o(o6Var, u2Var.g()), null);
        o6Var.s1(oiVar);
        return oiVar;
    }

    @qd.l
    public final oi d(@qd.l o6 o6Var) {
        oi oiVarB = o6Var.B();
        if (oiVarB != null) {
            return oiVarB;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.u2 u2Var = c0.u2.f68038a;
        long jO = r6.o(o6Var, u2Var.k());
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        long jW = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u2Var.b()), u2Var.c(), 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        oi oiVar = new oi(j10, jO, j11, jW, androidx.compose.ui.graphics.h2.f32506n, r6.o(o6Var, u2Var.g()), null);
        o6Var.t1(oiVar);
        return oiVar;
    }

    @qd.l
    public final jh e(@qd.l o6 o6Var, long j10) {
        jh jhVarJ = o6Var.J();
        if (jhVarJ != null) {
            return jhVarJ;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        jh jhVar = new jh(j11, j10, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(j10, c0.w1.f68178a.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.B1(jhVar);
        return jhVar;
    }

    @qd.l
    public final jh f(@qd.l o6 o6Var) {
        jh jhVarK = o6Var.K();
        if (jhVarK != null) {
            return jhVarK;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.w1 w1Var = c0.w1.f68178a;
        long jO = r6.o(o6Var, w1Var.a());
        aVar.getClass();
        jh jhVar = new jh(j10, jO, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, w1Var.b()), w1Var.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.C1(jhVar);
        return jhVar;
    }

    @qd.l
    public final oi g(@qd.l o6 o6Var, long j10) {
        oi oiVarA = o6Var.A();
        if (oiVarA != null) {
            return oiVarA;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        long j12 = androidx.compose.ui.graphics.h2.f32506n;
        c0.w1 w1Var = c0.w1.f68178a;
        oi oiVar = new oi(j11, j10, j12, androidx.compose.ui.graphics.h2.w(j10, w1Var.c(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, w1Var.j()), r6.f(o6Var, r6.o(o6Var, w1Var.j())), null);
        o6Var.D1(oiVar);
        return oiVar;
    }

    @qd.l
    public final oi h(@qd.l o6 o6Var) {
        oi oiVarM = o6Var.M();
        if (oiVarM != null) {
            return oiVarM;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.w1 w1Var = c0.w1.f68178a;
        long jO = r6.o(o6Var, w1Var.p());
        aVar.getClass();
        oi oiVar = new oi(j10, jO, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, w1Var.b()), w1Var.c(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, w1Var.j()), r6.o(o6Var, w1Var.i()), null);
        o6Var.D1(oiVar);
        return oiVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-958304265, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:300)");
        }
        jh jhVarQ = q(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarQ;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh j(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            j11 = r6.g(j10, h0Var, i10 & 14);
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-245481051, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:317)");
        }
        long j14 = j10;
        jh jhVarC = q(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1455160689, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:346)");
        }
        oi oiVarR = r(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarR;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi l(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        long jG = (i11 & 32) != 0 ? r6.g(j20, h0Var, (i10 >> 12) & 14) : j15;
        if (androidx.compose.runtime.j0.G()) {
            j21 = j16;
            androidx.compose.runtime.j0.Q(1473292947, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:370)");
        } else {
            j21 = j16;
        }
        oi oiVarC = r(qj.f26453a.a(h0Var, 6)).c(j21, j17, j18, j19, j20, jG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh m(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1145002745, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:407)");
        }
        jh jhVarS = s(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarS;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh n(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            j11 = r6.g(j10, h0Var, i10 & 14);
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(562762851, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:425)");
        }
        long j14 = j10;
        jh jhVarC = s(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi o(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(656374417, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:454)");
        }
        oi oiVarT = t(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarT;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final oi p(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        long jG = (i11 & 2) != 0 ? r6.g(j16, h0Var, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j14;
        }
        long jG2 = (i11 & 32) != 0 ? r6.g(j19, h0Var, (i10 >> 12) & 14) : j15;
        if (androidx.compose.runtime.j0.G()) {
            j20 = j16;
            androidx.compose.runtime.j0.Q(2130748241, i10, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:476)");
        } else {
            j20 = j16;
        }
        oi oiVarC = t(qj.f26453a.a(h0Var, 6)).c(j20, jG, j17, j18, j19, jG2);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return oiVarC;
    }

    @qd.l
    public final jh q(@qd.l o6 o6Var) {
        jh jhVarS = o6Var.s();
        if (jhVarS != null) {
            return jhVarS;
        }
        c0.u0 u0Var = c0.u0.f67991a;
        jh jhVar = new jh(r6.o(o6Var, u0Var.b()), r6.o(o6Var, u0Var.a()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u0Var.d()), u0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u0Var.c()), u0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.k1(jhVar);
        return jhVar;
    }

    @qd.l
    public final oi r(@qd.l o6 o6Var) {
        oi oiVarT = o6Var.t();
        if (oiVarT != null) {
            return oiVarT;
        }
        c0.u0 u0Var = c0.u0.f67991a;
        oi oiVar = new oi(r6.o(o6Var, u0Var.p()), r6.o(o6Var, u0Var.o()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u0Var.d()), u0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u0Var.c()), u0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, u0Var.k()), r6.o(o6Var, u0Var.j()), null);
        o6Var.l1(oiVar);
        return oiVar;
    }

    @qd.l
    public final jh s(@qd.l o6 o6Var) {
        jh jhVarV = o6Var.v();
        if (jhVarV != null) {
            return jhVarV;
        }
        c0.x0 x0Var = c0.x0.f68233a;
        jh jhVar = new jh(r6.o(o6Var, x0Var.b()), r6.o(o6Var, x0Var.a()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x0Var.d()), x0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x0Var.c()), x0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.n1(jhVar);
        return jhVar;
    }

    @qd.l
    public final oi t(@qd.l o6 o6Var) {
        oi oiVarW = o6Var.w();
        if (oiVarW != null) {
            return oiVarW;
        }
        c0.x0 x0Var = c0.x0.f68233a;
        oi oiVar = new oi(r6.o(o6Var, x0Var.p()), r6.o(o6Var, x0Var.o()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x0Var.d()), x0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x0Var.c()), x0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, x0Var.k()), r6.o(o6Var, x0Var.j()), null);
        o6Var.o1(oiVar);
        return oiVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getFilledShape")
    public final androidx.compose.ui.graphics.j5 u(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1542796069, i10, -1, "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButtonDefaults.kt:853)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n2.f67572a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getOutlinedShape")
    public final androidx.compose.ui.graphics.j5 v(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1706356635, i10, -1, "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButtonDefaults.kt:857)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n2.f67572a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getStandardShape")
    public final androidx.compose.ui.graphics.j5 w(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-377108005, i10, -1, "androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:849)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n2.f67572a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh x(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1037266503, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:42)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M();
        jh jhVarA = a(qj.f26453a.a(h0Var, 6), jM);
        if (!ULong.o(jhVarA.f(), jM)) {
            jhVarA = jh.d(jhVarA, 0L, jM, 0L, androidx.compose.ui.graphics.h2.w(jM, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null), 5, null);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh y(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        long jM = (i11 & 2) != 0 ? ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M() : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(jM, c0.u2.f68038a.c(), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1639168605, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:78)");
        }
        jh jhVarC = a(qj.f26453a.a(h0Var, 6), ((androidx.compose.ui.graphics.h2) h0Var.f0(f7.a())).M()).c(j10, jM, j14, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final jh z(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(111454247, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:110)");
        }
        jh jhVarB = b(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jhVarB;
    }
}