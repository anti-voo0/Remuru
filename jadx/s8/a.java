package s8;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: IGAEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Ls8/a;", "", "", "eventCode", "", "label", "", "forceUpdate", "", "a", "(ILjava/lang/String;Z)V", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IGAEvent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class C1312a {
    }

    static /* synthetic */ void b(a aVar, int i10, String str, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEvent");
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        aVar.a(i10, str, z10);
    }

    void a(int i10, @l String str, boolean z10);
}