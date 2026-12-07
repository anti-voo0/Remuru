package androidx.media3.extractor.text;

import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: CuesWithTiming.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6<androidx.media3.common.text.a> f56629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f56632d;

    public d(List<androidx.media3.common.text.a> list, long j10, long j11) {
        this.f56629a = k6.z(list);
        this.f56630b = j10;
        this.f56631c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f56632d = j12;
    }
}