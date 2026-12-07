package androidx.media3.container;

import androidx.annotation.c1;
import androidx.annotation.q0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import com.google.common.base.j0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: ReorderingBufferQueue.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f49750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<s0> f49751b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<a> f49752c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityQueue<a> f49753d = new PriorityQueue<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f49754e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private a f49755f;

    /* JADX INFO: compiled from: ReorderingBufferQueue.java */
    private static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f49757b = -9223372036854775807L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<s0> f49756a = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f49757b, aVar.f49757b);
        }

        public void b(long j10, s0 s0Var) {
            j0.d(j10 != -9223372036854775807L);
            j0.g0(this.f49756a.isEmpty());
            this.f49757b = j10;
            this.f49756a.add(s0Var);
        }
    }

    /* JADX INFO: compiled from: ReorderingBufferQueue.java */
    public interface b {
        void a(long j10, s0 s0Var);
    }

    public m(b bVar) {
        this.f49750a = bVar;
    }

    private s0 c(s0 s0Var) {
        s0 s0Var2 = this.f49751b.isEmpty() ? new s0() : this.f49751b.pop();
        s0Var2.f0(s0Var.a());
        System.arraycopy(s0Var.f(), s0Var.g(), s0Var2.f(), 0, s0Var2.a());
        return s0Var2;
    }

    private void e(int i10) {
        while (this.f49753d.size() > i10) {
            a aVarPoll = this.f49753d.poll();
            r1.o(aVarPoll);
            for (int i11 = 0; i11 < aVarPoll.f49756a.size(); i11++) {
                this.f49750a.a(aVarPoll.f49757b, aVarPoll.f49756a.get(i11));
                this.f49751b.push(aVarPoll.f49756a.get(i11));
            }
            aVarPoll.f49756a.clear();
            a aVar = this.f49755f;
            if (aVar != null && aVar.f49757b == aVarPoll.f49757b) {
                this.f49755f = null;
            }
            this.f49752c.push(aVarPoll);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r5 < r0.f49757b) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(long j10, s0 s0Var) {
        int i10;
        if (j10 != -9223372036854775807L && (i10 = this.f49754e) != 0) {
            if (i10 != -1 && this.f49753d.size() >= this.f49754e) {
                a aVarPeek = this.f49753d.peek();
                r1.o(aVarPeek);
            }
            s0 s0VarC = c(s0Var);
            a aVar = this.f49755f;
            if (aVar != null && j10 == aVar.f49757b) {
                aVar.f49756a.add(s0VarC);
                return;
            }
            a aVar2 = this.f49752c.isEmpty() ? new a() : this.f49752c.pop();
            aVar2.b(j10, s0VarC);
            this.f49753d.add(aVar2);
            this.f49755f = aVar2;
            int i11 = this.f49754e;
            if (i11 != -1) {
                e(i11);
                return;
            }
            return;
        }
        this.f49750a.a(j10, s0Var);
    }

    public void b() {
        this.f49753d.clear();
    }

    public void d() {
        e(0);
    }

    public int f() {
        return this.f49754e;
    }

    public void g(int i10) {
        j0.g0(i10 >= 0);
        this.f49754e = i10;
        e(i10);
    }
}