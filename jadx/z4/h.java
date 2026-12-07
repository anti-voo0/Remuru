package z4;

import com.annimon.stream.function.q;
import java.util.Calendar;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements q {
    @Override // com.annimon.stream.function.q
    public final Object apply(Object obj) {
        return Long.valueOf(((Calendar) obj).getTimeInMillis());
    }
}