package androidx.compose.ui.text.font;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.ui.text.font.v1;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.w3;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/text/font/n;", "Landroidx/compose/runtime/d9;", "", "", "Landroidx/compose/ui/text/font/x;", "fontList", "initialType", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "Landroidx/compose/ui/text/font/o;", "asyncTypefaceCache", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/v1$b;", "", "onCompletion", "Landroidx/compose/ui/text/font/d1;", "platformFontLoader", "<init>", "(Ljava/util/List;Ljava/lang/Object;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/font/d1;)V", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/List;", "b", "Landroidx/compose/ui/text/font/s1;", "c", "Landroidx/compose/ui/text/font/o;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/ui/text/font/d1;", "<set-?>", "f", "Landroidx/compose/runtime/e5;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "", "g", "Z", "w", "()Z", "Q", "(Z)V", "cacheable", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n85#2:445\n117#2,2:446\n35#3,5:448\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n*L\n264#1:445\n264#1:446,2\n271#1:448,5\n*E\n"})
public final class n implements d9<Object> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36455h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<x> f36456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s1 f36457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o f36458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<v1.b, Unit> f36459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final d1 f36460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e5 f36461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36462g = true;

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0, 1, 1}, l = {281, 295}, m = "load", n = {"$this$fastForEach$iv", "font", "index$iv", "$this$fastForEach$iv", "index$iv"}, s = {"L$0", "L$1", "I$0", "L$0", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f36467e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f36469g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f36467e = obj;
            this.f36469g |= Integer.MIN_VALUE;
            return n.this.z(this);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36470a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f36472c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x xVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f36472c = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return n.this.new b(this.f36472c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36470a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            n nVar = n.this;
            x xVar = this.f36472c;
            this.f36470a = 1;
            Object objM = nVar.M(xVar, this);
            return objM == coroutineSingletons ? coroutineSingletons : objM;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<Object> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0}, l = {314}, m = "loadWithTimeoutOrNull$ui_text", n = {"$this$loadWithTimeoutOrNull"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36474b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36476d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f36474b = obj;
            this.f36476d |= Integer.MIN_VALUE;
            return n.this.M(null, this);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36477a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f36479c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(x xVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f36479c = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new d(this.f36479c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36477a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            d1 d1Var = n.this.f36460e;
            x xVar = this.f36479c;
            this.f36477a = 1;
            Object objB = d1Var.b(xVar, this);
            return objB == coroutineSingletons ? coroutineSingletons : objB;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<Object> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(@qd.l List<? extends x> list, @qd.l Object obj, @qd.l s1 s1Var, @qd.l o oVar, @qd.l Function1<? super v1.b, Unit> function1, @qd.l d1 d1Var) {
        this.f36456a = list;
        this.f36457b = s1Var;
        this.f36458c = oVar;
        this.f36459d = function1;
        this.f36460e = d1Var;
        this.f36461f = t8.l(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.f36461f.setValue(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(@qd.l x xVar, @qd.l Continuation<Object> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f36476d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f36476d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f36474b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f36476d;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            d dVar = new d(xVar, null);
            cVar.f36473a = xVar;
            cVar.f36476d = 1;
            Object objE = w3.e(15000L, dVar, cVar);
            return objE == coroutineSingletons ? coroutineSingletons : objE;
        } catch (CancellationException e10) {
            if (!o2.D(cVar.getContext())) {
                throw e10;
            }
            return null;
        } catch (Exception e11) {
            kotlinx.coroutines.n0 n0Var = (kotlinx.coroutines.n0) cVar.getContext().e(kotlinx.coroutines.n0.Y1);
            if (n0Var != null) {
                n0Var.L(cVar.getContext(), new IllegalStateException("Unable to load font " + xVar, e11));
            }
            return null;
        }
    }

    public final void Q(boolean z10) {
        this.f36462g = z10;
    }

    @Override // androidx.compose.runtime.d9
    @qd.l
    public Object getValue() {
        return this.f36461f.getValue();
    }

    public final boolean w() {
        return this.f36462g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
    
        if (kotlinx.coroutines.c4.a(r15) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d A[Catch: all -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:14:0x0032, B:36:0x009d, B:39:0x00d3, B:21:0x004e, B:24:0x0058), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3 A[Catch: all -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:14:0x0032, B:36:0x009d, B:39:0x00d3, B:21:0x004e, B:24:0x0058), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0079 -> B:45:0x00eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e1 -> B:42:0x00e4). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(@qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        List<x> list;
        int size;
        a aVar2;
        int i10;
        x xVar;
        List<x> list2;
        int i11;
        x xVar2;
        int iC;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i12 = aVar.f36469g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f36469g = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar3 = aVar;
        Object obj = aVar3.f36467e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar3.f36469g;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i13 == 0) {
            ResultKt.n(obj);
            list = this.f36456a;
            size = list.size();
            aVar2 = aVar3;
            i10 = 0;
            if (i10 < size) {
            }
        } else {
            if (i13 == 1) {
                size = aVar3.f36466d;
                i11 = aVar3.f36465c;
                x xVar3 = (x) aVar3.f36464b;
                List<x> list3 = (List) aVar3.f36463a;
                ResultKt.n(obj);
                xVar = xVar3;
                list2 = list3;
                if (obj == null) {
                }
                boolean zD = o2.D(aVar3.getContext());
                this.f36462g = false;
                this.f36459d.invoke(new v1.b(this.f36461f.getValue(), zD));
                throw th;
            }
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = aVar3.f36466d;
            i11 = aVar3.f36465c;
            list2 = (List) aVar3.f36463a;
            ResultKt.n(obj);
            aVar2 = aVar3;
            i10 = i11;
            list = list2;
            i10++;
            if (i10 < size) {
                try {
                    try {
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        xVar2 = list.get(i10);
                        iC = xVar2.c();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    aVar3 = aVar2;
                    boolean zD2 = o2.D(aVar3.getContext());
                    this.f36462g = false;
                    this.f36459d.invoke(new v1.b(this.f36461f.getValue(), zD2));
                    throw th;
                }
                o0.f36495b.getClass();
                if (iC == o0.f36498e) {
                    o oVar = this.f36458c;
                    d1 d1Var = this.f36460e;
                    b bVar = new b(xVar2, null);
                    aVar2.f36463a = list;
                    aVar2.f36464b = xVar2;
                    aVar2.f36465c = i10;
                    aVar2.f36466d = size;
                    aVar2.f36469g = 1;
                    Object objG = oVar.g(xVar2, d1Var, false, bVar, aVar2);
                    if (objG != coroutineSingletons) {
                        xVar = xVar2;
                        list2 = list;
                        obj = objG;
                        i11 = i10;
                        aVar3 = aVar2;
                        if (obj == null) {
                            setValue(t0.a(this.f36457b.j(), obj, xVar, this.f36457b.k(), this.f36457b.i()));
                            Unit unit = Unit.f107790a;
                            boolean zD3 = o2.D(aVar3.getContext());
                            this.f36462g = false;
                            this.f36459d.invoke(new v1.b(this.f36461f.getValue(), zD3));
                            return unit;
                        }
                        aVar3.f36463a = list2;
                        aVar3.f36464b = null;
                        aVar3.f36465c = i11;
                        aVar3.f36466d = size;
                        aVar3.f36469g = 2;
                        boolean zD22 = o2.D(aVar3.getContext());
                        this.f36462g = false;
                        this.f36459d.invoke(new v1.b(this.f36461f.getValue(), zD22));
                        throw th;
                    }
                    return coroutineSingletons;
                }
                i10++;
                if (i10 < size) {
                    boolean zD4 = o2.D(aVar2.getContext());
                    this.f36462g = false;
                    this.f36459d.invoke(new v1.b(this.f36461f.getValue(), zD4));
                    return Unit.f107790a;
                }
            }
        }
    }
}