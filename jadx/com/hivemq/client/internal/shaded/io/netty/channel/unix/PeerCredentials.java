package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import androidx.fragment.app.a;
import com.hivemq.client.internal.shaded.io.netty.util.internal.EmptyArrays;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerCredentials {
    private final int[] gids;
    private final int pid;
    private final int uid;

    PeerCredentials(int i10, int i11, int... iArr) {
        this.pid = i10;
        this.uid = i11;
        this.gids = iArr == null ? EmptyArrays.EMPTY_INTS : iArr;
    }

    public int[] gids() {
        return (int[]) this.gids.clone();
    }

    public int pid() {
        return this.pid;
    }

    public String toString() {
        StringBuilder sbA = a.a(128, "UserCredentials[pid=");
        sbA.append(this.pid);
        sbA.append("; uid=");
        sbA.append(this.uid);
        sbA.append("; gids=[");
        int[] iArr = this.gids;
        if (iArr.length > 0) {
            sbA.append(iArr[0]);
            for (int i10 = 1; i10 < this.gids.length; i10++) {
                sbA.append(", ");
                sbA.append(this.gids[i10]);
            }
        }
        sbA.append(']');
        return sbA.toString();
    }

    public int uid() {
        return this.uid;
    }
}