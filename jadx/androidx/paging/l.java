package androidx.paging;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\u0006\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "T", "Landroidx/paging/a4;", "", "index", "d", "(Landroidx/paging/a4;I)Ljava/lang/Object;", "e", "Landroidx/paging/c1;", "f", "(Landroidx/paging/a4;)Landroidx/paging/c1;", "paging-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {
    public static final Object b(a4 a4Var, int i10) {
        return d(a4Var, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T d(a4<T> a4Var, @androidx.annotation.g0(from = 0) int i10) {
        if (i10 < 0 || i10 >= a4Var.m()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index: ", i10, ", Size: ");
            sbA.append(a4Var.m());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        int iC = i10 - a4Var.c();
        if (iC < 0 || iC >= a4Var.b()) {
            return null;
        }
        return (T) a4Var.getItem(iC);
    }

    private static final <T> T e(a4<T> a4Var, @androidx.annotation.g0(from = 0) int i10) {
        return (T) d(a4Var, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> c1<T> f(a4<T> a4Var) {
        int iB = a4Var.b() - 1;
        ArrayList arrayList = new ArrayList();
        if (iB >= 0) {
            int i10 = 0;
            while (true) {
                arrayList.add(a4Var.getItem(i10));
                if (i10 == iB) {
                    break;
                }
                i10++;
            }
        }
        return new c1<>(a4Var.c(), a4Var.e(), arrayList);
    }
}