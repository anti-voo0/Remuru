package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f44788b = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f44789a;

    public UninitializedMessageException(i2 i2Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f44789a = null;
    }

    private static String b(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException(getMessage());
    }

    public List<String> c() {
        return Collections.unmodifiableList(this.f44789a);
    }

    public UninitializedMessageException(List<String> list) {
        super(b(list));
        this.f44789a = list;
    }
}