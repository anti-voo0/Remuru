package androidx.room;

import androidx.room.s0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InvalidationTracker.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/room/z0;", "", "Landroidx/room/s0$c;", "observer", "", "tableIds", "", "", "tableNames", "<init>", "(Landroidx/room/s0$c;[I[Ljava/lang/String;)V", "", "", "invalidatedTablesIds", "", "c", "(Ljava/util/Set;)V", "invalidatedTablesNames", "d", "a", "Landroidx/room/s0$c;", "()Landroidx/room/s0$c;", "b", "[I", "()[I", "[Ljava/lang/String;", "Ljava/util/Set;", "singleTableSet", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidationTracker.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/ObserverWrapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,592:1\n13567#2,3:593\n1761#3,3:596\n1869#3,2:599\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/ObserverWrapper\n*L\n532#1:593,3\n550#1:596,3\n558#1:599,2\n*E\n"})
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s0.c f63031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f63032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String[] f63033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Set<String> f63034d;

    public z0(@qd.l s0.c observer, @qd.l int[] tableIds, @qd.l String[] tableNames) {
        Intrinsics.p(observer, "observer");
        Intrinsics.p(tableIds, "tableIds");
        Intrinsics.p(tableNames, "tableNames");
        this.f63031a = observer;
        this.f63032b = tableIds;
        this.f63033c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f63034d = !(tableNames.length == 0) ? SetsKt.f(tableNames[0]) : EmptySet.f107857a;
    }

    @qd.l
    public final s0.c a() {
        return this.f63031a;
    }

    @qd.l
    public final int[] b() {
        return this.f63032b;
    }

    public final void c(@qd.l Set<Integer> invalidatedTablesIds) {
        Set<String> setA;
        Intrinsics.p(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f63032b;
        int length = iArr.length;
        if (length != 0) {
            int i10 = 0;
            if (length != 1) {
                SetBuilder setBuilder = new SetBuilder();
                int[] iArr2 = this.f63032b;
                int length2 = iArr2.length;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = i11 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                        setBuilder.add(this.f63033c[i11]);
                    }
                    i10++;
                    i11 = i12;
                }
                setA = SetsKt.a(setBuilder);
            } else {
                setA = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f63034d : EmptySet.f107857a;
            }
        } else {
            setA = EmptySet.f107857a;
        }
        if (setA.isEmpty()) {
            return;
        }
        this.f63031a.c(setA);
    }

    public final void d(@qd.l Set<String> invalidatedTablesNames) {
        Set<String> setA;
        Intrinsics.p(invalidatedTablesNames, "invalidatedTablesNames");
        int length = this.f63033c.length;
        if (length == 0) {
            setA = EmptySet.f107857a;
        } else if (length != 1) {
            SetBuilder setBuilder = new SetBuilder();
            for (String str : invalidatedTablesNames) {
                String[] strArr = this.f63033c;
                int length2 = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length2) {
                        String str2 = strArr[i10];
                        if (StringsKt.c2(str2, str, true)) {
                            setBuilder.add(str2);
                            break;
                        }
                        i10++;
                    }
                }
            }
            setA = SetsKt.a(setBuilder);
        } else {
            Set<String> set = invalidatedTablesNames;
            if ((set instanceof Collection) && set.isEmpty()) {
                setA = EmptySet.f107857a;
            } else {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (StringsKt.c2((String) it.next(), this.f63033c[0], true)) {
                        setA = this.f63034d;
                        break;
                    }
                }
                setA = EmptySet.f107857a;
            }
        }
        if (setA.isEmpty()) {
            return;
        }
        this.f63031a.c(setA);
    }
}