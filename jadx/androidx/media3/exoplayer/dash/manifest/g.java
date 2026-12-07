package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Period.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final String f51529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a> f51531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<f> f51532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final e f51533e;

    public g(@q0 String str, long j10, List<a> list) {
        this(str, j10, list, Collections.EMPTY_LIST, null);
    }

    public int a(int i10) {
        int size = this.f51531c.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f51531c.get(i11).f51480b == i10) {
                return i11;
            }
        }
        return -1;
    }

    public g(@q0 String str, long j10, List<a> list, List<f> list2) {
        this(str, j10, list, list2, null);
    }

    public g(@q0 String str, long j10, List<a> list, List<f> list2, @q0 e eVar) {
        this.f51529a = str;
        this.f51530b = j10;
        this.f51531c = Collections.unmodifiableList(list);
        this.f51532d = Collections.unmodifiableList(list2);
        this.f51533e = eVar;
    }
}