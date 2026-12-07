package org.webrtc;

import androidx.compose.material3.ob;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class RTCStats {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f118021id;
    private final Map<String, Object> members;
    private final long timestampUs;
    private final String type;

    public RTCStats(long j10, String str, String str2, Map<String, Object> map) {
        this.timestampUs = j10;
        this.type = str;
        this.f118021id = str2;
        this.members = map;
    }

    private static void appendValue(StringBuilder sb2, Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof String)) {
                sb2.append(obj);
                return;
            }
            sb2.append('\"');
            sb2.append(obj);
            sb2.append('\"');
            return;
        }
        Object[] objArr = (Object[]) obj;
        sb2.append('[');
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (i10 != 0) {
                sb2.append(", ");
            }
            appendValue(sb2, objArr[i10]);
        }
        sb2.append(']');
    }

    @CalledByNative
    static RTCStats create(long j10, String str, String str2, Map map) {
        return new RTCStats(j10, str, str2, map);
    }

    public String getId() {
        return this.f118021id;
    }

    public Map<String, Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sbA = ob.a("{ timestampUs: ");
        sbA.append(this.timestampUs);
        sbA.append(", type: ");
        sbA.append(this.type);
        sbA.append(", id: ");
        sbA.append(this.f118021id);
        for (Map.Entry<String, Object> entry : this.members.entrySet()) {
            sbA.append(", ");
            sbA.append(entry.getKey());
            sbA.append(": ");
            appendValue(sbA, entry.getValue());
        }
        sbA.append(" }");
        return sbA.toString();
    }
}