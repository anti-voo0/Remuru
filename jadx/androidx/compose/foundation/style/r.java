package androidx.compose.foundation.style;

import androidx.compose.foundation.style.k;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0003\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\n\"\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a4\u0010\u0012\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a4\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a4\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a4\u0010\u001b\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u000fH\u0082\b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/style/k;", "other", "h", "(Landroidx/compose/foundation/style/k;Landroidx/compose/foundation/style/k;)Landroidx/compose/foundation/style/k;", "style1", "style2", "a", "style3", "b", "(Landroidx/compose/foundation/style/k;Landroidx/compose/foundation/style/k;Landroidx/compose/foundation/style/k;)Landroidx/compose/foundation/style/k;", "", "styles", "c", "([Landroidx/compose/foundation/style/k;)Landroidx/compose/foundation/style/k;", "T", "Lkotlin/Function1;", "", "predicate", "d", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "", "e", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "f", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "block", "g", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Style.kt\nandroidx/compose/foundation/style/StyleKt\n*L\n1#1,178:1\n129#1,4:179\n136#1,5:183\n144#1,5:188\n152#1,4:193\n*S KotlinDebug\n*F\n+ 1 Style.kt\nandroidx/compose/foundation/style/StyleKt\n*L\n108#1:179,4\n109#1:183,5\n112#1:188,5\n116#1:193,4\n*E\n"})
public final class r {
    @c
    @qd.l
    public static final k a(@qd.l k kVar, @qd.l k kVar2) {
        k.a aVar = k.f12958a;
        if (kVar == aVar) {
            return kVar2;
        }
        if (kVar2 == aVar) {
            return kVar;
        }
        boolean z10 = kVar instanceof b;
        if (z10 && (kVar2 instanceof b)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.b(((b) kVar).b());
            spreadBuilder.b(((b) kVar2).b());
            return c((k[]) spreadBuilder.d(new k[spreadBuilder.c()]));
        }
        if (z10) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
            spreadBuilder2.b(((b) kVar).b());
            spreadBuilder2.a(kVar2);
            return c((k[]) spreadBuilder2.d(new k[spreadBuilder2.c()]));
        }
        if (!(kVar2 instanceof b)) {
            return new b(kVar, kVar2);
        }
        SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
        spreadBuilder3.a(kVar);
        spreadBuilder3.b(((b) kVar2).b());
        return c((k[]) spreadBuilder3.d(new k[spreadBuilder3.c()]));
    }

    @c
    @qd.l
    public static final k b(@qd.l k kVar, @qd.l k kVar2, @qd.l k kVar3) {
        k.a aVar = k.f12958a;
        if (kVar == aVar) {
            return a(kVar2, kVar3);
        }
        if (kVar2 == aVar) {
            return a(kVar, kVar3);
        }
        if (kVar3 == aVar) {
            return a(kVar, kVar2);
        }
        boolean z10 = kVar instanceof b;
        if (z10 && (kVar2 instanceof b) && (kVar3 instanceof b)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.b(((b) kVar).b());
            spreadBuilder.b(((b) kVar2).b());
            spreadBuilder.b(((b) kVar3).b());
            return c((k[]) spreadBuilder.d(new k[spreadBuilder.c()]));
        }
        if (z10 && (kVar2 instanceof b)) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(3);
            spreadBuilder2.b(((b) kVar).b());
            spreadBuilder2.b(((b) kVar2).b());
            spreadBuilder2.a(kVar3);
            return c((k[]) spreadBuilder2.d(new k[spreadBuilder2.c()]));
        }
        if (z10 && (kVar3 instanceof b)) {
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(3);
            spreadBuilder3.b(((b) kVar).b());
            spreadBuilder3.a(kVar2);
            spreadBuilder3.b(((b) kVar3).b());
            return c((k[]) spreadBuilder3.d(new k[spreadBuilder3.c()]));
        }
        boolean z11 = kVar2 instanceof b;
        if (z11 && (kVar3 instanceof b)) {
            SpreadBuilder spreadBuilder4 = new SpreadBuilder(3);
            spreadBuilder4.a(kVar);
            spreadBuilder4.b(((b) kVar2).b());
            spreadBuilder4.b(((b) kVar3).b());
            return c((k[]) spreadBuilder4.d(new k[spreadBuilder4.c()]));
        }
        if (z10) {
            SpreadBuilder spreadBuilder5 = new SpreadBuilder(3);
            spreadBuilder5.b(((b) kVar).b());
            spreadBuilder5.a(kVar2);
            spreadBuilder5.a(kVar3);
            return c((k[]) spreadBuilder5.d(new k[spreadBuilder5.c()]));
        }
        if (z11) {
            SpreadBuilder spreadBuilder6 = new SpreadBuilder(3);
            spreadBuilder6.a(kVar);
            spreadBuilder6.b(((b) kVar2).b());
            spreadBuilder6.a(kVar3);
            return c((k[]) spreadBuilder6.d(new k[spreadBuilder6.c()]));
        }
        if (!(kVar3 instanceof b)) {
            return c(kVar, kVar2, kVar3);
        }
        SpreadBuilder spreadBuilder7 = new SpreadBuilder(3);
        spreadBuilder7.a(kVar);
        spreadBuilder7.a(kVar2);
        spreadBuilder7.b(((b) kVar3).b());
        return c((k[]) spreadBuilder7.d(new k[spreadBuilder7.c()]));
    }

    @c
    @qd.l
    public static final k c(@qd.l k... kVarArr) {
        int i10 = 0;
        for (k kVar : kVarArr) {
            if (kVar == k.f12958a) {
                int i11 = 0;
                for (k kVar2 : kVarArr) {
                    if (kVar2 != k.f12958a) {
                        i11++;
                    }
                }
                if (i11 == 0) {
                    return k.f12958a;
                }
                if (i11 == 1) {
                    int length = kVarArr.length;
                    while (i10 < length) {
                        k kVar3 = kVarArr[i10];
                        if (kVar3 != k.f12958a) {
                            return kVar3;
                        }
                        i10++;
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                k[] kVarArr2 = new k[i11];
                int length2 = kVarArr.length;
                int i12 = 0;
                while (i10 < length2) {
                    k kVar4 = kVarArr[i10];
                    if (kVar4 != k.f12958a) {
                        kVarArr2[i12] = kVar4;
                        i12++;
                    }
                    i10++;
                }
                return new b((k[]) Arrays.copyOf(kVarArr2, i11));
            }
        }
        return new b((k[]) Arrays.copyOf(kVarArr, kVarArr.length));
    }

    private static final <T> boolean d(T[] tArr, Function1<? super T, Boolean> function1) {
        for (T t10 : tArr) {
            if (function1.invoke(t10).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private static final <T> int e(T[] tArr, Function1<? super T, Boolean> function1) {
        int i10 = 0;
        for (T t10 : tArr) {
            if (function1.invoke(t10).booleanValue()) {
                i10++;
            }
        }
        return i10;
    }

    private static final <T> T f(T[] tArr, Function1<? super T, Boolean> function1) {
        for (T t10 : tArr) {
            if (function1.invoke(t10).booleanValue()) {
                return t10;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final <T> void g(T[] tArr, Function1<? super T, Unit> function1) {
        for (T t10 : tArr) {
            function1.invoke(t10);
        }
    }

    @c
    @qd.l
    public static final k h(@qd.l k kVar, @qd.l k kVar2) {
        return a(kVar, kVar2);
    }
}