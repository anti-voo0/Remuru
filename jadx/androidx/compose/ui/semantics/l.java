package androidx.compose.ui.semantics;

import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsSort.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/semantics/l;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/z;", "Lkotlin/Comparator;", "<init>", "()V", "a", "b", "", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;)I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l implements Comparator<z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l f35981a = new l();

    private l() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@qd.l z zVar, @qd.l z zVar2) {
        o0.j jVarN = zVar.n();
        o0.j jVarN2 = zVar2.n();
        int iCompare = Float.compare(jVarN.t(), jVarN2.t());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(jVarN.B(), jVarN2.B());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(jVarN.j(), jVarN2.j());
        return iCompare3 != 0 ? iCompare3 : Float.compare(jVarN.x(), jVarN2.x());
    }
}