package o4;

import android.content.Context;
import androidx.annotation.v;
import coil3.l0;
import coil3.m0;
import coil3.request.p;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ResourceIntMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/e;", "Lo4/c;", "", "Lcoil3/l0;", "<init>", "()V", "data", "Landroid/content/Context;", "context", "", "b", "(ILandroid/content/Context;)Z", "Lcoil3/request/p;", "options", "c", "(ILcoil3/request/p;)Lcoil3/l0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements c<Integer, l0> {
    private final boolean b(@v int i10, Context context) {
        return context.getResources().getResourceEntryName(i10) != null;
    }

    @Override // o4.c
    public /* bridge */ /* synthetic */ l0 a(Integer num, p pVar) {
        return c(num.intValue(), pVar);
    }

    @m
    public l0 c(@v int i10, @l p pVar) {
        if (!b(i10, pVar.c())) {
            return null;
        }
        return m0.k("android.resource://" + pVar.c().getPackageName() + '/' + i10, null, 1, null);
    }
}