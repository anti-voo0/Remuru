package p9;

import androidx.compose.runtime.internal.y0;
import com.sand.common.Jsonable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: MsgCenterEventWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0016\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lp9/o;", "Lcom/sand/common/Jsonable;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "type", "Ljava/lang/String;", "event", "", "data", "Ljava/lang/Object;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class o extends Jsonable {
    public static final int $stable = 8;

    @qd.l
    @JvmField
    public String type = "";

    @qd.l
    @JvmField
    public String event = "abstract";

    @qd.l
    @JvmField
    public Object data = "abstract data";

    @qd.l
    public String toString() {
        return toJson();
    }
}