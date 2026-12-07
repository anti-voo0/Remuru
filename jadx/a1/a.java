package a1;

import androidx.compose.runtime.internal.y0;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import qd.l;

/* JADX INFO: compiled from: AndroidLocaleDelegate.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"La1/a;", "La1/g;", "<init>", "()V", "La1/e;", "a", "()La1/e;", "current", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f31a = 0;

    @Override // a1.g
    @l
    public e a() {
        return new e((List<d>) CollectionsKt.l(new d(Locale.getDefault())));
    }
}