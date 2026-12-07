package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.c1;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/selects/a;", "", "", "timeMillis", "<init>", "(J)V", "Lkotlinx/coroutines/selects/m;", "select", "ignoredParam", "", "d", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "a", "J", "Lkotlinx/coroutines/selects/e;", "b", "()Lkotlinx/coroutines/selects/e;", "c", "()V", "selectClause", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,62:1\n13#2:63\n*S KotlinDebug\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n52#1:63\n*E\n"})
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f110670a;

    /* JADX INFO: renamed from: kotlinx.coroutines.selects.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Runnable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n1#1,13:1\n53#2,2:14\n*E\n"})
    public static final class RunnableC1202a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f110671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f110672b;

        public RunnableC1202a(m mVar, a aVar) {
            this.f110671a = mVar;
            this.f110672b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f110671a.i(this.f110672b, Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: OnTimeout.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function3<a, m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f110673a = new b();

        b() {
            super(3, a.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(a aVar, m<?> mVar, Object obj) {
            aVar.d(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(a aVar, m<?> mVar, Object obj) {
            aVar.d(mVar, obj);
            return Unit.f107790a;
        }
    }

    public a(long j10) {
        this.f110670a = j10;
    }

    public static /* synthetic */ void c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(m<?> mVar, Object obj) {
        if (this.f110670a <= 0) {
            mVar.f(Unit.f107790a);
            return;
        }
        RunnableC1202a runnableC1202a = new RunnableC1202a(mVar, this);
        Intrinsics.n(mVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        l lVar = (l) mVar;
        CoroutineContext context = lVar.getContext();
        lVar.g(c1.d(context).l0(this.f110670a, runnableC1202a, context));
    }

    @qd.l
    public final e b() {
        b bVar = b.f110673a;
        Intrinsics.n(bVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(bVar, 3);
        return new f(this, bVar, null, 4, null);
    }
}