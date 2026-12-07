package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MappedInteractionSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/internal/z2;", "Landroidx/compose/foundation/interaction/h;", "underlyingInteractionSource", "Lo0/g;", "delta", "<init>", "(Landroidx/compose/foundation/interaction/h;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/l$b;", "press", "f", "(Landroidx/compose/foundation/interaction/l$b;)Landroidx/compose/foundation/interaction/l$b;", "a", "J", "", "b", "Ljava/util/Map;", "mappedPresses", "Lkotlinx/coroutines/flow/i;", "Landroidx/compose/foundation/interaction/g;", "c", "Lkotlinx/coroutines/flow/i;", "()Lkotlinx/coroutines/flow/i;", "interactions", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nMappedInteractionSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MappedInteractionSource.kt\nandroidx/compose/material3/internal/MappedInteractionSource\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,65:1\n49#2:66\n51#2:70\n46#3:67\n51#3:69\n105#4:68\n*S KotlinDebug\n*F\n+ 1 MappedInteractionSource.kt\nandroidx/compose/material3/internal/MappedInteractionSource\n*L\n35#1:66\n35#1:70\n35#1:67\n35#1:69\n35#1:68\n*E\n"})
public final class z2 implements androidx.compose.foundation.interaction.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23603d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<l.b, l.b> f23605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<androidx.compose.foundation.interaction.g> f23606c;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n47#2,5:112\n*E\n"})
    public static final class a implements kotlinx.coroutines.flow.i<androidx.compose.foundation.interaction.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f23607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f23608b;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.z2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h$b", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MappedInteractionSource.kt\nandroidx/compose/material3/internal/MappedInteractionSource\n*L\n1#1,218:1\n50#2:219\n36#3,24:220\n*E\n"})
        public static final class C0181a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f23609a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z2 f23610b;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.z2$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1$2", f = "MappedInteractionSource.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
            public static final class C0182a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f23611a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f23612b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f23613c;

                public C0182a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @qd.m
                public final Object invokeSuspend(@qd.l Object obj) {
                    this.f23611a = obj;
                    this.f23612b |= Integer.MIN_VALUE;
                    return C0181a.this.emit(null, this);
                }
            }

            public C0181a(kotlinx.coroutines.flow.j jVar, z2 z2Var) {
                this.f23609a = jVar;
                this.f23610b = z2Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlinx.coroutines.flow.j
            @qd.m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @qd.l Continuation continuation) {
                C0182a c0182a;
                Object cVar;
                if (continuation instanceof C0182a) {
                    c0182a = (C0182a) continuation;
                    int i10 = c0182a.f23612b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0182a.f23612b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0182a = new C0182a(continuation);
                    }
                }
                Object obj2 = c0182a.f23611a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0182a.f23612b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f23609a;
                    androidx.compose.foundation.interaction.g gVar = (androidx.compose.foundation.interaction.g) obj;
                    if (gVar instanceof l.b) {
                        l.b bVarF = this.f23610b.f((l.b) gVar);
                        this.f23610b.f23605b.put(gVar, bVarF);
                        cVar = bVarF;
                    } else if (gVar instanceof l.a) {
                        l.a aVar = (l.a) gVar;
                        l.b bVar = (l.b) this.f23610b.f23605b.remove(aVar.a());
                        cVar = aVar;
                        if (bVar != null) {
                            cVar = new l.a(bVar);
                        }
                    } else {
                        boolean z10 = gVar instanceof l.c;
                        cVar = gVar;
                        if (z10) {
                            l.c cVar2 = (l.c) gVar;
                            l.b bVar2 = (l.b) this.f23610b.f23605b.remove(cVar2.a());
                            cVar = cVar2;
                            if (bVar2 != null) {
                                cVar = new l.c(bVar2);
                            }
                        }
                    }
                    c0182a.f23612b = 1;
                    if (jVar.emit(cVar, c0182a) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, z2 z2Var) {
            this.f23607a = iVar;
            this.f23608b = z2Var;
        }

        @Override // kotlinx.coroutines.flow.i
        @qd.m
        public Object collect(@qd.l kotlinx.coroutines.flow.j<? super androidx.compose.foundation.interaction.g> jVar, @qd.l Continuation continuation) {
            Object objCollect = this.f23607a.collect(new C0181a(jVar, this.f23608b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    public /* synthetic */ z2(androidx.compose.foundation.interaction.h hVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l.b f(l.b bVar) {
        return new l.b(o0.g.v(bVar.a(), this.f23604a), null);
    }

    @Override // androidx.compose.foundation.interaction.h
    @qd.l
    public kotlinx.coroutines.flow.i<androidx.compose.foundation.interaction.g> c() {
        return this.f23606c;
    }

    private z2(androidx.compose.foundation.interaction.h hVar, long j10) {
        this.f23604a = j10;
        this.f23605b = new LinkedHashMap();
        this.f23606c = new a(hVar.c(), this);
    }
}