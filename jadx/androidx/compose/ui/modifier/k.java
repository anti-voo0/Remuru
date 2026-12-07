package androidx.compose.ui.modifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a!\u0010\u0006\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\n\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00032\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u0010\u001a\u00020\u00002\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00042\u001a\u0010\u000f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u000e\"\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001aq\u0010\u0016\u001a\u00020\u00002\u0016\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\b2\u0016\u0010\u0014\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\b22\u0010\u0015\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\b0\u000e\"\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0018\u001a\u00020\u00002\u001a\u0010\u000f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u000e\"\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aC\u0010\u001a\u001a\u00020\u000022\u0010\u0015\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\b0\u000e\"\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00120\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/modifier/i;", "a", "()Landroidx/compose/ui/modifier/i;", "T", "Landroidx/compose/ui/modifier/c;", "key", "b", "(Landroidx/compose/ui/modifier/c;)Landroidx/compose/ui/modifier/i;", "Lkotlin/Pair;", "entry", "d", "(Lkotlin/Pair;)Landroidx/compose/ui/modifier/i;", "key1", "key2", "", "keys", "c", "(Landroidx/compose/ui/modifier/c;Landroidx/compose/ui/modifier/c;[Landroidx/compose/ui/modifier/c;)Landroidx/compose/ui/modifier/i;", "", "entry1", "entry2", "entries", "e", "(Lkotlin/Pair;Lkotlin/Pair;[Lkotlin/Pair;)Landroidx/compose/ui/modifier/i;", "f", "([Landroidx/compose/ui/modifier/c;)Landroidx/compose/ui/modifier/i;", "g", "([Lkotlin/Pair;)Landroidx/compose/ui/modifier/i;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,237:1\n1#2:238\n11228#3:239\n11563#3,3:240\n37#4:243\n36#4,3:244\n37#4:255\n36#4,3:256\n37#4:259\n36#4,3:260\n151#5,2:247\n35#5,5:249\n153#5:254\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n*L\n200#1:239\n200#1:240,3\n200#1:243\n200#1:244,3\n223#1:255\n223#1:256,3\n235#1:259\n235#1:260,3\n223#1:247,2\n223#1:249,5\n223#1:254\n*E\n"})
public final class k {
    @qd.l
    public static final i a() {
        return b.f34458b;
    }

    @qd.l
    public static final <T> i b(@qd.l c<T> cVar) {
        return new q(cVar);
    }

    @qd.l
    public static final i c(@qd.l c<?> cVar, @qd.l c<?> cVar2, @qd.l c<?>... cVarArr) {
        Pair pair = new Pair(cVar, null);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.a(new Pair(cVar2, null));
        ArrayList arrayList = new ArrayList(cVarArr.length);
        for (c<?> cVar3 : cVarArr) {
            arrayList.add(new Pair(cVar3, null));
        }
        spreadBuilder.b(arrayList.toArray(new Pair[0]));
        return new o(pair, (Pair[]) spreadBuilder.d(new Pair[spreadBuilder.c()]));
    }

    @qd.l
    public static final <T> i d(@qd.l Pair<? extends c<T>, ? extends T> pair) {
        q qVar = new q(pair.e());
        qVar.c(pair.e(), pair.f());
        return qVar;
    }

    @qd.l
    public static final i e(@qd.l Pair<? extends c<?>, ? extends Object> pair, @qd.l Pair<? extends c<?>, ? extends Object> pair2, @qd.l Pair<? extends c<?>, ? extends Object>... pairArr) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.a(pair2);
        spreadBuilder.b(pairArr);
        return new o(pair, (Pair[]) spreadBuilder.d(new Pair[spreadBuilder.c()]));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use a different overloaded version of this function")
    public static final i f(c... cVarArr) {
        int length = cVarArr.length;
        if (length == 0) {
            return b.f34458b;
        }
        if (length == 1) {
            return new q((c) ArraysKt.jc(cVarArr));
        }
        Pair pair = new Pair(ArraysKt.jc(cVarArr), null);
        List listD9 = ArraysKt.D9(cVarArr, 1);
        ArrayList arrayList = new ArrayList(listD9.size());
        int size = listD9.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new Pair((c) listD9.get(i10), null));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return new o(pair, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use a different overloaded version of this function")
    public static final /* synthetic */ i g(Pair... pairArr) {
        int length = pairArr.length;
        if (length == 0) {
            return b.f34458b;
        }
        if (length == 1) {
            return new o((Pair) ArraysKt.jc(pairArr), new Pair[0]);
        }
        Pair pair = (Pair) ArraysKt.jc(pairArr);
        Pair[] pairArr2 = (Pair[]) ArraysKt.D9(pairArr, 1).toArray(new Pair[0]);
        return new o(pair, (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
    }
}