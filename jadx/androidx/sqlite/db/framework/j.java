package androidx.sqlite.db.framework;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelperFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/sqlite/db/framework/j;", "Lv3/e$c;", "<init>", "()V", "Lv3/e$b;", "configuration", "Lv3/e;", "a", "(Lv3/e$b;)Lv3/e;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements e.c {
    @Override // v3.e.c
    @qd.l
    public v3.e a(@qd.l e.b configuration) {
        Intrinsics.p(configuration, "configuration");
        return new h(configuration.f119221a, configuration.f119222b, configuration.f119223c, configuration.f119224d, configuration.f119225e);
    }
}