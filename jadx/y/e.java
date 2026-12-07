package y;

import a0.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.k2;
import androidx.compose.ui.text.t4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: ProcessText.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lz/a;", "Landroid/content/Context;", "context", "", "editable", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "", "b", "(Lz/a;Landroid/content/Context;ZLjava/lang/CharSequence;J)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessText.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessText.android.kt\nandroidx/compose/foundation/text/contextmenu/ProcessText_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,128:1\n71#2,5:129\n*S KotlinDebug\n*F\n+ 1 ProcessText.android.kt\nandroidx/compose/foundation/text/contextmenu/ProcessText_androidKt\n*L\n58#1:129,5\n*E\n"})
public final class e {
    public static final void b(@l z.a aVar, @l Context context, final boolean z10, @l final CharSequence charSequence, final long j10) {
        if (!k2.f9691c || t4.h(j10) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List listM = c.f119738a.m(context2);
        if (listM.isEmpty()) {
            return;
        }
        aVar.d();
        int size = listM.size();
        int i10 = 0;
        while (i10 < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) listM.get(i10);
            z.c.b(aVar, new a0.a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new Function1() { // from class: y.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e.c(context2, resolveInfo, z10, charSequence, j10, (h) obj);
                }
            }, 4, null);
            i10++;
            context2 = context;
        }
        aVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Context context, ResolveInfo resolveInfo, boolean z10, CharSequence charSequence, long j10, h hVar) {
        c.f119738a.e().v(context, resolveInfo, Boolean.valueOf(z10), charSequence, t4.b(j10));
        hVar.close();
        return Unit.f107790a;
    }
}