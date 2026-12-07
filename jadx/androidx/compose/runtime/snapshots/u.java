package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.z2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

/* JADX INFO: compiled from: SnapshotIdSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u0000 52\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001:\u0001/B5\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0012\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002+\u0010\u0011\u001a'\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00000\rH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\n\u0010\u0014\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00002\n\u0010\u0014\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00002\n\u0010\u0014\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001dJ\u001a\u0010\"\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030!H\u0096\u0002¢\u0006\u0004\b\"\u0010#J(\u0010'\u001a\u00020%2\u0016\u0010&\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020%0$H\u0086\b¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00060\u0002j\u0002`\u00032\n\u0010)\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0018\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u001c\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/runtime/snapshots/u;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "upperSet", "lowerSet", "lowerBound", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "belowBound", "<init>", "(JJJ[J)V", "initial", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "operation", "o", "(Landroidx/compose/runtime/snapshots/u;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/u;", "id", "", "s", "(J)Z", "x", "(J)Landroidx/compose/runtime/snapshots/u;", "n", "ids", "m", "(Landroidx/compose/runtime/snapshots/u;)Landroidx/compose/runtime/snapshots/u;", "l", "bits", "w", "", "iterator", "()Ljava/util/Iterator;", "Lkotlin/Function1;", "", "block", "q", "(Lkotlin/jvm/functions/Function1;)V", "default", "t", "(J)J", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "c", "d", "[J", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,315:1\n274#1,7:355\n281#1,4:366\n288#1,8:371\n276#1:379\n274#1,7:380\n281#1,4:391\n288#1,8:396\n276#1:404\n274#1,7:405\n281#1,4:416\n288#1,8:421\n276#1:429\n274#1,7:430\n281#1,4:441\n288#1,8:446\n276#1:454\n274#1,7:455\n281#1,4:466\n288#1,8:471\n276#1:479\n280#1:480\n281#1,4:485\n288#1,8:490\n39#2:316\n35#2:317\n47#2:318\n35#2:319\n47#2:320\n35#2:321\n39#2:323\n35#2:324\n47#2:325\n35#2:326\n47#2:327\n35#2:328\n37#2,9:329\n35#2,7:338\n32#2:345\n37#2:346\n37#2:347\n144#2:348\n39#2:349\n35#2:350\n47#2:351\n35#2:352\n47#2:353\n35#2:354\n84#2,4:362\n37#2:370\n84#2,4:387\n37#2:395\n84#2,4:412\n37#2:420\n84#2,4:437\n37#2:445\n84#2,4:462\n37#2:470\n84#2,4:481\n37#2:489\n84#2,4:498\n37#2:502\n37#2:503\n69#2:504\n37#2:505\n37#2:506\n1#3:322\n1563#4:507\n1634#4,3:508\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n*L\n198#1:355,7\n198#1:366,4\n198#1:371,8\n198#1:379\n218#1:380,7\n218#1:391,4\n218#1:396,8\n218#1:404\n222#1:405,7\n222#1:416,4\n222#1:421,8\n222#1:429\n242#1:430,7\n242#1:441,4\n242#1:446,8\n242#1:454\n245#1:455,7\n245#1:466,4\n245#1:471,8\n245#1:479\n275#1:480\n275#1:485,4\n275#1:490,8\n55#1:316\n56#1:317\n57#1:318\n58#1:319\n59#1:320\n60#1:321\n67#1:323\n68#1:324\n69#1:325\n78#1:326\n79#1:327\n88#1:328\n96#1:329,9\n97#1:338,7\n99#1:345\n106#1:346\n117#1:347\n131#1:348\n147#1:349\n148#1:350\n149#1:351\n158#1:352\n159#1:353\n168#1:354\n198#1:362,4\n198#1:370\n218#1:387,4\n218#1:395\n222#1:412,4\n222#1:420\n242#1:437,4\n242#1:445\n245#1:462,4\n245#1:470\n275#1:481,4\n275#1:489\n280#1:498,4\n284#1:502\n291#1:503\n299#1:504\n300#1:505\n301#1:506\n306#1:507\n306#1:508,3\n*E\n"})
public final class u implements Iterable<Long>, KMappedMarker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31322f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final long[] f31327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f31321e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f31323g = new u(0, 0, 0, null);

    /* JADX INFO: compiled from: SnapshotIdSet.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/snapshots/u$a;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/u;", "EMPTY", "Landroidx/compose/runtime/snapshots/u;", "a", "()Landroidx/compose/runtime/snapshots/u;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final u a() {
            return u.f31323g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SnapshotIdSet.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {252, 256, 263}, m = "invokeSuspend", n = {"$this$sequence", "$this$forEach$iv", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,315:1\n84#2,4:316\n37#2:320\n37#2:321\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n*L\n252#1:316,4\n256#1:320\n263#1:321\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f31328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f31329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f31330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f31331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f31332f;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = u.this.new b(continuation);
            bVar.f31332f = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
        
            if (r15.a(r9, r18) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
        
            if (r13.a(r9, r18) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0077 -> B:19:0x007b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0099 -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b4 -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f3 -> B:42:0x00f4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope;
            SequenceScope sequenceScope2;
            int length;
            long[] jArr;
            int i10;
            long j10;
            SequenceScope sequenceScope3;
            int i11;
            SequenceScope sequenceScope4;
            int i12;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i13 = this.f31331e;
            if (i13 == 0) {
                ResultKt.n(obj);
                sequenceScope = (SequenceScope) this.f31332f;
                long[] jArr2 = u.this.f31327d;
                if (jArr2 != null) {
                    sequenceScope2 = sequenceScope;
                    length = jArr2.length;
                    jArr = jArr2;
                    i10 = 0;
                    if (i10 < length) {
                    }
                }
                j10 = 1;
                if (u.this.f31325b != 0) {
                }
                if (u.this.f31324a != 0) {
                }
                return Unit.f107790a;
            }
            if (i13 == 1) {
                length = this.f31330d;
                i10 = this.f31329c;
                jArr = (long[]) this.f31328b;
                sequenceScope2 = (SequenceScope) this.f31332f;
                ResultKt.n(obj);
                i10++;
                if (i10 < length) {
                    sequenceScope = sequenceScope2;
                    j10 = 1;
                    if (u.this.f31325b != 0) {
                        sequenceScope3 = sequenceScope;
                        i11 = 0;
                        if (i11 >= 64) {
                        }
                    }
                    if (u.this.f31324a != 0) {
                    }
                    return Unit.f107790a;
                }
                Long l10 = new Long(jArr[i10]);
                this.f31332f = sequenceScope2;
                this.f31328b = jArr;
                this.f31329c = i10;
                this.f31330d = length;
                this.f31331e = 1;
            } else {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i14 = this.f31329c;
                    sequenceScope4 = (SequenceScope) this.f31332f;
                    ResultKt.n(obj);
                    j10 = 1;
                    i12 = i14;
                    i12++;
                    if (i12 < 64) {
                        if ((u.this.f31324a & (j10 << i12)) != 0) {
                            Long l11 = new Long(u.this.f31326c + ((long) i12) + ((long) 64));
                            this.f31332f = sequenceScope4;
                            this.f31328b = null;
                            this.f31329c = i12;
                            this.f31331e = 3;
                            if (sequenceScope4.a(l11, this) != coroutineSingletons) {
                                i14 = i12;
                                i12 = i14;
                            }
                            return coroutineSingletons;
                        }
                        i12++;
                        if (i12 < 64) {
                        }
                    }
                    return Unit.f107790a;
                }
                i11 = this.f31329c;
                sequenceScope3 = (SequenceScope) this.f31332f;
                ResultKt.n(obj);
                j10 = 1;
                i11++;
                if (i11 >= 64) {
                    sequenceScope = sequenceScope3;
                    if (u.this.f31324a != 0) {
                        sequenceScope4 = sequenceScope;
                        i12 = 0;
                        if (i12 < 64) {
                        }
                    }
                    return Unit.f107790a;
                }
                if ((u.this.f31325b & (j10 << i11)) != 0) {
                    Long l12 = new Long(u.this.f31326c + ((long) i11));
                    this.f31332f = sequenceScope3;
                    this.f31328b = null;
                    this.f31329c = i11;
                    this.f31331e = 2;
                }
                i11++;
                if (i11 >= 64) {
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super Long> sequenceScope, Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private u(long j10, long j11, long j12, long[] jArr) {
        this.f31324a = j10;
        this.f31325b = j11;
        this.f31326c = j12;
        this.f31327d = jArr;
    }

    private final u o(u uVar, Function2<? super u, ? super Long, u> function2) {
        long[] jArr = this.f31327d;
        if (jArr != null) {
            for (long j10 : jArr) {
                uVar = function2.invoke(uVar, Long.valueOf(j10));
            }
        }
        if (this.f31325b != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((this.f31325b & (1 << i10)) != 0) {
                    uVar = function2.invoke(uVar, Long.valueOf(this.f31326c + ((long) i10)));
                }
            }
        }
        if (this.f31324a != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((this.f31324a & (1 << i11)) != 0) {
                    uVar = function2.invoke(uVar, Long.valueOf(this.f31326c + ((long) i11) + ((long) 64)));
                }
            }
        }
        return uVar;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Long> iterator() {
        return ((SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1) SequencesKt.b(new b(null))).iterator();
    }

    @qd.l
    public final u l(@qd.l u uVar) {
        u uVar2 = f31323g;
        if (Intrinsics.g(uVar, uVar2) || equals(uVar2)) {
            return uVar2;
        }
        long j10 = uVar.f31326c;
        long j11 = this.f31326c;
        if (j10 == j11) {
            long[] jArr = uVar.f31327d;
            long[] jArr2 = this.f31327d;
            if (jArr == jArr2) {
                long j12 = this.f31324a;
                long j13 = uVar.f31324a;
                long j14 = j12 & j13;
                long j15 = this.f31325b;
                long j16 = uVar.f31325b;
                return (j14 == 0 && (j15 & j16) == 0 && jArr2 == null) ? uVar2 : new u(j12 & j13, j15 & j16, j11, jArr2);
            }
        }
        u uVarX = uVar2;
        long[] jArr3 = this.f31327d;
        int i10 = 0;
        if (jArr3 == null) {
            if (jArr3 != null) {
                for (long j17 : jArr3) {
                    if (uVar.s(j17)) {
                        uVarX = uVarX.x(j17);
                    }
                }
            }
            u uVarX2 = uVarX;
            if (this.f31325b != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.f31325b & (1 << i11)) != 0) {
                        long j18 = this.f31326c + ((long) i11);
                        if (uVar.s(j18)) {
                            uVarX2 = uVarX2.x(j18);
                        }
                    }
                }
            }
            if (this.f31324a != 0) {
                while (i10 < 64) {
                    if ((this.f31324a & (1 << i10)) != 0) {
                        long j19 = this.f31326c + ((long) i10) + ((long) 64);
                        if (uVar.s(j19)) {
                            uVarX2 = uVarX2.x(j19);
                        }
                    }
                    i10++;
                }
            }
            return uVarX2;
        }
        long[] jArr4 = uVar.f31327d;
        if (jArr4 != null) {
            for (long j20 : jArr4) {
                if (s(j20)) {
                    uVarX = uVarX.x(j20);
                }
            }
        }
        u uVarX3 = uVarX;
        if (uVar.f31325b != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((uVar.f31325b & (1 << i12)) != 0) {
                    long j21 = uVar.f31326c + ((long) i12);
                    if (s(j21)) {
                        uVarX3 = uVarX3.x(j21);
                    }
                }
            }
        }
        if (uVar.f31324a != 0) {
            while (i10 < 64) {
                if ((uVar.f31324a & (1 << i10)) != 0) {
                    long j22 = uVar.f31326c + ((long) i10) + ((long) 64);
                    if (s(j22)) {
                        uVarX3 = uVarX3.x(j22);
                    }
                }
                i10++;
            }
        }
        return uVarX3;
    }

    @qd.l
    public final u m(@qd.l u uVar) {
        u uVarN;
        u uVar2 = f31323g;
        if (uVar == uVar2) {
            return this;
        }
        if (this == uVar2) {
            return uVar2;
        }
        long j10 = uVar.f31326c;
        long j11 = this.f31326c;
        if (j10 == j11) {
            long[] jArr = uVar.f31327d;
            long[] jArr2 = this.f31327d;
            if (jArr == jArr2) {
                return new u((~uVar.f31324a) & this.f31324a, (~uVar.f31325b) & this.f31325b, j11, jArr2);
            }
        }
        long[] jArr3 = uVar.f31327d;
        if (jArr3 != null) {
            uVarN = this;
            for (long j12 : jArr3) {
                uVarN = uVarN.n(j12);
            }
        } else {
            uVarN = this;
        }
        if (uVar.f31325b != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((uVar.f31325b & (1 << i10)) != 0) {
                    uVarN = uVarN.n(uVar.f31326c + ((long) i10));
                }
            }
        }
        if (uVar.f31324a != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((uVar.f31324a & (1 << i11)) != 0) {
                    uVarN = uVarN.n(uVar.f31326c + ((long) i11) + ((long) 64));
                }
            }
        }
        return uVarN;
    }

    @qd.l
    public final u n(long j10) {
        long[] jArr;
        int iA;
        long j11 = j10 - this.f31326c;
        long j12 = 0;
        if (Intrinsics.u(j11, j12) >= 0 && Intrinsics.u(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f31325b;
            if ((j14 & j13) != 0) {
                return new u(this.f31324a, j14 & (~j13), this.f31326c, this.f31327d);
            }
        } else if (Intrinsics.u(j11, 64) >= 0 && Intrinsics.u(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f31324a;
            if ((j16 & j15) != 0) {
                return new u(j16 & (~j15), this.f31325b, this.f31326c, this.f31327d);
            }
        } else if (Intrinsics.u(j11, j12) < 0 && (jArr = this.f31327d) != null && (iA = v.a(jArr, j10)) >= 0) {
            return new u(this.f31324a, this.f31325b, this.f31326c, v.v(jArr, iA));
        }
        return this;
    }

    public final void q(@qd.l Function1<? super Long, Unit> function1) {
        long[] jArr = this.f31327d;
        if (jArr != null) {
            for (long j10 : jArr) {
                function1.invoke(Long.valueOf(j10));
            }
        }
        if (this.f31325b != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((this.f31325b & (1 << i10)) != 0) {
                    function1.invoke(Long.valueOf(this.f31326c + ((long) i10)));
                }
            }
        }
        if (this.f31324a != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((this.f31324a & (1 << i11)) != 0) {
                    function1.invoke(Long.valueOf(this.f31326c + ((long) i11) + ((long) 64)));
                }
            }
        }
    }

    public final boolean s(long j10) {
        long[] jArr;
        long j11 = j10 - this.f31326c;
        long j12 = 0;
        return (Intrinsics.u(j11, j12) < 0 || Intrinsics.u(j11, (long) 64) >= 0) ? (Intrinsics.u(j11, (long) 64) < 0 || Intrinsics.u(j11, (long) 128) >= 0) ? Intrinsics.u(j11, j12) <= 0 && (jArr = this.f31327d) != null && v.a(jArr, j10) >= 0 : ((1 << (((int) j11) - 64)) & this.f31324a) != 0 : ((1 << ((int) j11)) & this.f31325b) != 0;
    }

    public final long t(long j10) {
        long[] jArr = this.f31327d;
        if (jArr != null) {
            return jArr[0];
        }
        long j11 = this.f31325b;
        if (j11 != 0) {
            return this.f31326c + ((long) Long.numberOfTrailingZeros(j11));
        }
        long j12 = this.f31324a;
        return j12 != 0 ? this.f31326c + ((long) 64) + ((long) Long.numberOfTrailingZeros(j12)) : j10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(this, 10));
        Iterator<Long> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().longValue()));
        }
        return bc.a(sb2, d.l(arrayList, null, null, null, 0, null, null, 63, null), ']');
    }

    @qd.l
    public final u w(@qd.l u uVar) {
        u uVarX;
        u uVar2 = f31323g;
        if (uVar == uVar2) {
            return this;
        }
        if (this == uVar2) {
            return uVar;
        }
        long j10 = uVar.f31326c;
        long j11 = this.f31326c;
        if (j10 == j11) {
            long[] jArr = uVar.f31327d;
            long[] jArr2 = this.f31327d;
            if (jArr == jArr2) {
                return new u(uVar.f31324a | this.f31324a, uVar.f31325b | this.f31325b, j11, jArr2);
            }
        }
        long[] jArr3 = this.f31327d;
        int i10 = 0;
        if (jArr3 == null) {
            if (jArr3 != null) {
                for (long j12 : jArr3) {
                    uVar = uVar.x(j12);
                }
            }
            if (this.f31325b != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.f31325b & (1 << i11)) != 0) {
                        uVar = uVar.x(this.f31326c + ((long) i11));
                    }
                }
            }
            if (this.f31324a != 0) {
                while (i10 < 64) {
                    if ((this.f31324a & (1 << i10)) != 0) {
                        uVar = uVar.x(this.f31326c + ((long) i10) + ((long) 64));
                    }
                    i10++;
                }
            }
            return uVar;
        }
        long[] jArr4 = uVar.f31327d;
        if (jArr4 != null) {
            uVarX = this;
            for (long j13 : jArr4) {
                uVarX = uVarX.x(j13);
            }
        } else {
            uVarX = this;
        }
        if (uVar.f31325b != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((uVar.f31325b & (1 << i12)) != 0) {
                    uVarX = uVarX.x(uVar.f31326c + ((long) i12));
                }
            }
        }
        if (uVar.f31324a != 0) {
            while (i10 < 64) {
                if ((uVar.f31324a & (1 << i10)) != 0) {
                    uVarX = uVarX.x(uVar.f31326c + ((long) i10) + ((long) 64));
                }
                i10++;
            }
        }
        return uVarX;
    }

    @qd.l
    public final u x(long j10) {
        long j11;
        long j12;
        long[] jArrB;
        long j13 = j10 - this.f31326c;
        long j14 = 0;
        if (Intrinsics.u(j13, j14) < 0 || Intrinsics.u(j13, 64) >= 0) {
            long j15 = 64;
            if (Intrinsics.u(j13, j15) < 0 || Intrinsics.u(j13, 128) >= 0) {
                long j16 = 128;
                if (Intrinsics.u(j13, j16) < 0) {
                    long[] jArr = this.f31327d;
                    if (jArr == null) {
                        return new u(this.f31324a, this.f31325b, this.f31326c, new long[]{j10});
                    }
                    int iA = v.a(jArr, j10);
                    if (iA < 0) {
                        return new u(this.f31324a, this.f31325b, this.f31326c, v.u(jArr, -(iA + 1), j10));
                    }
                } else if (!s(j10)) {
                    long j17 = this.f31324a;
                    long j18 = this.f31325b;
                    long j19 = this.f31326c;
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j15) * j15;
                    if (Intrinsics.u(j21, j14) < 0) {
                        j21 = (Long.MAX_VALUE - j16) + j20;
                    }
                    t tVar = null;
                    long j22 = j17;
                    while (true) {
                        if (Intrinsics.u(j19, j21) >= 0) {
                            j11 = j19;
                            j12 = j18;
                            break;
                        }
                        if (j18 != 0) {
                            if (tVar == null) {
                                tVar = new t(this.f31327d);
                            }
                            for (int i10 = 0; i10 < 64; i10++) {
                                if (((1 << i10) & j18) != 0) {
                                    tVar.a(((long) i10) + j19);
                                }
                            }
                        }
                        if (j22 == 0) {
                            j11 = j21;
                            j12 = 0;
                            break;
                        }
                        j19 += j15;
                        j18 = j22;
                        j22 = 0;
                    }
                    if (tVar == null || (jArrB = tVar.b()) == null) {
                        jArrB = this.f31327d;
                    }
                    return new u(j22, j12, j11, jArrB).x(j10);
                }
            } else {
                long j23 = 1 << (((int) j13) - 64);
                long j24 = this.f31324a;
                if ((j24 & j23) == 0) {
                    return new u(j24 | j23, this.f31325b, this.f31326c, this.f31327d);
                }
            }
        } else {
            long j25 = 1 << ((int) j13);
            long j26 = this.f31325b;
            if ((j26 & j25) == 0) {
                return new u(this.f31324a, j26 | j25, this.f31326c, this.f31327d);
            }
        }
        return this;
    }
}