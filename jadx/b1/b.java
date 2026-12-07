package b1;

import android.text.Spannable;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.c0;
import androidx.emoji2.text.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import y0.j;

/* JADX INFO: compiled from: PlaceholderExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroid/text/Spannable;", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "", "f", "(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/e;)V", "placeholder", "", "start", "end", "e", "(Landroid/text/Spannable;Landroidx/compose/ui/text/w0;IILandroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/unit/a0;", "a", "(J)I", "b", "(J)V", "spanUnit", "Landroidx/compose/ui/text/x0;", "c", "(I)I", "d", "(I)V", "spanVerticalAlign", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceholderExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n35#2,5:94\n13472#3,2:99\n*S KotlinDebug\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n*L\n35#1:94,5\n48#1:99,2\n*E\n"})
public final class b {
    private static final int a(long j10) {
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
            return 0;
        }
        aVar.getClass();
        return c0.g(jM, c0.f37210e) ? 1 : 2;
    }

    private static /* synthetic */ void b(long j10) {
    }

    private static final int c(int i10) {
        x0.a aVar = x0.f37143b;
        aVar.getClass();
        if (i10 == x0.f37144c) {
            return 0;
        }
        aVar.getClass();
        if (i10 == x0.f37145d) {
            return 1;
        }
        aVar.getClass();
        if (i10 == x0.f37146e) {
            return 2;
        }
        aVar.getClass();
        if (i10 == x0.f37147f) {
            return 3;
        }
        aVar.getClass();
        if (i10 == x0.f37148g) {
            return 4;
        }
        aVar.getClass();
        if (i10 == x0.f37149h) {
            return 5;
        }
        aVar.getClass();
        if (i10 == x0.f37150i) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    private static /* synthetic */ void d(int i10) {
    }

    private static final void e(Spannable spannable, w0 w0Var, int i10, int i11, androidx.compose.ui.unit.e eVar) {
        for (Object obj : spannable.getSpans(i10, i11, l.class)) {
            spannable.removeSpan((l) obj);
        }
        spannable.setSpan(new j(a0.n(w0Var.e()), a(w0Var.e()), a0.n(w0Var.c()), a(w0Var.c()), eVar, c(w0Var.d())), i10, i11, 33);
    }

    public static final void f(@qd.l Spannable spannable, @qd.l List<f.e<w0>> list, @qd.l androidx.compose.ui.unit.e eVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e<w0> eVar2 = list.get(i10);
            e(spannable, (w0) eVar2.a(), eVar2.b(), eVar2.c(), eVar);
        }
    }
}