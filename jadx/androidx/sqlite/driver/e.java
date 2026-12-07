package androidx.sqlite.driver;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;

/* JADX INFO: compiled from: SupportSQLiteDriver.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8WX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/sqlite/driver/e;", "Lu3/d;", "Lv3/e;", "openHelper", "<init>", "(Lv3/e;)V", "", "fileName", "Landroidx/sqlite/driver/d;", "d", "(Ljava/lang/String;)Landroidx/sqlite/driver/d;", "a", "Lv3/e;", "", "b", "()Z", "c", "()V", "hasConnectionPool", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e implements u3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final v3.e f63247a;

    public e(@l v3.e openHelper) {
        Intrinsics.p(openHelper, "openHelper");
        this.f63247a = openHelper;
    }

    public static /* synthetic */ void c() {
    }

    @Override // u3.d
    @JvmName(name = "hasConnectionPool")
    public boolean b() {
        return true;
    }

    @Override // u3.d
    @l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d a(@l String fileName) {
        Intrinsics.p(fileName, "fileName");
        String databaseName = this.f63247a.getDatabaseName();
        if (databaseName == null) {
            if (!fileName.equals(":memory:")) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("This driver is configured to open an in-memory database but a file-based named '", fileName, "' was requested.").toString());
            }
        } else if (!databaseName.equals(fileName) && !StringsKt.P5(databaseName, '/', null, 2, null).equals(StringsKt.P5(fileName, '/', null, 2, null))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + this.f63247a.getDatabaseName() + "' but '" + fileName + "' was requested.").toString());
        }
        return new d(this.f63247a.getWritableDatabase());
    }
}