package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import androidx.lifecycle.v0;
import androidx.room.j2;
import androidx.room.o2;
import androidx.room.u1;
import androidx.work.impl.model.x;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements androidx.work.impl.model.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<androidx.work.impl.model.x> f65489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.room.y<androidx.work.impl.model.x> f65490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2 f65491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o2 f65492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o2 f65493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o2 f65494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o2 f65495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o2 f65496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o2 f65497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o2 f65498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o2 f65499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final o2 f65500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o2 f65501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o2 f65502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o2 f65503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o2 f65504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final o2 f65505r;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class a extends o2 {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class b extends o2 {
        b(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class c extends o2 {
        c(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class d extends o2 {
        d(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class e extends o2 {
        e(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class f extends o2 {
        f(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class g extends o2 {
        g(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class h extends o2 {
        h(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class i implements Callable<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65514a;

        i(final j2 val$_statement) {
            this.f65514a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65514a, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        arrayList.add(cursorL.getString(0));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65514a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class j implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65516a;

        j(final j2 val$_statement) {
            this.f65516a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65516a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65516a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class k extends androidx.room.a0<androidx.work.impl.model.x> {
        k(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 v3.i iVar, @o0 androidx.work.impl.model.x xVar) {
            iVar.E1(1, xVar.f65617a);
            iVar.G(2, h0.k(xVar.f65618b));
            iVar.E1(3, xVar.f65619c);
            iVar.E1(4, xVar.f65620d);
            iVar.J(5, androidx.work.g.y(xVar.f65621e));
            iVar.J(6, androidx.work.g.f65002b.f(xVar.f65622f));
            iVar.G(7, xVar.f65623g);
            iVar.G(8, xVar.f65624h);
            iVar.G(9, xVar.f65625i);
            iVar.G(10, xVar.f65627k);
            iVar.G(11, h0.a(xVar.f65628l));
            iVar.G(12, xVar.f65629m);
            iVar.G(13, xVar.f65630n);
            iVar.G(14, xVar.f65631o);
            iVar.G(15, xVar.f65632p);
            iVar.G(16, xVar.f65633q ? 1L : 0L);
            iVar.G(17, h0.i(xVar.f65634r));
            iVar.G(18, xVar.G());
            iVar.G(19, xVar.D());
            iVar.G(20, xVar.E());
            iVar.G(21, xVar.F());
            iVar.G(22, xVar.H());
            if (xVar.I() == null) {
                iVar.M(23);
            } else {
                iVar.E1(23, xVar.I());
            }
            androidx.work.e eVar = xVar.f65626j;
            iVar.G(24, h0.h(eVar.f()));
            iVar.J(25, h0.c(eVar.e()));
            iVar.G(26, eVar.i() ? 1L : 0L);
            iVar.G(27, eVar.j() ? 1L : 0L);
            iVar.G(28, eVar.h() ? 1L : 0L);
            iVar.G(29, eVar.k() ? 1L : 0L);
            iVar.G(30, eVar.b());
            iVar.G(31, eVar.a());
            iVar.J(32, h0.j(eVar.c()));
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class l implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65519a;

        l(final j2 val$_statement) {
            this.f65519a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65519a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65519a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class m implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65521a;

        m(final j2 val$_statement) {
            this.f65521a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65521a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65521a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class n implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65523a;

        n(final j2 val$_statement) {
            this.f65523a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65523a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65523a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class o implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65525a;

        o(final j2 val$_statement) {
            this.f65525a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65525a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65525a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class p implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65527a;

        p(final j2 val$_statement) {
            this.f65527a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            c0.this.f65488a.j();
            try {
                Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65527a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorL.moveToNext()) {
                        String string = cursorL.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorL.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorL.moveToPosition(-1);
                    c0.this.W(map);
                    c0.this.V(map2);
                    ArrayList arrayList = new ArrayList(cursorL.getCount());
                    while (cursorL.moveToNext()) {
                        String string3 = cursorL.getString(0);
                        z0.c cVarG = h0.g(cursorL.getInt(1));
                        androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                        int i10 = cursorL.getInt(3);
                        int i11 = cursorL.getInt(4);
                        arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), (ArrayList) map.get(cursorL.getString(0)), (ArrayList) map2.get(cursorL.getString(0))));
                    }
                    c0.this.f65488a.n0();
                    cursorL.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorL.close();
                    throw th;
                }
            } finally {
                c0.this.f65488a.t();
            }
        }

        protected void finalize() {
            this.f65527a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class q implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65529a;

        q(final j2 val$_statement) {
            this.f65529a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65529a, false, null);
            try {
                if (cursorL.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorL.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                cursorL.close();
                return boolValueOf;
            } catch (Throwable th) {
                cursorL.close();
                throw th;
            }
        }

        protected void finalize() {
            this.f65529a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class r implements Callable<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65531a;

        r(final j2 val$_statement) {
            this.f65531a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorL = androidx.room.util.c.l(c0.this.f65488a, this.f65531a, false, null);
            try {
                if (cursorL.moveToFirst() && !cursorL.isNull(0)) {
                    lValueOf = Long.valueOf(cursorL.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorL.close();
            }
        }

        protected void finalize() {
            this.f65531a.release();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class s extends androidx.room.y<androidx.work.impl.model.x> {
        s(u1 database) {
            super(database);
        }

        @Override // androidx.room.y, androidx.room.o2
        @o0
        protected String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.y
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(@o0 v3.i iVar, @o0 androidx.work.impl.model.x xVar) {
            iVar.E1(1, xVar.f65617a);
            iVar.G(2, h0.k(xVar.f65618b));
            iVar.E1(3, xVar.f65619c);
            iVar.E1(4, xVar.f65620d);
            iVar.J(5, androidx.work.g.y(xVar.f65621e));
            iVar.J(6, androidx.work.g.f65002b.f(xVar.f65622f));
            iVar.G(7, xVar.f65623g);
            iVar.G(8, xVar.f65624h);
            iVar.G(9, xVar.f65625i);
            iVar.G(10, xVar.f65627k);
            iVar.G(11, h0.a(xVar.f65628l));
            iVar.G(12, xVar.f65629m);
            iVar.G(13, xVar.f65630n);
            iVar.G(14, xVar.f65631o);
            iVar.G(15, xVar.f65632p);
            iVar.G(16, xVar.f65633q ? 1L : 0L);
            iVar.G(17, h0.i(xVar.f65634r));
            iVar.G(18, xVar.G());
            iVar.G(19, xVar.D());
            iVar.G(20, xVar.E());
            iVar.G(21, xVar.F());
            iVar.G(22, xVar.H());
            if (xVar.I() == null) {
                iVar.M(23);
            } else {
                iVar.E1(23, xVar.I());
            }
            androidx.work.e eVar = xVar.f65626j;
            iVar.G(24, h0.h(eVar.f()));
            iVar.J(25, h0.c(eVar.e()));
            iVar.G(26, eVar.i() ? 1L : 0L);
            iVar.G(27, eVar.j() ? 1L : 0L);
            iVar.G(28, eVar.h() ? 1L : 0L);
            iVar.G(29, eVar.k() ? 1L : 0L);
            iVar.G(30, eVar.b());
            iVar.G(31, eVar.a());
            iVar.J(32, h0.j(eVar.c()));
            iVar.E1(33, xVar.f65617a);
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class t extends o2 {
        t(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class u extends o2 {
        u(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class v extends o2 {
        v(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class w extends o2 {
        w(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class x extends o2 {
        x(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class y extends o2 {
        y(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class z extends o2 {
        z(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public c0(@o0 final u1 __db) {
        this.f65488a = __db;
        this.f65489b = new k(__db);
        this.f65490c = new s(__db);
        this.f65491d = new t(__db);
        this.f65492e = new u(__db);
        this.f65493f = new v(__db);
        this.f65494g = new w(__db);
        this.f65495h = new x(__db);
        this.f65496i = new y(__db);
        this.f65497j = new z(__db);
        this.f65498k = new a(__db);
        this.f65499l = new b(__db);
        this.f65500m = new c(__db);
        this.f65501n = new d(__db);
        this.f65502o = new e(__db);
        this.f65503p = new f(__db);
        this.f65504q = new g(__db);
        this.f65505r = new h(__db);
    }

    public static /* synthetic */ Unit T(c0 c0Var, HashMap map) {
        c0Var.V(map);
        return Unit.f107790a;
    }

    public static /* synthetic */ Unit U(c0 c0Var, HashMap map) {
        c0Var.W(map);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(@o0 final HashMap<String, ArrayList<androidx.work.g>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            androidx.room.util.m.b(_map, true, new Function1() { // from class: androidx.work.impl.model.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c0.T(this.f65484a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbA = ob.a("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        androidx.room.util.v.a(sbA, size);
        sbA.append(")");
        j2 j2VarE = j2.e(sbA.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            j2VarE.E1(i10, it.next());
            i10++;
        }
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            int iD = androidx.room.util.b.d(cursorL, "work_spec_id");
            if (iD == -1) {
                return;
            }
            while (cursorL.moveToNext()) {
                ArrayList<androidx.work.g> arrayList = _map.get(cursorL.getString(iD));
                if (arrayList != null) {
                    arrayList.add(androidx.work.g.b(cursorL.getBlob(0)));
                }
            }
        } finally {
            cursorL.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(@o0 final HashMap<String, ArrayList<String>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            androidx.room.util.m.b(_map, true, new Function1() { // from class: androidx.work.impl.model.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c0.U(this.f65483a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbA = ob.a("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        androidx.room.util.v.a(sbA, size);
        sbA.append(")");
        j2 j2VarE = j2.e(sbA.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            j2VarE.E1(i10, it.next());
            i10++;
        }
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            int iD = androidx.room.util.b.d(cursorL, "work_spec_id");
            if (iD == -1) {
                return;
            }
            while (cursorL.moveToNext()) {
                ArrayList<String> arrayList = _map.get(cursorL.getString(iD));
                if (arrayList != null) {
                    arrayList.add(cursorL.getString(0));
                }
            }
        } finally {
            cursorL.close();
        }
    }

    @o0
    public static List<Class<?>> a0() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.y
    public void A(final String id2, final int overrideGeneration) {
        this.f65488a.i();
        v3.i iVarB = this.f65500m.b();
        iVarB.E1(1, id2);
        iVarB.G(2, overrideGeneration);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65500m.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<String> B() {
        j2 j2VarE = j2.e("SELECT id FROM workspec", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(cursorL.getString(0));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public void C(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65494g.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65494g.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> D(final long startingAt) throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        j2VarE.G(1, startingAt);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                iE16 = i15;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE15 = i14;
                iE = i11;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> E() throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE16 = i15;
                iE = i11;
                iE15 = i14;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public x.c F(final String id2) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        j2VarE.E1(1, id2);
        this.f65488a.i();
        this.f65488a.j();
        try {
            x.c cVar = null;
            Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.work.g>> map2 = new HashMap<>();
                while (cursorL.moveToNext()) {
                    String string = cursorL.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorL.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorL.moveToPosition(-1);
                W(map);
                V(map2);
                if (cursorL.moveToFirst()) {
                    String string3 = cursorL.getString(0);
                    z0.c cVarG = h0.g(cursorL.getInt(1));
                    androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                    int i10 = cursorL.getInt(3);
                    int i11 = cursorL.getInt(4);
                    cVar = new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), map.get(cursorL.getString(0)), map2.get(cursorL.getString(0)));
                }
                this.f65488a.n0();
                cursorL.close();
                j2VarE.release();
                return cVar;
            } catch (Throwable th) {
                cursorL.close();
                j2VarE.release();
                throw th;
            }
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public androidx.work.impl.model.x G(final String id2) throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        androidx.work.impl.model.x xVar;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE id=?", 1);
        j2VarE.E1(1, id2);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            if (cursorL.moveToFirst()) {
                xVar = new androidx.work.impl.model.x(cursorL.getString(iE), h0.g(cursorL.getInt(iE2)), cursorL.getString(iE3), cursorL.getString(iE4), androidx.work.g.b(cursorL.getBlob(iE5)), androidx.work.g.f65002b.a(cursorL.getBlob(iE6)), cursorL.getLong(iE7), cursorL.getLong(iE8), cursorL.getLong(iE9), new androidx.work.e(h0.l(cursorL.getBlob(iE25)), h0.e(cursorL.getInt(iE24)), cursorL.getInt(iE26) != 0, cursorL.getInt(iE27) != 0, cursorL.getInt(iE28) != 0, cursorL.getInt(iE29) != 0, cursorL.getLong(iE30), cursorL.getLong(iE31), h0.b(cursorL.getBlob(iE32))), cursorL.getInt(iE10), h0.d(cursorL.getInt(iE11)), cursorL.getLong(iE12), cursorL.getLong(iE13), cursorL.getLong(iE14), cursorL.getLong(iE15), cursorL.getInt(iE16) != 0, h0.f(cursorL.getInt(iE17)), cursorL.getInt(iE18), cursorL.getInt(iE19), cursorL.getLong(iE20), cursorL.getInt(iE21), cursorL.getInt(iE22), cursorL.isNull(iE23) ? null : cursorL.getString(iE23));
            } else {
                xVar = null;
            }
            cursorL.close();
            j2Var.release();
            return xVar;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public v0<Long> H(final String id2) {
        j2 j2VarE = j2.e("SELECT schedule_requested_at FROM workspec WHERE id=?", 1);
        j2VarE.E1(1, id2);
        return this.f65488a.y().r(new String[]{"workspec"}, false, new r(j2VarE));
    }

    @Override // androidx.work.impl.model.y
    public int I() {
        this.f65488a.i();
        v3.i iVarB = this.f65502o.b();
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65502o.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public int J(final String id2, final long startTime) {
        this.f65488a.i();
        v3.i iVarB = this.f65501n.b();
        iVarB.G(1, startTime);
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65501n.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<x.b> K(final String name) {
        j2 j2VarE = j2.e("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        j2VarE.E1(1, name);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(new x.b(cursorL.getString(0), h0.g(cursorL.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public kotlinx.coroutines.flow.i<Boolean> L() {
        q qVar = new q(j2.e("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0));
        return androidx.room.m.f62421a.b(this.f65488a, false, new String[]{"workspec"}, qVar);
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> M(final int schedulerLimit) throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        j2VarE.G(1, schedulerLimit);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                iE16 = i15;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE15 = i14;
                iE = i11;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public void N(final String id2, final androidx.work.g output) {
        this.f65488a.i();
        v3.i iVarB = this.f65495h.b();
        iVarB.J(1, androidx.work.g.y(output));
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65495h.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> O() throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE state=1", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE16 = i15;
                iE = i11;
                iE15 = i14;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public kotlinx.coroutines.flow.i<List<x.c>> P(final String name) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        j2VarE.E1(1, name);
        p pVar = new p(j2VarE);
        return androidx.room.m.f62421a.b(this.f65488a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, pVar);
    }

    @Override // androidx.work.impl.model.y
    public List<x.c> Q(final String tag) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        j2VarE.E1(1, tag);
        this.f65488a.i();
        this.f65488a.j();
        try {
            Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.work.g>> map2 = new HashMap<>();
                while (cursorL.moveToNext()) {
                    String string = cursorL.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorL.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorL.moveToPosition(-1);
                W(map);
                V(map2);
                ArrayList arrayList = new ArrayList(cursorL.getCount());
                while (cursorL.moveToNext()) {
                    String string3 = cursorL.getString(0);
                    z0.c cVarG = h0.g(cursorL.getInt(1));
                    androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                    int i10 = cursorL.getInt(3);
                    int i11 = cursorL.getInt(4);
                    arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), map.get(cursorL.getString(0)), map2.get(cursorL.getString(0))));
                }
                this.f65488a.n0();
                cursorL.close();
                j2VarE.release();
                return arrayList;
            } catch (Throwable th) {
                cursorL.close();
                j2VarE.release();
                throw th;
            }
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public int R(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65497j.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65497j.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<x.c> S(final List<String> ids) {
        StringBuilder sbA = ob.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = ids.size();
        androidx.room.util.v.a(sbA, size);
        sbA.append(")");
        j2 j2VarE = j2.e(sbA.toString(), size);
        Iterator<String> it = ids.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            j2VarE.E1(i10, it.next());
            i10++;
        }
        this.f65488a.i();
        this.f65488a.j();
        try {
            Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.work.g>> map2 = new HashMap<>();
                while (cursorL.moveToNext()) {
                    String string = cursorL.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorL.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorL.moveToPosition(-1);
                W(map);
                V(map2);
                ArrayList arrayList = new ArrayList(cursorL.getCount());
                while (cursorL.moveToNext()) {
                    arrayList.add(new x.c(cursorL.getString(0), h0.g(cursorL.getInt(1)), androidx.work.g.b(cursorL.getBlob(2)), cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), cursorL.getInt(3), h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), cursorL.getInt(4), cursorL.getLong(21), cursorL.getInt(22), map.get(cursorL.getString(0)), map2.get(cursorL.getString(0))));
                }
                this.f65488a.n0();
                cursorL.close();
                j2VarE.release();
                return arrayList;
            } catch (Throwable th) {
                cursorL.close();
                j2VarE.release();
                throw th;
            }
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public void a(final String id2, final int stopReason) {
        this.f65488a.i();
        v3.i iVarB = this.f65505r.b();
        iVarB.G(1, stopReason);
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65505r.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public void b(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65491d.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65491d.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public void c(final androidx.work.impl.model.x workSpec) {
        this.f65488a.i();
        this.f65488a.j();
        try {
            this.f65490c.k(workSpec);
            this.f65488a.n0();
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public void d() {
        this.f65488a.i();
        v3.i iVarB = this.f65503p.b();
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65503p.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public void e(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65504q.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65504q.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public void f(final androidx.work.impl.model.x workSpec) {
        this.f65488a.i();
        this.f65488a.j();
        try {
            this.f65489b.l(workSpec);
            this.f65488a.n0();
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public void g(final String id2, final long nextScheduleTimeOverrideMillis) {
        this.f65488a.i();
        v3.i iVarB = this.f65499l.b();
        iVarB.G(1, nextScheduleTimeOverrideMillis);
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65499l.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<String> h(final String name) {
        j2 j2VarE = j2.e("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        j2VarE.E1(1, name);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(cursorL.getString(0));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public kotlinx.coroutines.flow.i<List<x.c>> i(final List<String> ids) {
        StringBuilder sbA = ob.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = ids.size();
        androidx.room.util.v.a(sbA, size);
        sbA.append(")");
        j2 j2VarE = j2.e(sbA.toString(), size);
        Iterator<String> it = ids.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            j2VarE.E1(i10, it.next());
            i10++;
        }
        return androidx.room.m.f62421a.b(this.f65488a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new l(j2VarE));
    }

    @Override // androidx.work.impl.model.y
    public z0.c j(final String id2) {
        j2 j2VarE = j2.e("SELECT state FROM workspec WHERE id=?", 1);
        j2VarE.E1(1, id2);
        this.f65488a.i();
        z0.c cVarG = null;
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            if (cursorL.moveToFirst()) {
                Integer numValueOf = cursorL.isNull(0) ? null : Integer.valueOf(cursorL.getInt(0));
                if (numValueOf != null) {
                    cVarG = h0.g(numValueOf.intValue());
                }
            }
            return cVarG;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public int k(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65493f.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65493f.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public List<String> l(final String tag) {
        j2 j2VarE = j2.e("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        j2VarE.E1(1, tag);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(cursorL.getString(0));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.g> m(final String id2) {
        j2 j2VarE = j2.e("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        j2VarE.E1(1, id2);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(androidx.work.g.b(cursorL.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public List<x.c> n(final String name) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        j2VarE.E1(1, name);
        this.f65488a.i();
        this.f65488a.j();
        try {
            Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.work.g>> map2 = new HashMap<>();
                while (cursorL.moveToNext()) {
                    String string = cursorL.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorL.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorL.moveToPosition(-1);
                W(map);
                V(map2);
                ArrayList arrayList = new ArrayList(cursorL.getCount());
                while (cursorL.moveToNext()) {
                    String string3 = cursorL.getString(0);
                    z0.c cVarG = h0.g(cursorL.getInt(1));
                    androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(2));
                    int i10 = cursorL.getInt(3);
                    int i11 = cursorL.getInt(4);
                    arrayList.add(new x.c(string3, cVarG, gVarB, cursorL.getLong(14), cursorL.getLong(15), cursorL.getLong(16), new androidx.work.e(h0.l(cursorL.getBlob(6)), h0.e(cursorL.getInt(5)), cursorL.getInt(7) != 0, cursorL.getInt(8) != 0, cursorL.getInt(9) != 0, cursorL.getInt(10) != 0, cursorL.getLong(11), cursorL.getLong(12), h0.b(cursorL.getBlob(13))), i10, h0.d(cursorL.getInt(17)), cursorL.getLong(18), cursorL.getLong(19), cursorL.getInt(20), i11, cursorL.getLong(21), cursorL.getInt(22), map.get(cursorL.getString(0)), map2.get(cursorL.getString(0))));
                }
                this.f65488a.n0();
                cursorL.close();
                j2VarE.release();
                return arrayList;
            } catch (Throwable th) {
                cursorL.close();
                j2VarE.release();
                throw th;
            }
        } finally {
            this.f65488a.t();
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> o(final int maxLimit) throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        j2VarE.G(1, maxLimit);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                iE16 = i15;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE15 = i14;
                iE = i11;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public kotlinx.coroutines.flow.i<List<x.c>> p(final String tag) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        j2VarE.E1(1, tag);
        m mVar = new m(j2VarE);
        return androidx.room.m.f62421a.b(this.f65488a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, mVar);
    }

    @Override // androidx.work.impl.model.y
    public int q(final z0.c state, final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65492e.b();
        iVarB.G(1, h0.k(state));
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65492e.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public v0<List<String>> r() {
        return this.f65488a.y().r(new String[]{"workspec"}, true, new i(j2.e("SELECT id FROM workspec", 0)));
    }

    @Override // androidx.work.impl.model.y
    public v0<List<x.c>> s(final String name) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        j2VarE.E1(1, name);
        return this.f65488a.y().r(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new o(j2VarE));
    }

    @Override // androidx.work.impl.model.y
    public void t(final String id2, final long enqueueTime) {
        this.f65488a.i();
        v3.i iVarB = this.f65496i.b();
        iVarB.G(1, enqueueTime);
        iVarB.E1(2, id2);
        try {
            this.f65488a.j();
            try {
                iVarB.D0();
                this.f65488a.n0();
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65496i.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public v0<List<x.c>> u(final String tag) {
        j2 j2VarE = j2.e("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        j2VarE.E1(1, tag);
        return this.f65488a.y().r(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new n(j2VarE));
    }

    @Override // androidx.work.impl.model.y
    public List<String> v() {
        j2 j2VarE = j2.e("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                arrayList.add(cursorL.getString(0));
            }
            return arrayList;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.y
    public List<androidx.work.impl.model.x> w() throws Throwable {
        j2 j2Var;
        int iE;
        int iE2;
        int iE3;
        int iE4;
        int iE5;
        int iE6;
        int iE7;
        int iE8;
        int iE9;
        int iE10;
        int iE11;
        int iE12;
        int iE13;
        int iE14;
        j2 j2VarE = j2.e("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            iE = androidx.room.util.b.e(cursorL, "id");
            iE2 = androidx.room.util.b.e(cursorL, "state");
            iE3 = androidx.room.util.b.e(cursorL, "worker_class_name");
            iE4 = androidx.room.util.b.e(cursorL, "input_merger_class_name");
            iE5 = androidx.room.util.b.e(cursorL, "input");
            iE6 = androidx.room.util.b.e(cursorL, "output");
            iE7 = androidx.room.util.b.e(cursorL, "initial_delay");
            iE8 = androidx.room.util.b.e(cursorL, "interval_duration");
            iE9 = androidx.room.util.b.e(cursorL, "flex_duration");
            iE10 = androidx.room.util.b.e(cursorL, "run_attempt_count");
            iE11 = androidx.room.util.b.e(cursorL, "backoff_policy");
            iE12 = androidx.room.util.b.e(cursorL, "backoff_delay_duration");
            iE13 = androidx.room.util.b.e(cursorL, "last_enqueue_time");
            iE14 = androidx.room.util.b.e(cursorL, "minimum_retention_duration");
            j2Var = j2VarE;
        } catch (Throwable th) {
            th = th;
            j2Var = j2VarE;
        }
        try {
            int iE15 = androidx.room.util.b.e(cursorL, "schedule_requested_at");
            int iE16 = androidx.room.util.b.e(cursorL, "run_in_foreground");
            int iE17 = androidx.room.util.b.e(cursorL, "out_of_quota_policy");
            int iE18 = androidx.room.util.b.e(cursorL, "period_count");
            int iE19 = androidx.room.util.b.e(cursorL, "generation");
            int iE20 = androidx.room.util.b.e(cursorL, "next_schedule_time_override");
            int iE21 = androidx.room.util.b.e(cursorL, "next_schedule_time_override_generation");
            int iE22 = androidx.room.util.b.e(cursorL, "stop_reason");
            int iE23 = androidx.room.util.b.e(cursorL, "trace_tag");
            int iE24 = androidx.room.util.b.e(cursorL, "required_network_type");
            int iE25 = androidx.room.util.b.e(cursorL, "required_network_request");
            int iE26 = androidx.room.util.b.e(cursorL, "requires_charging");
            int iE27 = androidx.room.util.b.e(cursorL, "requires_device_idle");
            int iE28 = androidx.room.util.b.e(cursorL, "requires_battery_not_low");
            int iE29 = androidx.room.util.b.e(cursorL, "requires_storage_not_low");
            int iE30 = androidx.room.util.b.e(cursorL, "trigger_content_update_delay");
            int iE31 = androidx.room.util.b.e(cursorL, "trigger_max_content_delay");
            int iE32 = androidx.room.util.b.e(cursorL, "content_uri_triggers");
            int i10 = iE14;
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string = cursorL.getString(iE);
                z0.c cVarG = h0.g(cursorL.getInt(iE2));
                String string2 = cursorL.getString(iE3);
                String string3 = cursorL.getString(iE4);
                androidx.work.g gVarB = androidx.work.g.b(cursorL.getBlob(iE5));
                int i11 = iE;
                androidx.work.g gVarA = androidx.work.g.f65002b.a(cursorL.getBlob(iE6));
                long j10 = cursorL.getLong(iE7);
                long j11 = cursorL.getLong(iE8);
                long j12 = cursorL.getLong(iE9);
                int i12 = cursorL.getInt(iE10);
                androidx.work.a aVarD = h0.d(cursorL.getInt(iE11));
                long j13 = cursorL.getLong(iE12);
                long j14 = cursorL.getLong(iE13);
                int i13 = i10;
                long j15 = cursorL.getLong(i13);
                int i14 = iE15;
                long j16 = cursorL.getLong(i14);
                i10 = i13;
                int i15 = iE16;
                boolean z10 = cursorL.getInt(i15) != 0;
                int i16 = iE17;
                androidx.work.o0 o0VarF = h0.f(cursorL.getInt(i16));
                iE17 = i16;
                int i17 = iE18;
                int i18 = cursorL.getInt(i17);
                iE18 = i17;
                int i19 = iE19;
                int i20 = cursorL.getInt(i19);
                iE19 = i19;
                int i21 = iE20;
                long j17 = cursorL.getLong(i21);
                iE20 = i21;
                int i22 = iE21;
                int i23 = cursorL.getInt(i22);
                iE21 = i22;
                int i24 = iE22;
                int i25 = cursorL.getInt(i24);
                iE22 = i24;
                int i26 = iE23;
                String string4 = cursorL.isNull(i26) ? null : cursorL.getString(i26);
                iE23 = i26;
                int i27 = iE24;
                androidx.work.f0 f0VarE = h0.e(cursorL.getInt(i27));
                iE24 = i27;
                int i28 = iE25;
                androidx.work.impl.utils.d0 d0VarL = h0.l(cursorL.getBlob(i28));
                iE25 = i28;
                int i29 = iE26;
                boolean z11 = cursorL.getInt(i29) != 0;
                iE26 = i29;
                int i30 = iE27;
                boolean z12 = cursorL.getInt(i30) != 0;
                iE27 = i30;
                int i31 = iE28;
                boolean z13 = cursorL.getInt(i31) != 0;
                iE28 = i31;
                int i32 = iE29;
                boolean z14 = cursorL.getInt(i32) != 0;
                iE29 = i32;
                int i33 = iE30;
                long j18 = cursorL.getLong(i33);
                iE30 = i33;
                int i34 = iE31;
                long j19 = cursorL.getLong(i34);
                iE31 = i34;
                int i35 = iE32;
                iE32 = i35;
                arrayList.add(new androidx.work.impl.model.x(string, cVarG, string2, string3, gVarB, gVarA, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z11, z12, z13, z14, j18, j19, h0.b(cursorL.getBlob(i35))), i12, aVarD, j13, j14, j15, j16, z10, o0VarF, i18, i20, j17, i23, i25, string4));
                iE16 = i15;
                iE = i11;
                iE15 = i14;
            }
            cursorL.close();
            j2Var.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorL.close();
            j2Var.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.y
    public int x(final String id2) {
        this.f65488a.i();
        v3.i iVarB = this.f65498k.b();
        iVarB.E1(1, id2);
        try {
            this.f65488a.j();
            try {
                int iD0 = iVarB.D0();
                this.f65488a.n0();
                return iD0;
            } finally {
                this.f65488a.t();
            }
        } finally {
            this.f65498k.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.y
    public v0<List<x.c>> y(final List<String> ids) {
        StringBuilder sbA = ob.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = ids.size();
        androidx.room.util.v.a(sbA, size);
        sbA.append(")");
        j2 j2VarE = j2.e(sbA.toString(), size);
        Iterator<String> it = ids.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            j2VarE.E1(i10, it.next());
            i10++;
        }
        return this.f65488a.y().r(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new j(j2VarE));
    }

    @Override // androidx.work.impl.model.y
    public int z() {
        j2 j2VarE = j2.e("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.f65488a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65488a, j2VarE, false, null);
        try {
            return cursorL.moveToFirst() ? cursorL.getInt(0) : 0;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }
}