package n9;

import androidx.compose.runtime.internal.y0;
import com.sand.common.Jsonable;
import java.util.List;
import kotlin.Metadata;
import qd.m;

/* JADX INFO: compiled from: BatchRemoteConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ln9/a;", "Lcom/sand/common/Jsonable;", "<init>", "()V", "", "", "data", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "", "extra", "Ljava/lang/String;", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a extends Jsonable {
    public static final int $stable = 8;

    @m
    private List<? extends Object> data;

    @m
    private String extra;

    @m
    public final List<Object> getData() {
        return this.data;
    }

    @m
    public final String getExtra() {
        return this.extra;
    }

    public final void setData(@m List<? extends Object> list) {
        this.data = list;
    }

    public final void setExtra(@m String str) {
        this.extra = str;
    }
}