package androidx.compose.runtime;

import androidx.compose.runtime.u3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001b\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0004H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001c\u0010\b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0006j\u0002`\u0007H\u0082\b¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aE\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\"0!*\u00020\u001b2\n\u0010\u001c\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0000¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u0004\u0018\u00010\u001e*\u00020\u001b2\n\u0010\u001c\u001a\u00060\u0006j\u0002`\u0007H\u0000¢\u0006\u0004\b%\u0010&\u001a;\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\u0004\b\u0000\u0010'2\u001d\u0010,\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000)\u0012\u0004\u0012\u00020*0(¢\u0006\u0002\b+H\u0082\b¢\u0006\u0004\b.\u0010/\u001a7\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000103\"\b\b\u0000\u00100*\u00020\u001f\"\b\b\u0001\u00101*\u00020\u001f2\u0006\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105\u001a/\u00109\u001a\u0004\u0018\u00010\u001f2\b\u00106\u001a\u0004\u0018\u00010\u001f2\b\u00107\u001a\u0004\u0018\u00010\u001f2\b\u00108\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010<\u001a\u00020\u0006*\u00020;H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010>\u001a\u00020;*\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010?\u001a/\u0010B\u001a\u00060\u0000j\u0002`\u0001*\u00020\u00162\n\u0010@\u001a\u00060\u0000j\u0002`\u00012\n\u0010A\u001a\u00060\u0000j\u0002`\u0001H\u0002¢\u0006\u0004\bB\u0010C\u001a;\u0010F\u001a\u00060\u0006j\u0002`\u0007*\u00020D2\n\u0010E\u001a\u00060\u0006j\u0002`\u00072\n\u0010@\u001a\u00060\u0006j\u0002`\u00072\n\u0010A\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\bF\u0010G\u001a,\u0010I\u001a\u00020;*\u00020D2\n\u0010E\u001a\u00060\u0006j\u0002`\u00072\n\u0010H\u001a\u00060\u0006j\u0002`\u0007H\u0082\b¢\u0006\u0004\bI\u0010J\u001a'\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0!*\u00020\u00162\n\u0010\u001c\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\bK\u0010L\"\u001c\u0010O\u001a\u00020;*\u00060\u0000j\u0002`\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N*\u0010\b\u0002\u0010P\"\u0002`\u00012\u00060\u0000j\u0002`\u0001¨\u0006Q"}, d2 = {"", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "A", "(J)J", "Landroidx/compose/runtime/VirtualGroupHandle;", "z", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "y", "(I)J", "Landroidx/compose/runtime/h0;", "Landroidx/compose/runtime/u3;", "k", "(Landroidx/compose/runtime/h0;)Landroidx/compose/runtime/u3;", "Landroidx/compose/runtime/g7;", "Landroidx/compose/runtime/y3;", "l", "(Landroidx/compose/runtime/g7;)Landroidx/compose/runtime/y3;", "Landroidx/compose/runtime/m7;", "Landroidx/compose/runtime/l7;", "m", "(Landroidx/compose/runtime/m7;)Landroidx/compose/runtime/l7;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "Landroidx/compose/runtime/m0;", "context", "s", "(Landroidx/compose/runtime/composer/linkbuffer/r;Landroidx/compose/runtime/m0;)Ljava/lang/Integer;", "Landroidx/compose/runtime/composer/linkbuffer/e0;", "group", "Landroidx/compose/runtime/collection/i;", "Landroidx/compose/runtime/m6;", "", "invalidations", "", "Lkotlin/Pair;", "r", "(Landroidx/compose/runtime/composer/linkbuffer/e0;ILandroidx/collection/r2;)Ljava/util/List;", "v", "(Landroidx/compose/runtime/composer/linkbuffer/e0;I)Landroidx/compose/runtime/m6;", "T", "Lkotlin/Function1;", "Landroidx/collection/s2;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "Landroidx/collection/j3;", "n", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/j3;", "K", "V", "initialCapacity", "Landroidx/compose/runtime/collection/c;", "x", "(I)Landroidx/collection/r2;", "value", "left", "right", "u", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "j", "(Z)I", "i", "(I)Z", "a", "b", "t", "(Landroidx/compose/runtime/composer/linkbuffer/r;JJ)J", "Landroidx/compose/runtime/composer/linkbuffer/t;", "parent", "q", "(Landroidx/compose/runtime/composer/linkbuffer/t;III)I", "child", "o", "(Landroidx/compose/runtime/composer/linkbuffer/t;II)Z", "p", "(Landroidx/compose/runtime/composer/linkbuffer/r;I)Ljava/util/List;", "w", "(J)Z", "isInsertHandle", "VirtualGroupHandle", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposerKt\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 5 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReader\n+ 6 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 7 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 8 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 11 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 13 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,3250:1\n3122#1,2:3307\n3124#1:3337\n3234#1:3365\n3235#1:3384\n3234#1:3385\n3235#1:3404\n70#2:3251\n70#2:3256\n1409#3,4:3252\n1395#3,4:3379\n1395#3,4:3399\n1395#3,4:3411\n1395#3,4:3436\n96#4,3:3257\n350#4:3264\n351#4,2:3266\n353#4,8:3275\n100#4:3283\n362#4,3:3284\n101#4,2:3305\n326#4,5:3309\n96#4,3:3441\n100#4,3:3471\n420#5,3:3260\n423#5,2:3287\n425#5,15:3290\n407#5,5:3444\n529#6:3263\n529#6:3289\n961#7:3265\n1080#7:3269\n1077#7:3271\n1082#7:3273\n949#7:3323\n955#7:3327\n952#7:3373\n952#7:3393\n952#7:3405\n952#7:3406\n952#7:3407\n952#7:3408\n952#7:3409\n952#7:3410\n955#7:3417\n949#7:3421\n952#7:3430\n949#7:3457\n955#7:3461\n709#8:3268\n710#8:3270\n711#8:3272\n712#8:3274\n549#8,6:3314\n555#8,2:3321\n557#8,3:3324\n560#8,4:3328\n564#8,4:3333\n530#8,7:3366\n537#8,5:3374\n542#8:3383\n530#8,7:3386\n537#8,5:3394\n542#8:3403\n518#8,2:3415\n520#8,3:3418\n524#8:3422\n530#8,7:3423\n537#8,5:3431\n542#8:3440\n574#8,8:3449\n582#8,3:3458\n585#8,4:3462\n589#8,4:3467\n1#9:3320\n84#10:3332\n84#10:3466\n130#11:3338\n131#11:3364\n357#12,4:3339\n329#12,6:3343\n339#12,3:3350\n342#12,9:3354\n361#12:3363\n1399#13:3349\n1270#13:3353\n*S KotlinDebug\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposerKt\n*L\n3060#1:3307,2\n3060#1:3337\n3150#1:3365\n3150#1:3384\n3155#1:3385\n3155#1:3404\n118#1:3251\n131#1:3256\n125#1:3252,4\n3150#1:3379,4\n3155#1:3399,4\n3205#1:3411,4\n3234#1:3436,4\n3029#1:3257,3\n3035#1:3264\n3035#1:3266,2\n3035#1:3275,8\n3029#1:3283\n3035#1:3284,3\n3029#1:3305,2\n3061#1:3309,5\n3240#1:3441,3\n3240#1:3471,3\n3030#1:3260,3\n3030#1:3287,2\n3030#1:3290,15\n3241#1:3444,5\n3034#1:3263\n3032#1:3289\n3035#1:3265\n3035#1:3269\n3035#1:3271\n3035#1:3273\n3061#1:3323\n3061#1:3327\n3150#1:3373\n3155#1:3393\n3160#1:3405\n3161#1:3406\n3180#1:3407\n3188#1:3408\n3197#1:3409\n3201#1:3410\n3223#1:3417\n3223#1:3421\n3234#1:3430\n3241#1:3457\n3241#1:3461\n3035#1:3268\n3035#1:3270\n3035#1:3272\n3035#1:3274\n3061#1:3314,6\n3061#1:3321,2\n3061#1:3324,3\n3061#1:3328,4\n3061#1:3333,4\n3150#1:3366,7\n3150#1:3374,5\n3150#1:3383\n3155#1:3386,7\n3155#1:3394,5\n3155#1:3403\n3223#1:3415,2\n3223#1:3418,3\n3223#1:3422\n3234#1:3423,7\n3234#1:3431,5\n3234#1:3440\n3241#1:3449,8\n3241#1:3458,3\n3241#1:3462,4\n3241#1:3467,4\n3061#1:3332\n3241#1:3466\n3066#1:3338\n3066#1:3364\n3066#1:3339,4\n3066#1:3343,6\n3066#1:3350,3\n3066#1:3354,9\n3066#1:3363\n3066#1:3349\n3066#1:3353\n*E\n"})
public final class v3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (-10) - ((int) j10);
        UInt.h(i11);
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    public static final boolean a(int i10) {
        return i10 != 0;
    }

    public static final int b(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static final androidx.collection.r2 g(int i10) {
        return new androidx.collection.r2(i10);
    }

    private static final boolean i(int i10) {
        return i10 != 0;
    }

    private static final int j(boolean z10) {
        return z10 ? 1 : 0;
    }

    @qd.l
    public static final u3 k(@qd.l h0 h0Var) {
        u3 u3Var = h0Var instanceof u3 ? (u3) h0Var : null;
        if (u3Var != null) {
            return u3Var;
        }
        throw o0.a("Inconsistent composition");
    }

    @qd.l
    public static final y3 l(@qd.l g7 g7Var) {
        y3 y3Var = g7Var instanceof y3 ? (y3) g7Var : null;
        if (y3Var != null) {
            return y3Var;
        }
        throw o0.a("Inconsistent composition");
    }

    @qd.l
    public static final l7 m(@qd.l m7 m7Var) {
        l7 l7Var = m7Var instanceof l7 ? (l7) m7Var : null;
        if (l7Var != null) {
            return l7Var;
        }
        throw o0.a("Inconsistent composition");
    }

    private static final <T> androidx.collection.j3<T> n(Function1<? super androidx.collection.s2<T>, Unit> function1) {
        androidx.collection.s2 s2VarB = androidx.collection.k3.b();
        function1.invoke(s2VarB);
        return s2VarB;
    }

    private static final boolean o(androidx.compose.runtime.composer.linkbuffer.t tVar, int i10, int i11) {
        int[] iArrP = tVar.p();
        int i12 = i11;
        while (true) {
            if (i12 <= 0) {
                if (!(i12 != 0)) {
                    t3.a("Traversing parent of group not in the slot table: ", i11);
                }
                return false;
            }
            if (i12 == i10) {
                return true;
            }
            i12 = iArrP[i12 + 2];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> p(androidx.compose.runtime.composer.linkbuffer.r rVar, int i10) {
        boolean z10;
        int i11;
        ArrayList arrayList = new ArrayList();
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = rVar.Q0();
        try {
            androidx.compose.runtime.composer.linkbuffer.t tVarA = androidx.compose.runtime.composer.linkbuffer.e0.a(e0VarQ0);
            if (i10 >= 0) {
                a3 a3Var = new a3();
                int[] iArrP = tVarA.p();
                int iJ = i10;
                while (true) {
                    if (e0VarQ0.X(iJ)) {
                        arrayList.add(e0VarQ0.b0(iJ));
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (iJ != i10 && (i11 = iArrP[iJ + 1]) >= 0) {
                        a3Var.l(i11);
                    }
                    iJ = iArrP[iJ + 3];
                    if (!z10 || iJ < 0) {
                        if (a3Var.f29555b == 0) {
                            break;
                        }
                        iJ = a3Var.j();
                    }
                }
            }
            Unit unit = Unit.f107790a;
            e0VarQ0.f();
            return arrayList;
        } catch (Throwable th) {
            e0VarQ0.f();
            throw th;
        }
    }

    private static final int q(androidx.compose.runtime.composer.linkbuffer.t tVar, int i10, int i11, int i12) {
        if (i11 != -1) {
            if (i12 != -1) {
                int[] iArrP = tVar.p();
                for (int i13 = iArrP[i10 + 3]; i13 > 0; i13 = iArrP[i13 + 1]) {
                    if (i13 != i11) {
                        if (i13 != i12) {
                        }
                    }
                }
                throw o0.a("Unexpected slot table structure");
            }
            return i11;
        }
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<Pair<m6, Object>> r(@qd.l androidx.compose.runtime.composer.linkbuffer.e0 e0Var, int i10, @qd.l androidx.collection.r2<Object, Object> r2Var) {
        int i11;
        if (r2Var.x()) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        androidx.collection.s2 s2VarB = androidx.collection.k3.b();
        androidx.compose.runtime.composer.linkbuffer.t tVarQ0 = e0Var.L().q0();
        if (i10 >= 0) {
            a3 a3Var = new a3();
            int[] iArrP = tVarQ0.p();
            int iJ = i10;
            while (true) {
                m6 m6VarV = v(e0Var, iJ);
                if (m6VarV != null) {
                    s2VarB.C(m6VarV);
                }
                if (iJ != i10 && (i11 = iArrP[iJ + 1]) >= 0) {
                    a3Var.l(i11);
                }
                iJ = iArrP[iJ + 3];
                if (iJ < 0) {
                    if (a3Var.f29555b == 0) {
                        break;
                    }
                    iJ = a3Var.j();
                }
            }
        }
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j10) < 128) {
                            int i15 = (i12 << 3) + i14;
                            Object obj = objArr[i15];
                            Object obj2 = objArr2[i15];
                            Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            m6 m6Var = (m6) obj;
                            if (s2VarB.e(m6Var)) {
                                ((ListBuilder) listJ).add(new Pair(m6Var, obj2));
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return CollectionsKt.b(listJ);
    }

    @qd.m
    public static final Integer s(@qd.l androidx.compose.runtime.composer.linkbuffer.r rVar, @qd.l m0 m0Var) {
        int i10;
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = rVar.Q0();
        try {
            int iX0 = rVar.x0();
            int iJ = e0VarQ0.j(iX0);
            loop0: while (iJ != -1) {
                if ((rVar.B0(iJ) & 1073741824) == 1073741824 && (i10 = androidx.compose.runtime.composer.linkbuffer.r.X(rVar)[iJ + 5]) != -1) {
                    androidx.compose.runtime.composer.linkbuffer.t tVarQ0 = rVar.q0();
                    int iN = (i10 & 15) + 1;
                    int i11 = i10 >> 4;
                    if (iN > 15) {
                        iN = androidx.compose.runtime.composer.linkbuffer.t.a(tVarQ0).n(i11);
                    }
                    for (int i12 = 0; i12 < iN; i12++) {
                        Object obj = androidx.compose.runtime.composer.linkbuffer.r.Y(rVar)[i11 + i12];
                        if (Intrinsics.g(obj, h0.f30440a.a())) {
                            break;
                        }
                        g7 g7Var = obj instanceof g7 ? (g7) obj : null;
                        f7 f7VarA = g7Var != null ? g7Var.a() : null;
                        u3.a aVar = f7VarA instanceof u3.a ? (u3.a) f7VarA : null;
                        if (aVar != null && Intrinsics.g(aVar.a(), m0Var)) {
                            Integer numValueOf = Integer.valueOf(iJ);
                            e0VarQ0.f();
                            return numValueOf;
                        }
                    }
                }
                int iJ2 = e0VarQ0.j(iJ);
                if (iJ2 == -1 || (rVar.B0(iJ) & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                    int iE0 = iJ;
                    iJ = e0VarQ0.a0(iJ);
                    while (iJ == -1) {
                        iE0 = e0VarQ0.e0(iE0);
                        if (iE0 == -1 || iE0 == iX0) {
                            break loop0;
                        }
                        iJ = e0VarQ0.a0(iE0);
                    }
                } else {
                    iJ = iJ2;
                }
            }
            Unit unit = Unit.f107790a;
            e0VarQ0.f();
            return null;
        } catch (Throwable th) {
            e0VarQ0.f();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a6, code lost:
    
        if (r12 == r13) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bf, code lost:
    
        if (r13 == r12) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long t(androidx.compose.runtime.composer.linkbuffer.r rVar, long j10, long j11) {
        int i10;
        if (j10 != j11) {
            androidx.compose.runtime.composer.linkbuffer.t tVarQ0 = rVar.q0();
            int[] iArrP = tVarQ0.p();
            int i11 = (int) j10;
            if (i11 == -1) {
                int i12 = (int) j11;
                if (i12 == -1) {
                    i10 = (int) (j10 >>> 32);
                } else {
                    int i13 = (int) (j10 >>> 32);
                    int[] iArrP2 = tVarQ0.p();
                    int i14 = i12;
                    while (i14 > 0) {
                        if (i14 == i13) {
                            return j11;
                        }
                        i14 = iArrP2[i14 + 2];
                    }
                    if (!(i14 != 0)) {
                        t3.a("Traversing parent of group not in the slot table: ", i12);
                    }
                    i10 = i13;
                }
            } else {
                i10 = i11;
            }
            int i15 = (int) j11;
            if (i15 == -1) {
                if (i11 == -1) {
                    i15 = (int) (j11 >>> 32);
                } else {
                    i15 = (int) (j11 >>> 32);
                    int[] iArrP3 = tVarQ0.p();
                    int i16 = i11;
                    while (i16 > 0) {
                        if (i16 == i15) {
                            return j10;
                        }
                        i16 = iArrP3[i16 + 2];
                    }
                    if (!(i16 != 0)) {
                        t3.a("Traversing parent of group not in the slot table: ", i11);
                    }
                }
            }
            if (i10 != i15) {
                int i17 = i10 == -1 ? -1 : iArrP[i10 + 2];
                int i18 = i15 != -1 ? iArrP[i15 + 2] : -1;
                if (i17 != i15) {
                    if (i18 != i10) {
                        if (i17 != i18) {
                            int iJ = tVarQ0.j(i10, rVar.x0());
                            int iJ2 = tVarQ0.j(i15, rVar.x0());
                            if (iJ > iJ2) {
                                int i19 = iJ - iJ2;
                                int i20 = 0;
                                while (i20 < i19) {
                                    i20++;
                                    i10 = i17;
                                    i17 = iArrP[i17 + 2];
                                }
                            } else {
                                int i21 = iJ2 - iJ;
                                int i22 = 0;
                                while (i22 < i21) {
                                    i22++;
                                    i15 = i18;
                                    i18 = iArrP[i18 + 2];
                                }
                            }
                            int i23 = i10;
                            int i24 = i17;
                            int i25 = i23;
                            int i26 = i15;
                            int i27 = i18;
                            while (i24 != i27) {
                                int i28 = i24;
                                i24 = iArrP[i24 + 2];
                                i25 = i28;
                                int i29 = i27;
                                i27 = iArrP[i27 + 2];
                                i26 = i29;
                            }
                            int i30 = i24;
                            i10 = i25;
                            i17 = i30;
                            i15 = i26;
                        }
                        if (!(i10 != i15)) {
                            j0.d("Unexpected slot table structure");
                        }
                        int iQ = q(tVarQ0, i17, i10, i15);
                        if (iQ != i10) {
                            if (iQ != i15) {
                                throw o0.a("Unexpected slot table structure");
                            }
                        }
                    }
                }
                return j11;
            }
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object u(Object obj, Object obj2, Object obj3) {
        h3 h3Var = obj instanceof h3 ? (h3) obj : null;
        if (h3Var == null) {
            return null;
        }
        if (Intrinsics.g(h3Var.e(), obj2) && Intrinsics.g(h3Var.f(), obj3)) {
            return obj;
        }
        Object objU = u(h3Var.e(), obj2, obj3);
        return objU == null ? u(h3Var.f(), obj2, obj3) : objU;
    }

    @qd.m
    public static final m6 v(@qd.l androidx.compose.runtime.composer.linkbuffer.e0 e0Var, int i10) {
        Object objZ = e0Var.z(i10, 0);
        if (objZ instanceof m6) {
            return (m6) objZ;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(long j10) {
        return ((int) j10) < -8;
    }

    private static final <K, V> androidx.collection.r2<Object, Object> x(int i10) {
        return new androidx.collection.r2<>(i10);
    }

    private static final long y(int i10) {
        UInt.h(i10);
        return (((long) 0) << 32) | (((long) i10) & 4294967295L);
    }

    private static final long z(long j10) {
        return j10;
    }
}