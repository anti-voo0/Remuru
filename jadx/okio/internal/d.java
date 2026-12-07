package okio.internal;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import okio.c1;
import okio.h0;
import okio.m0;
import okio.s0;
import okio.u;
import okio.v;
import okio.v0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aH\u0010\u001e\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lokio/v;", "Lokio/s0;", "path", "Lokio/u;", "g", "(Lokio/v;Lokio/s0;)Lokio/u;", "", "e", "(Lokio/v;Lokio/s0;)Z", "dir", "mustCreate", "", "c", "(Lokio/v;Lokio/s0;Z)V", "source", "target", "b", "(Lokio/v;Lokio/s0;Lokio/s0;)V", "fileOrDirectory", "mustExist", "d", "followSymlinks", "Lkotlin/sequences/Sequence;", "f", "(Lokio/v;Lokio/s0;Z)Lkotlin/sequences/Sequence;", "Lkotlin/sequences/SequenceScope;", "fileSystem", "Lkotlin/collections/ArrayDeque;", "stack", "postorder", "a", "(Lkotlin/sequences/SequenceScope;Lokio/v;Lkotlin/collections/ArrayDeque;Lokio/s0;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lokio/v;Lokio/s0;)Lokio/s0;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-FileSystem")
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n52#2,4:156\n52#2,22:160\n60#2,10:182\n56#2,3:192\n71#2,3:195\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,4\n66#1:160,22\n65#1:182,10\n65#1:192,3\n65#1:195,3\n*E\n"})
public final class d {

