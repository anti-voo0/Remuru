package androidx.paging;

import androidx.paging.w3;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagingState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B=\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J:\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00020\u00072!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000f0\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b#\u0010\"J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&JY\u0010,\u001a\u00028\u0002\"\u0004\b\u0002\u0010'2\u0006\u0010\b\u001a\u00020\u000726\u0010+\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u00020(H\u0080\bø\u0001\u0000¢\u0006\u0004\b,\u0010-R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00108\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00069"}, d2 = {"Landroidx/paging/y3;", "", "Key", "Value", "", "Landroidx/paging/w3$b$c;", "pages", "", "anchorPosition", "Landroidx/paging/c3;", "config", "leadingPlaceholderCount", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Landroidx/paging/c3;I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "(I)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "predicate", "c", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "e", "(I)Landroidx/paging/w3$b$c;", "j", "()Z", "f", "()Ljava/lang/Object;", "k", "", "toString", "()Ljava/lang/String;", "T", "Lkotlin/Function2;", "pageIndex", "index", "block", "b", "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "a", "Ljava/util/List;", "i", "()Ljava/util/List;", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "Landroidx/paging/c3;", "h", "()Landroidx/paging/c3;", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n257#1,8:271\n257#1,8:290\n257#1,8:315\n1740#2,3:268\n230#2,2:279\n461#2,6:281\n1740#2,3:287\n360#2,7:298\n388#2,7:305\n1740#2,3:312\n1740#2,3:323\n295#2,2:326\n543#2,6:328\n*S KotlinDebug\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n*L\n73#1:271,8\n118#1:290,8\n218#1:315,8\n71#1:268,3\n74#1:279,2\n75#1:281,6\n116#1:287,3\n119#1:298,7\n120#1:305,7\n216#1:312,3\n230#1:323,3\n237#1:326,2\n245#1:328,6\n*E\n"})
public final class y3<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<w3.b.c<Key, Value>> f60853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Integer f60854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c3 f60855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f60856d;

    public y3(@qd.l List<w3.b.c<Key, Value>> pages, @qd.m Integer num, @qd.l c3 config, @androidx.annotation.g0(from = 0) int i10) {
        Intrinsics.p(pages, "pages");
        Intrinsics.p(config, "config");
        this.f60853a = pages;
        this.f60854b = num;
        this.f60855c = config;
        this.f60856d = i10;
    }

    public final <T> T b(int i10, @qd.l Function2<? super Integer, ? super Integer, ? extends T> block) {
        Intrinsics.p(block, "block");
        int size = i10 - this.f60856d;
        int i11 = 0;
        while (i11 < CollectionsKt.L(this.f60853a) && size > CollectionsKt.L(this.f60853a.get(i11).o())) {
            size -= this.f60853a.get(i11).o().size();
            i11++;
        }
        return block.invoke(Integer.valueOf(i11), Integer.valueOf(size));
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [Value, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [Value, java.lang.Object] */
    @qd.m
    public final Value c(int i10, @qd.l Function1<? super Value, Boolean> predicate) {
        int i11;
        int iNextIndex;
        w3.b.c<Key, Value> cVar;
        w3.b.c<Key, Value> cVar2;
        int i12;
        boolean z10;
        boolean z11;
        Intrinsics.p(predicate, "predicate");
        List<w3.b.c<Key, Value>> list = this.f60853a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((w3.b.c) it.next()).o().isEmpty()) {
                    int iL = i10 - this.f60856d;
                    int i13 = 0;
                    while (i13 < CollectionsKt.L(this.f60853a) && iL > CollectionsKt.L(this.f60853a.get(i13).o())) {
                        iL -= this.f60853a.get(i13).o().size();
                        i13++;
                    }
                    Iterator<w3.b.c<Key, Value>> it2 = this.f60853a.iterator();
                    int i14 = 0;
                    while (true) {
                        i11 = -1;
                        if (!it2.hasNext()) {
                            i14 = -1;
                            break;
                        }
                        if (!it2.next().o().isEmpty()) {
                            break;
                        }
                        i14++;
                    }
                    List<w3.b.c<Key, Value>> list2 = this.f60853a;
                    ListIterator<w3.b.c<Key, Value>> listIterator = list2.listIterator(list2.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            iNextIndex = -1;
                            break;
                        }
                        if (!listIterator.previous().o().isEmpty()) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (iL < 0) {
                        z11 = false;
                        cVar = null;
                        i12 = i14;
                        z10 = true;
                        i13 = -1;
                        cVar2 = this.f60853a.get(i14);
                        i11 = 0;
                        iL = -1;
                    } else if (i13 != CollectionsKt.L(this.f60853a) || iL <= CollectionsKt.L(((w3.b.c) CollectionsKt.u3(this.f60853a)).o())) {
                        cVar = this.f60853a.get(i13);
                        cVar2 = this.f60853a.get(i13);
                        i11 = iL;
                        i12 = i13;
                        z10 = false;
                        z11 = false;
                    } else {
                        w3.b.c<Key, Value> cVar3 = this.f60853a.get(iNextIndex);
                        int i15 = iNextIndex;
                        cVar = cVar3;
                        iL = CollectionsKt.L(cVar3.o());
                        i13 = i15;
                        z10 = false;
                        cVar2 = null;
                        z11 = true;
                        i12 = -1;
                    }
                    while (true) {
                        if (z10 && z11) {
                            return null;
                        }
                        if (!z10) {
                            while (iL < 0) {
                                i13--;
                                if (i13 < 0) {
                                    break;
                                }
                                cVar = this.f60853a.get(i13);
                                iL = CollectionsKt.L(cVar.o());
                            }
                            if (i13 < 0) {
                                z10 = true;
                            } else {
                                Intrinsics.m(cVar);
                                Value value = cVar.o().get(iL);
                                if (predicate.invoke(value).booleanValue()) {
                                    return value;
                                }
                                iL--;
                            }
                        }
                        if (!z11) {
                            while (true) {
                                Intrinsics.m(cVar2);
                                if (i11 <= CollectionsKt.L(cVar2.o()) || (i12 = i12 + 1) > CollectionsKt.L(this.f60853a)) {
                                    break;
                                }
                                cVar2 = this.f60853a.get(i12);
                                i11 = cVar2.o().isEmpty() ? Integer.MAX_VALUE : 0;
                            }
                            if (i12 > CollectionsKt.L(this.f60853a)) {
                                z11 = true;
                            } else {
                                Value value2 = cVar2.o().get(i11);
                                if (predicate.invoke(value2).booleanValue()) {
                                    return value2;
                                }
                                i11++;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @qd.m
    public final Value d(int i10) {
        List<w3.b.c<Key, Value>> list = this.f60853a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((w3.b.c) it.next()).o().isEmpty()) {
                int size = i10 - this.f60856d;
                int i11 = 0;
                while (i11 < CollectionsKt.L(this.f60853a) && size > CollectionsKt.L(this.f60853a.get(i11).o())) {
                    size -= this.f60853a.get(i11).o().size();
                    i11++;
                }
                Iterator<T> it2 = this.f60853a.iterator();
                while (it2.hasNext()) {
                    w3.b.c cVar = (w3.b.c) it2.next();
                    if (!cVar.o().isEmpty()) {
                        List<w3.b.c<Key, Value>> list2 = this.f60853a;
                        ListIterator<w3.b.c<Key, Value>> listIterator = list2.listIterator(list2.size());
                        while (listIterator.hasPrevious()) {
                            w3.b.c<Key, Value> cVarPrevious = listIterator.previous();
                            if (!cVarPrevious.o().isEmpty()) {
                                return size < 0 ? (Value) CollectionsKt.G2(cVar.o()) : (i11 != CollectionsKt.L(this.f60853a) || size <= CollectionsKt.L(((w3.b.c) CollectionsKt.u3(this.f60853a)).o())) ? this.f60853a.get(i11).o().get(size) : (Value) CollectionsKt.u3(cVarPrevious.o());
                            }
                        }
                        throw new NoSuchElementException("List contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        return null;
    }

    @qd.m
    public final w3.b.c<Key, Value> e(int i10) {
        List<w3.b.c<Key, Value>> list = this.f60853a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((w3.b.c) it.next()).o().isEmpty()) {
                int size = i10 - this.f60856d;
                int i11 = 0;
                while (i11 < CollectionsKt.L(this.f60853a) && size > CollectionsKt.L(this.f60853a.get(i11).o())) {
                    size -= this.f60853a.get(i11).o().size();
                    i11++;
                }
                return size < 0 ? (w3.b.c) CollectionsKt.G2(this.f60853a) : this.f60853a.get(i11);
            }
        }
        return null;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return Intrinsics.g(this.f60853a, y3Var.f60853a) && Intrinsics.g(this.f60854b, y3Var.f60854b) && Intrinsics.g(this.f60855c, y3Var.f60855c) && this.f60856d == y3Var.f60856d;
    }

    @qd.m
    public final Value f() {
        Object next;
        List<Value> listO;
        Iterator<T> it = this.f60853a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((w3.b.c) next).o().isEmpty()) {
                break;
            }
        }
        w3.b.c cVar = (w3.b.c) next;
        if (cVar == null || (listO = cVar.o()) == null) {
            return null;
        }
        return (Value) CollectionsKt.L2(listO);
    }

    @qd.m
    public final Integer g() {
        return this.f60854b;
    }

    @qd.l
    public final c3 h() {
        return this.f60855c;
    }

    public int hashCode() {
        int iHashCode = this.f60853a.hashCode();
        Integer num = this.f60854b;
        return Integer.hashCode(this.f60856d) + this.f60855c.hashCode() + iHashCode + (num != null ? num.hashCode() : 0);
    }

    @qd.l
    public final List<w3.b.c<Key, Value>> i() {
        return this.f60853a;
    }

    public final boolean j() {
        List<w3.b.c<Key, Value>> list = this.f60853a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((w3.b.c) it.next()).o().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @qd.m
    public final Value k() {
        w3.b.c<Key, Value> cVarPrevious;
        List<Value> listO;
        List<w3.b.c<Key, Value>> list = this.f60853a;
        ListIterator<w3.b.c<Key, Value>> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                cVarPrevious = null;
                break;
            }
            cVarPrevious = listIterator.previous();
            if (!cVarPrevious.o().isEmpty()) {
                break;
            }
        }
        w3.b.c<Key, Value> cVar = cVarPrevious;
        if (cVar == null || (listO = cVar.o()) == null) {
            return null;
        }
        return (Value) CollectionsKt.A3(listO);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PagingState(pages=");
        sb2.append(this.f60853a);
        sb2.append(", anchorPosition=");
        sb2.append(this.f60854b);
        sb2.append(", config=");
        sb2.append(this.f60855c);
        sb2.append(", leadingPlaceholderCount=");
        return androidx.collection.j0.a(sb2, this.f60856d, ')');
    }
}