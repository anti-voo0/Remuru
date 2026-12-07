package androidx.paging.compose;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LazyFoundationExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001ah\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022*\b\u0002\u0010\b\u001a$\u0012\u0018\u0012\u00168\u0000¢\u0006\u0002\b\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\f\u001al\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022,\b\u0002\u0010\r\u001a&\u0012\u0018\u0012\u00168\u0000¢\u0006\u0002\b\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"", "T", "Landroidx/paging/compose/d;", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", "item", "key", "", "index", "f", "(Landroidx/paging/compose/d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "contentType", "c", "paging-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    @l
    public static final <T> Function1<Integer, Object> c(@l d<T> dVar, @m Function1<T, ? extends Object> function1) {
        return new a(function1, dVar);
    }

    public static Function1 d(d dVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return new a(function1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Function1 function1, d dVar, int i10) {
        if (function1 == null) {
            return null;
        }
        Object objJ = dVar.j(i10);
        return objJ == null ? f.f59864a : function1.invoke(objJ);
    }

    @l
    public static final <T> Function1<Integer, Object> f(@l d<T> dVar, @m Function1<T, ? extends Object> function1) {
        return new b(function1, dVar);
    }

    public static Function1 g(d dVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return new b(function1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(Function1 function1, d dVar, int i10) {
        if (function1 == null) {
            return new PagingPlaceholderKey(i10);
        }
        Object objJ = dVar.j(i10);
        return objJ == null ? new PagingPlaceholderKey(i10) : function1.invoke(objJ);
    }
}