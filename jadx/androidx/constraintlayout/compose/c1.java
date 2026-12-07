package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0011B^\u0012E\b\u0002\u0010\u000b\u001a?\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0002\b\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010RT\u0010\u000b\u001a?\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0002\b\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/constraintlayout/compose/c1;", "", "Lkotlin/Function3;", "Landroidx/constraintlayout/compose/d1;", "Landroidx/compose/ui/unit/c;", "Lkotlin/ParameterName;", "name", "old", "new", "", "Lkotlin/ExtensionFunctionType;", "onIncomingConstraints", "Lkotlin/Function0;", "", "onObservedStateChange", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/jvm/functions/Function3;", "c", "()Lkotlin/jvm/functions/Function3;", "b", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "Landroidx/constraintlayout/compose/d1;", "scope", "Landroidx/constraintlayout/compose/s2;", "Landroidx/constraintlayout/compose/s2;", "e", "()Landroidx/constraintlayout/compose/s2;", "shouldInvalidate", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37662f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function3<d1, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c, Boolean> f37664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function0<Unit> f37665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d1 f37666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final s2 f37667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f37661e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final c1 f37663g = new c1(null, null);

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/constraintlayout/compose/c1$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/c1;", "DefaultInvalidationStrategy", "Landroidx/constraintlayout/compose/c1;", "a", "()Landroidx/constraintlayout/compose/c1;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final c1 a() {
            return c1.f37663g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/unit/c;", "old", "new", "", "a", "(JJ)Z"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/InvalidationStrategy$shouldInvalidate$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1651:1\n1#2:1652\n*E\n"})
    static final class b implements s2 {
        b() {
        }

        @Override // androidx.constraintlayout.compose.s2
        public final boolean a(long j10, long j11) {
            return c1.this.c().r(c1.this.f37666c, androidx.compose.ui.unit.c.a(j10), androidx.compose.ui.unit.c.a(j11)).booleanValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c1(@qd.m Function3<? super d1, ? super androidx.compose.ui.unit.c, ? super androidx.compose.ui.unit.c, Boolean> function3, @qd.m Function0<Unit> function0) {
        this.f37664a = function3;
        this.f37665b = function0;
        this.f37666c = new d1();
        this.f37667d = function3 == 0 ? null : new b();
    }

    @qd.m
    public final Function3<d1, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c, Boolean> c() {
        return this.f37664a;
    }

    @qd.m
    public final Function0<Unit> d() {
        return this.f37665b;
    }

    @qd.m
    public final s2 e() {
        return this.f37667d;
    }

    public /* synthetic */ c1(Function3 function3, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function3, function0);
    }
}