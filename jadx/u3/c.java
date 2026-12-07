package u3;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import qd.l;

/* JADX INFO: compiled from: SQLiteConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lu3/c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "h0", "()Z", "", "sql", "Lu3/f;", "F2", "(Ljava/lang/String;)Lu3/f;", "", "close", "()V", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends AutoCloseable {
    @l
    f F2(@l String str);

    @Override // java.lang.AutoCloseable
    void close();

    default boolean h0() {
        throw new NotImplementedError(this + " does not implement inTransaction().");
    }
}