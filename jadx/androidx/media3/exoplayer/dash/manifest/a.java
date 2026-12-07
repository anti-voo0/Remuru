package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.h1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AdaptationSet.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f51478g = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f51480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<j> f51481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<e> f51482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<e> f51483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<e> f51484f;

    public a(long j10, int i10, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        this.f51479a = j10;
        this.f51480b = i10;
        this.f51481c = Collections.unmodifiableList(list);
        this.f51482d = Collections.unmodifiableList(list2);
        this.f51483e = Collections.unmodifiableList(list3);
        this.f51484f = Collections.unmodifiableList(list4);
    }
}