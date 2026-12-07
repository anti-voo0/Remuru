package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.offline.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: DashManifest.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class c implements w<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f51497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f51498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f51499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    public final o f51500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    public final l f51501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    public final Uri f51502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    public final h f51503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<g> f51504m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, @q0 h hVar, @q0 o oVar, @q0 l lVar, @q0 Uri uri, List<g> list) {
        this.f51492a = j10;
        this.f51493b = j11;
        this.f51494c = j12;
        this.f51495d = z10;
        this.f51496e = j13;
        this.f51497f = j14;
        this.f51498g = j15;
        this.f51499h = j16;
        this.f51503l = hVar;
        this.f51500i = oVar;
        this.f51502k = uri;
        this.f51501j = lVar;
        this.f51504m = list == null ? Collections.EMPTY_LIST : list;
    }

    private static ArrayList<a> c(List<a> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i10 = streamKeyPoll.f47564a;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i11 = streamKeyPoll.f47565b;
            a aVar = list.get(i11);
            List<j> list2 = aVar.f51481c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.f47566c));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.f47564a != i10) {
                    break;
                }
            } while (streamKeyPoll.f47565b == i11);
            arrayList.add(new a(aVar.f51479a, aVar.f51480b, arrayList2, aVar.f51482d, aVar.f51483e, aVar.f51484f));
        } while (streamKeyPoll.f47564a == i10);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.offline.w
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= this.f51504m.size()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f47564a != i10) {
                long jF = f(i10);
                if (jF != -9223372036854775807L) {
                    j10 += jF;
                }
            } else {
                g gVarD = d(i10);
                arrayList.add(new g(gVarD.f51529a, gVarD.f51530b - j10, c(gVarD.f51531c, linkedList), gVarD.f51532d, null));
            }
            i10++;
        }
        long j11 = this.f51493b;
        return new c(this.f51492a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f51494c, this.f51495d, this.f51496e, this.f51497f, this.f51498g, this.f51499h, this.f51503l, this.f51500i, this.f51501j, this.f51502k, arrayList);
    }

    public final g d(int i10) {
        return this.f51504m.get(i10);
    }

    public final int e() {
        return this.f51504m.size();
    }

    public final long f(int i10) {
        long j10;
        long j11;
        if (i10 == this.f51504m.size() - 1) {
            j10 = this.f51493b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = this.f51504m.get(i10).f51530b;
        } else {
            j10 = this.f51504m.get(i10 + 1).f51530b;
            j11 = this.f51504m.get(i10).f51530b;
        }
        return j10 - j11;
    }

    public final long g(int i10) {
        return r1.N1(f(i10));
    }
}