    /* JADX INFO: compiled from: FileSystem.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "okio.internal.-FileSystem", f = "FileSystem.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {116, 135, w.F2}, m = "collectRecursively", n = {"$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder", "$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f115785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f115786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f115787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f115788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f115789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f115790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f115791g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f115792h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f115793i;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f115792h = obj;
            this.f115793i |= Integer.MIN_VALUE;
            return d.a(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: compiled from: FileSystem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lokio/s0;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super s0>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f115794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f115795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v f115796d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ s0 f115797e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v vVar, s0 s0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f115796d = vVar;
            this.f115797e = s0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            b bVar = new b(this.f115796d, this.f115797e, continuation);
            bVar.f115795c = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f115794b;
            if (i10 == 0) {
                ResultKt.n(obj);
                SequenceScope sequenceScope = (SequenceScope) this.f115795c;
                v vVar = this.f115796d;
                ArrayDeque arrayDeque = new ArrayDeque();
                s0 s0Var = this.f115797e;
                this.f115794b = 1;
                if (d.a(sequenceScope, vVar, arrayDeque, s0Var, false, true, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l SequenceScope<? super s0> sequenceScope, @qd.m Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: FileSystem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lokio/s0;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", i = {0, 0}, l = {96}, m = "invokeSuspend", n = {"$this$sequence", "stack"}, s = {"L$0", "L$1"})
    static final class c extends RestrictedSuspendLambda implements Function2<SequenceScope<? super s0>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f115798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f115799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f115800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f115801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s0 f115802f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ v f115803g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f115804h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s0 s0Var, v vVar, boolean z10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f115802f = s0Var;
            this.f115803g = vVar;
            this.f115804h = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            c cVar = new c(this.f115802f, this.f115803g, this.f115804h, continuation);
            cVar.f115801e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) throws Throwable {
            SequenceScope sequenceScope;
            ArrayDeque arrayDeque;
            Iterator<s0> it;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f115800d;
            if (i10 == 0) {
                ResultKt.n(obj);
                SequenceScope sequenceScope2 = (SequenceScope) this.f115801e;
                ArrayDeque arrayDeque2 = new ArrayDeque();
                arrayDeque2.addLast(this.f115802f);
                sequenceScope = sequenceScope2;
                arrayDeque = arrayDeque2;
                it = this.f115803g.y(this.f115802f).iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f115799c;
                ArrayDeque arrayDeque3 = (ArrayDeque) this.f115798b;
                sequenceScope = (SequenceScope) this.f115801e;
                ResultKt.n(obj);
                arrayDeque = arrayDeque3;
            }
            while (it.hasNext()) {
                s0 next = it.next();
                v vVar = this.f115803g;
                boolean z10 = this.f115804h;
                this.f115801e = sequenceScope;
                this.f115798b = arrayDeque;
                this.f115799c = it;
                this.f115800d = 1;
                if (d.a(sequenceScope, vVar, arrayDeque, next, z10, false, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l SequenceScope<? super s0> sequenceScope, @qd.m Continuation<? super Unit> continuation) {
            return ((c) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        if (r15.a(r1, r4) == r5) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00da, code lost:
    
        if (r11 != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dc, code lost:
    
        r6.addLast(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00df, code lost:
    
        r7 = r7.iterator();
        r7 = r1;
        r1 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014e, code lost:
    
        if (r10.a(r1, r4) == r5) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #2 {all -> 0x012a, blocks: (B:48:0x00e7, B:50:0x00ed, B:47:0x00df), top: B:78:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0122 -> B:19:0x005d). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l SequenceScope<? super s0> sequenceScope, @qd.l v vVar, @qd.l ArrayDeque<s0> arrayDeque, @qd.l s0 s0Var, boolean z10, boolean z11, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        v vVar2;
        ArrayDeque<s0> arrayDeque2;
        boolean z12;
        boolean z13;
        SequenceScope<? super s0> sequenceScope2;
        boolean z14;
        boolean z15;
        v vVar3;
        a aVar2;
        ArrayDeque<s0> arrayDeque3;
        SequenceScope<? super s0> sequenceScope3;
        s0 s0Var2 = s0Var;
        boolean z16 = z11;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f115793i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f115793i = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f115792h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f115793i;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (z16) {
                vVar2 = vVar;
                arrayDeque2 = arrayDeque;
                z12 = z10;
            } else {
                aVar.f115785a = sequenceScope;
                vVar2 = vVar;
                aVar.f115786b = vVar2;
                arrayDeque2 = arrayDeque;
                aVar.f115787c = arrayDeque2;
                aVar.f115788d = s0Var2;
                z12 = z10;
                aVar.f115790f = z12;
                aVar.f115791g = z16;
                aVar.f115793i = 1;
            }
            z13 = z12;
            sequenceScope2 = sequenceScope;
        } else if (i11 == 1) {
            boolean z17 = aVar.f115791g;
            boolean z18 = aVar.f115790f;
            s0 s0Var3 = (s0) aVar.f115788d;
            arrayDeque2 = (ArrayDeque) aVar.f115787c;
            v vVar4 = (v) aVar.f115786b;
            sequenceScope2 = (SequenceScope) aVar.f115785a;
            ResultKt.n(obj);
            z16 = z17;
            z13 = z18;
            s0Var2 = s0Var3;
            vVar2 = vVar4;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            boolean z19 = aVar.f115791g;
            boolean z20 = aVar.f115790f;
            Iterator<s0> it = (Iterator) aVar.f115789e;
            s0 s0Var4 = (s0) aVar.f115788d;
            ArrayDeque<s0> arrayDeque4 = (ArrayDeque) aVar.f115787c;
            v vVar5 = (v) aVar.f115786b;
            SequenceScope<? super s0> sequenceScope4 = (SequenceScope) aVar.f115785a;
            try {
                ResultKt.n(obj);
                boolean z21 = z19;
                z13 = z20;
                s0 s0Var5 = s0Var4;
                arrayDeque2 = arrayDeque4;
                vVar2 = vVar5;
                sequenceScope2 = sequenceScope4;
                if (!it.hasNext()) {
                    try {
                        s0 next = it.next();
                        aVar.f115785a = sequenceScope2;
                        aVar.f115786b = vVar2;
                        aVar.f115787c = arrayDeque2;
                        aVar.f115788d = s0Var5;
                        aVar.f115789e = it;
                        aVar.f115790f = z13;
                        aVar.f115791g = z21;
                        aVar.f115793i = 2;
                        Object objA = a(sequenceScope3, vVar3, arrayDeque3, next, z14, z15, aVar2);
                        sequenceScope4 = sequenceScope3;
                        vVar5 = vVar3;
                        arrayDeque2 = arrayDeque3;
                        z21 = z15;
                        aVar = aVar2;
                        if (objA != coroutineSingletons) {
                            z13 = z14;
                            vVar2 = vVar5;
                            sequenceScope2 = sequenceScope4;
                            if (!it.hasNext()) {
                                arrayDeque2.removeLast();
                                z16 = z21;
                                s0Var2 = s0Var5;
                                if (z16) {
                                    return Unit.f107790a;
                                }
                                aVar.f115785a = null;
                                aVar.f115786b = null;
                                aVar.f115787c = null;
                                aVar.f115788d = null;
                                aVar.f115789e = null;
                                aVar.f115793i = 3;
                            }
                        }
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        th = th;
                        arrayDeque2 = arrayDeque3;
                        arrayDeque4 = arrayDeque2;
                        arrayDeque4.removeLast();
                        throw th;
                    }
                    z14 = z13;
                    z15 = z21;
                    vVar3 = vVar2;
                    aVar2 = aVar;
                    arrayDeque3 = arrayDeque2;
                    sequenceScope3 = sequenceScope2;
                }
            } catch (Throwable th2) {
                th = th2;
                arrayDeque4.removeLast();
                throw th;
            }
        }
        List<s0> listZ = vVar2.z(s0Var2);
        if (listZ == null) {
            listZ = EmptyList.f107855a;
        }
        if (!listZ.isEmpty()) {
            int i12 = 0;
            s0 s0Var6 = s0Var2;
            while (true) {
                if (z13 && arrayDeque2.contains(s0Var6)) {
                    throw new IOException(h0.a("symlink cycle at ", s0Var2));
                }
                s0 s0VarH = h(vVar2, s0Var6);
                if (s0VarH == null) {
                    break;
                }
                i12++;
                s0Var6 = s0VarH;
            }
        }
        if (z16) {
        }
    }

    public static final void b(@qd.l v vVar, @qd.l s0 source, @qd.l s0 target) throws Throwable {
        Throwable th;
        Long lValueOf;
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        c1 c1VarM = vVar.M(source);
        try {
            okio.m mVarD = m0.d(vVar.K(target, false));
            th = null;
            try {
                v0 v0Var = (v0) mVarD;
                lValueOf = Long.valueOf(v0Var.o3(c1VarM));
                try {
                    v0Var.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    ((v0) mVarD).close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th, th4);
                }
                lValueOf = null;
            }
        } catch (Throwable th5) {
            th = th5;
            if (c1VarM != null) {
                try {
                    c1VarM.close();
                } catch (Throwable th6) {
                    ExceptionsKt.a(th, th6);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        lValueOf.getClass();
        if (c1VarM != null) {
            try {
                c1VarM.close();
            } catch (Throwable th7) {
                th = th7;
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public static final void c(@qd.l v vVar, @qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(dir, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (s0 s0VarQ = dir; s0VarQ != null && !e(vVar, s0VarQ); s0VarQ = s0VarQ.q()) {
            arrayDeque.addFirst(s0VarQ);
        }
        if (z10 && arrayDeque.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            vVar.m((s0) it.next());
        }
    }

    public static final void d(@qd.l v vVar, @qd.l s0 fileOrDirectory, boolean z10) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(fileOrDirectory, "fileOrDirectory");
        Iterator it = ((SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1) SequencesKt.b(new b(vVar, fileOrDirectory, null))).iterator();
        while (it.hasNext()) {
            vVar.r((s0) it.next(), z10 && !it.hasNext());
        }
    }

    public static final boolean e(@qd.l v vVar, @qd.l s0 path) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(path, "path");
        return vVar.E(path) != null;
    }

    @qd.l
    public static final Sequence<s0> f(@qd.l v vVar, @qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(dir, "dir");
        return SequencesKt.b(new c(dir, vVar, z10, null));
    }

    @qd.l
    public static final u g(@qd.l v vVar, @qd.l s0 path) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(path, "path");
        u uVarE = vVar.E(path);
        if (uVarE != null) {
            return uVarE;
        }
        throw new FileNotFoundException(h0.a("no such file: ", path));
    }

    @qd.m
    public static final s0 h(@qd.l v vVar, @qd.l s0 path) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(path, "path");
        s0 s0VarI = g(vVar, path).i();
        if (s0VarI == null) {
            return null;
        }
        s0 s0VarQ = path.q();
        Intrinsics.m(s0VarQ);
        return e.x(s0VarQ, s0VarI, false);
    }
}