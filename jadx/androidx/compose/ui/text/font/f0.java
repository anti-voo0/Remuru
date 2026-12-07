package androidx.compose.ui.text.font;

import androidx.compose.runtime.d9;
import androidx.compose.ui.text.font.v1;
import androidx.compose.ui.text.font.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/ui/text/font/f0;", "Landroidx/compose/ui/text/font/y$b;", "Landroidx/compose/ui/text/font/d1;", "platformFontLoader", "Landroidx/compose/ui/text/font/g1;", "platformResolveInterceptor", "Landroidx/compose/ui/text/font/u1;", "typefaceRequestCache", "Landroidx/compose/ui/text/font/m0;", "fontListFontFamilyTypefaceAdapter", "Landroidx/compose/ui/text/font/c1;", "platformFamilyTypefaceAdapter", "<init>", "(Landroidx/compose/ui/text/font/d1;Landroidx/compose/ui/text/font/g1;Landroidx/compose/ui/text/font/u1;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/c1;)V", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "Landroidx/compose/runtime/d9;", "", "n", "(Landroidx/compose/ui/text/font/s1;)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "a", "(Landroidx/compose/ui/text/font/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "b", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/text/font/d1;", "j", "()Landroidx/compose/ui/text/font/d1;", "Landroidx/compose/ui/text/font/g1;", "c", "Landroidx/compose/ui/text/font/u1;", "d", "Landroidx/compose/ui/text/font/m0;", "e", "Landroidx/compose/ui/text/font/c1;", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "createDefaultTypeface", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,259:1\n151#2,2:260\n35#2,5:262\n153#2:267\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n*L\n46#1:260,2\n46#1:262,5\n46#1:267\n*E\n"})
public final class f0 implements y.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36398g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d1 f36399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g1 f36400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u1 f36401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final m0 f36402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final c1 f36403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<s1, Object> f36404f;

    /* JADX INFO: compiled from: FontFamilyResolver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.FontFamilyResolverImpl", f = "FontFamilyResolver.kt", i = {0}, l = {43}, m = "preload", n = {"fontFamily"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36406b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36408d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f36406b = obj;
            this.f36408d |= Integer.MIN_VALUE;
            return f0.this.a(null, this);
        }
    }

    public f0(@qd.l d1 d1Var, @qd.l g1 g1Var, @qd.l u1 u1Var, @qd.l m0 m0Var, @qd.l c1 c1Var) {
        this.f36399a = d1Var;
        this.f36400b = g1Var;
        this.f36401c = u1Var;
        this.f36402d = m0Var;
        this.f36403e = c1Var;
        this.f36404f = new Function1() { // from class: androidx.compose.ui.text.font.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f0.i(this.f36380a, (s1) obj);
            }
        };
    }

    public static Unit d(v1.b bVar) {
        return Unit.f107790a;
    }

    public static Unit h(v1.b bVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(f0 f0Var, s1 s1Var) {
        return f0Var.n(s1.g(s1Var, null, null, 0, 0, null, 30, null)).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v1 k(f0 f0Var, s1 s1Var) {
        v1 v1VarA = f0Var.f36402d.a(s1Var, f0Var.f36399a, new a0(), f0Var.f36404f);
        if (v1VarA != null) {
            return v1VarA;
        }
        v1 v1VarA2 = f0Var.f36403e.a(s1Var, f0Var.f36399a, new b0(), f0Var.f36404f);
        if (v1VarA2 != null) {
            return v1VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    private static final Unit l(v1.b bVar) {
        return Unit.f107790a;
    }

    private static final Unit m(v1.b bVar) {
        return Unit.f107790a;
    }

    private final d9<Object> n(final s1 s1Var) {
        return this.f36401c.f(s1Var, new Function1() { // from class: androidx.compose.ui.text.font.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f0.o(this.f36388a, s1Var, (Function1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v1 o(f0 f0Var, s1 s1Var, Function1 function1) {
        v1 v1VarA = f0Var.f36402d.a(s1Var, f0Var.f36399a, function1, f0Var.f36404f);
        if (v1VarA != null) {
            return v1VarA;
        }
        v1 v1VarA2 = f0Var.f36403e.a(s1Var, f0Var.f36399a, function1, f0Var.f36404f);
        if (v1VarA2 != null) {
            return v1VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.y.b
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l y yVar, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f36408d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f36408d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f36406b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f36408d;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (!(yVar instanceof k0)) {
                return Unit.f107790a;
            }
            m0 m0Var = this.f36402d;
            d1 d1Var = this.f36399a;
            aVar.f36405a = yVar;
            aVar.f36408d = 1;
            if (m0Var.f(yVar, d1Var, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yVar = (y) aVar.f36405a;
            ResultKt.n(obj);
        }
        List<x> listX = ((k0) yVar).x();
        ArrayList arrayList = new ArrayList(listX.size());
        int size = listX.size();
        for (int i12 = 0; i12 < size; i12++) {
            x xVar = listX.get(i12);
            y yVarA = this.f36400b.a(yVar);
            v0 v0VarB = this.f36400b.b(xVar.b());
            int iC = this.f36400b.c(xVar.d());
            r0.f36516b.getClass();
            arrayList.add(new s1(yVarA, v0VarB, iC, r0.f36520f, this.f36399a.a(), null));
        }
        this.f36401c.e(arrayList, new Function1() { // from class: androidx.compose.ui.text.font.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return f0.k(this.f36387a, (s1) obj2);
            }
        });
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.text.font.y.b
    @qd.l
    public d9<Object> b(@qd.m y yVar, @qd.l v0 v0Var, int i10, int i11) {
        return n(new s1(this.f36400b.a(yVar), this.f36400b.b(v0Var), this.f36400b.c(i10), this.f36400b.d(i11), this.f36399a.a(), null));
    }

    @qd.l
    public final d1 j() {
        return this.f36399a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f0(d1 d1Var, g1 g1Var, u1 u1Var, m0 m0Var, c1 c1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d1Var, (i10 & 2) != 0 ? g1.f36413a.a() : g1Var, (i10 & 4) != 0 ? g0.b() : u1Var, (i10 & 8) != 0 ? new m0(g0.a(), null, 2, 0 == true ? 1 : 0) : m0Var, (i10 & 16) != 0 ? new c1() : c1Var);
    }
}