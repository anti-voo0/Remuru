package androidx.compose.runtime.collection;

import androidx.camera.camera2.internal.y4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: MutableVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\b\u001a\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\b\u001a(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0006\b\u0000\u0010\u0011\u0018\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015\u001aG\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0006\b\u0000\u0010\u0011\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0014\b\b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0016H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0006\b\u0000\u0010\u0011\u0018\u0001H\u0086\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a2\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0006\b\u0000\u0010\u0011\u0018\u00012\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001c\"\u00028\u0000H\u0086\b¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"", "", "index", "", "d", "(Ljava/util/List;I)V", "size", "h", "(II)V", "fromIndex", "toIndex", "e", "(Ljava/util/List;II)V", "j", "i", "(I)V", "k", "T", "capacity", "Landroidx/compose/runtime/collection/d;", "a", "(I)Landroidx/compose/runtime/collection/d;", "Lkotlin/Function1;", "init", "b", "(ILkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/collection/d;", "f", "()Landroidx/compose/runtime/collection/d;", "", "elements", "g", "([Ljava/lang/Object;)Landroidx/compose/runtime/collection/d;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1116:1\n1085#1,2:1117\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1107#1:1117,2\n*E\n"})
public final class f {
    public static final <T> d<T> a(int i10) {
        Intrinsics.P();
        throw null;
    }

    public static final <T> d<T> b(int i10, Function1<? super Integer, ? extends T> function1) {
        Intrinsics.P();
        throw null;
    }

    public static d c(int i10, int i11, Object obj) {
        Intrinsics.P();
        throw null;
    }

    public static final void d(@l List<?> list, int i10) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            h(i10, size);
        }
    }

    public static final void e(@l List<?> list, int i10, int i11) {
        if (i10 > i11) {
            k(i10, i11);
        }
        if (i10 < 0) {
            i(i10);
        }
        if (i11 > list.size()) {
            j(i11, list.size());
        }
    }

    public static final <T> d<T> f() {
        Intrinsics.P();
        throw null;
    }

    public static final /* synthetic */ <T> d<T> g(T... tArr) {
        return new d<>(tArr, tArr.length);
    }

    private static final void h(int i10, int i11) {
        throw new IndexOutOfBoundsException(e.a("Index ", i10, " is out of bounds. The list has ", i11, " elements."));
    }

    private static final void i(int i10) {
        throw new IndexOutOfBoundsException(y4.a("fromIndex (", i10, ") is less than 0."));
    }

    private static final void j(int i10, int i11) {
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + i11 + ')');
    }

    private static final void k(int i10, int i11) {
        throw new IllegalArgumentException(e.a("Indices are out of order. fromIndex (", i10, ") is greater than toIndex (", i11, ")."));
    }
}