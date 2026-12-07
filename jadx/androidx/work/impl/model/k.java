package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import androidx.lifecycle.v0;
import androidx.room.j2;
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

/* JADX INFO: compiled from: RawWorkInfoDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65584a;

    /* JADX INFO: compiled from: RawWorkInfoDao_Impl.java */
    class a implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v3.g f65585a;

        a(final v3.g val$query) {
            this.f65585a = val$query;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            boolean z10;
            boolean z11;
            boolean z12;
            int i10;
            Cursor cursorL = androidx.room.util.c.l(k.this.f65584a, this.f65585a, true, null);
            try {
                int iD = androidx.room.util.b.d(cursorL, "id");
                int iD2 = androidx.room.util.b.d(cursorL, "state");
                int iD3 = androidx.room.util.b.d(cursorL, "output");
                int iD4 = androidx.room.util.b.d(cursorL, "initial_delay");
                int iD5 = androidx.room.util.b.d(cursorL, "interval_duration");
                int iD6 = androidx.room.util.b.d(cursorL, "flex_duration");
                int iD7 = androidx.room.util.b.d(cursorL, "run_attempt_count");
                int iD8 = androidx.room.util.b.d(cursorL, "backoff_policy");
                int iD9 = androidx.room.util.b.d(cursorL, "backoff_delay_duration");
                int iD10 = androidx.room.util.b.d(cursorL, "last_enqueue_time");
                int iD11 = androidx.room.util.b.d(cursorL, "period_count");
                int iD12 = androidx.room.util.b.d(cursorL, "generation");
                int iD13 = androidx.room.util.b.d(cursorL, "next_schedule_time_override");
                int iD14 = androidx.room.util.b.d(cursorL, "stop_reason");
                int iD15 = androidx.room.util.b.d(cursorL, "required_network_type");
                int iD16 = androidx.room.util.b.d(cursorL, "required_network_request");
                int iD17 = androidx.room.util.b.d(cursorL, "requires_charging");
                int iD18 = androidx.room.util.b.d(cursorL, "requires_device_idle");
                int iD19 = androidx.room.util.b.d(cursorL, "requires_battery_not_low");
                int iD20 = androidx.room.util.b.d(cursorL, "requires_storage_not_low");
                int iD21 = androidx.room.util.b.d(cursorL, "trigger_content_update_delay");
                int iD22 = androidx.room.util.b.d(cursorL, "trigger_max_content_delay");
                int iD23 = androidx.room.util.b.d(cursorL, "content_uri_triggers");
                HashMap map = new HashMap();
                int i11 = iD13;
                HashMap map2 = new HashMap();
                while (cursorL.moveToNext()) {
                    int i12 = iD12;
                    String string = cursorL.getString(iD);
                    if (map.containsKey(string)) {
                        i10 = iD11;
                    } else {
                        i10 = iD11;
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorL.getString(iD);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                    iD12 = i12;
                    iD11 = i10;
                }
                int i13 = iD11;
                int i14 = iD12;
                cursorL.moveToPosition(-1);
                k.this.g(map);
                k.this.f(map2);
                ArrayList arrayList = new ArrayList(cursorL.getCount());
                while (cursorL.moveToNext()) {
                    String string3 = iD == -1 ? null : cursorL.getString(iD);
                    z0.c cVarG = iD2 == -1 ? null : h0.g(cursorL.getInt(iD2));
                    androidx.work.g gVarB = iD3 == -1 ? null : androidx.work.g.b(cursorL.getBlob(iD3));
                    long j10 = iD4 == -1 ? 0L : cursorL.getLong(iD4);
                    long j11 = iD5 == -1 ? 0L : cursorL.getLong(iD5);
                    long j12 = iD6 == -1 ? 0L : cursorL.getLong(iD6);
                    boolean z13 = false;
                    int i15 = iD7 == -1 ? 0 : cursorL.getInt(iD7);
                    androidx.work.a aVarD = iD8 == -1 ? null : h0.d(cursorL.getInt(iD8));
                    long j13 = iD9 == -1 ? 0L : cursorL.getLong(iD9);
                    long j14 = iD10 == -1 ? 0L : cursorL.getLong(iD10);
                    int i16 = i13;
                    int i17 = i16 == -1 ? 0 : cursorL.getInt(i16);
                    i13 = i16;
                    int i18 = i14;
                    int i19 = i18 == -1 ? 0 : cursorL.getInt(i18);
                    i14 = i18;
                    int i20 = i11;
                    long j15 = i20 == -1 ? 0L : cursorL.getLong(i20);
                    i11 = i20;
                    int i21 = iD14;
                    int i22 = i21 == -1 ? 0 : cursorL.getInt(i21);
                    iD14 = i21;
                    int i23 = iD15;
                    androidx.work.f0 f0VarE = i23 == -1 ? null : h0.e(cursorL.getInt(i23));
                    iD15 = i23;
                    int i24 = iD16;
                    androidx.work.impl.utils.d0 d0VarL = i24 == -1 ? null : h0.l(cursorL.getBlob(i24));
                    iD16 = i24;
                    int i25 = iD17;
                    if (i25 == -1) {
                        z10 = false;
                    } else {
                        z10 = cursorL.getInt(i25) != 0;
                    }
                    iD17 = i25;
                    int i26 = iD18;
                    if (i26 == -1) {
                        z11 = false;
                    } else {
                        z11 = cursorL.getInt(i26) != 0;
                    }
                    iD18 = i26;
                    int i27 = iD19;
                    if (i27 == -1) {
                        z12 = false;
                    } else {
                        z12 = cursorL.getInt(i27) != 0;
                    }
                    iD19 = i27;
                    int i28 = iD20;
                    if (i28 != -1 && cursorL.getInt(i28) != 0) {
                        z13 = true;
                    }
                    iD20 = i28;
                    int i29 = iD21;
                    boolean z14 = z13;
                    long j16 = i29 == -1 ? 0L : cursorL.getLong(i29);
                    iD21 = i29;
                    int i30 = iD22;
                    long j17 = i30 != -1 ? cursorL.getLong(i30) : 0L;
                    iD22 = i30;
                    int i31 = iD23;
                    iD23 = i31;
                    arrayList.add(new x.c(string3, cVarG, gVarB, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z10, z11, z12, z14, j16, j17, i31 == -1 ? null : h0.b(cursorL.getBlob(i31))), i15, aVarD, j13, j14, i17, i19, j15, i22, (ArrayList) map.get(cursorL.getString(iD)), (ArrayList) map2.get(cursorL.getString(iD))));
                }
                cursorL.close();
                return arrayList;
            } catch (Throwable th) {
                cursorL.close();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: RawWorkInfoDao_Impl.java */
    class b implements Callable<List<x.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v3.g f65587a;

        b(final v3.g val$query) {
            this.f65587a = val$query;
        }

        @Override // java.util.concurrent.Callable
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<x.c> call() throws Exception {
            boolean z10;
            boolean z11;
            boolean z12;
            int i10;
            Cursor cursorL = androidx.room.util.c.l(k.this.f65584a, this.f65587a, true, null);
            try {
                int iD = androidx.room.util.b.d(cursorL, "id");
                int iD2 = androidx.room.util.b.d(cursorL, "state");
                int iD3 = androidx.room.util.b.d(cursorL, "output");
                int iD4 = androidx.room.util.b.d(cursorL, "initial_delay");
                int iD5 = androidx.room.util.b.d(cursorL, "interval_duration");
                int iD6 = androidx.room.util.b.d(cursorL, "flex_duration");
                int iD7 = androidx.room.util.b.d(cursorL, "run_attempt_count");
                int iD8 = androidx.room.util.b.d(cursorL, "backoff_policy");
                int iD9 = androidx.room.util.b.d(cursorL, "backoff_delay_duration");
                int iD10 = androidx.room.util.b.d(cursorL, "last_enqueue_time");
                int iD11 = androidx.room.util.b.d(cursorL, "period_count");
                int iD12 = androidx.room.util.b.d(cursorL, "generation");
                int iD13 = androidx.room.util.b.d(cursorL, "next_schedule_time_override");
                int iD14 = androidx.room.util.b.d(cursorL, "stop_reason");
                int iD15 = androidx.room.util.b.d(cursorL, "required_network_type");
                int iD16 = androidx.room.util.b.d(cursorL, "required_network_request");
                int iD17 = androidx.room.util.b.d(cursorL, "requires_charging");
                int iD18 = androidx.room.util.b.d(cursorL, "requires_device_idle");
                int iD19 = androidx.room.util.b.d(cursorL, "requires_battery_not_low");
                int iD20 = androidx.room.util.b.d(cursorL, "requires_storage_not_low");
                int iD21 = androidx.room.util.b.d(cursorL, "trigger_content_update_delay");
                int iD22 = androidx.room.util.b.d(cursorL, "trigger_max_content_delay");
                int iD23 = androidx.room.util.b.d(cursorL, "content_uri_triggers");
                HashMap map = new HashMap();
                int i11 = iD13;
                HashMap map2 = new HashMap();
                while (cursorL.moveToNext()) {
                    int i12 = iD12;
                    String string = cursorL.getString(iD);
                    if (map.containsKey(string)) {
                        i10 = iD11;
                    } else {
                        i10 = iD11;
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorL.getString(iD);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                    iD12 = i12;
                    iD11 = i10;
                }
                int i13 = iD11;
                int i14 = iD12;
                cursorL.moveToPosition(-1);
                k.this.g(map);
                k.this.f(map2);
                ArrayList arrayList = new ArrayList(cursorL.getCount());
                while (cursorL.moveToNext()) {
                    String string3 = iD == -1 ? null : cursorL.getString(iD);
                    z0.c cVarG = iD2 == -1 ? null : h0.g(cursorL.getInt(iD2));
                    androidx.work.g gVarB = iD3 == -1 ? null : androidx.work.g.b(cursorL.getBlob(iD3));
                    long j10 = iD4 == -1 ? 0L : cursorL.getLong(iD4);
                    long j11 = iD5 == -1 ? 0L : cursorL.getLong(iD5);
                    long j12 = iD6 == -1 ? 0L : cursorL.getLong(iD6);
                    boolean z13 = false;
                    int i15 = iD7 == -1 ? 0 : cursorL.getInt(iD7);
                    androidx.work.a aVarD = iD8 == -1 ? null : h0.d(cursorL.getInt(iD8));
                    long j13 = iD9 == -1 ? 0L : cursorL.getLong(iD9);
                    long j14 = iD10 == -1 ? 0L : cursorL.getLong(iD10);
                    int i16 = i13;
                    int i17 = i16 == -1 ? 0 : cursorL.getInt(i16);
                    i13 = i16;
                    int i18 = i14;
                    int i19 = i18 == -1 ? 0 : cursorL.getInt(i18);
                    i14 = i18;
                    int i20 = i11;
                    long j15 = i20 == -1 ? 0L : cursorL.getLong(i20);
                    i11 = i20;
                    int i21 = iD14;
                    int i22 = i21 == -1 ? 0 : cursorL.getInt(i21);
                    iD14 = i21;
                    int i23 = iD15;
                    androidx.work.f0 f0VarE = i23 == -1 ? null : h0.e(cursorL.getInt(i23));
                    iD15 = i23;
                    int i24 = iD16;
                    androidx.work.impl.utils.d0 d0VarL = i24 == -1 ? null : h0.l(cursorL.getBlob(i24));
                    iD16 = i24;
                    int i25 = iD17;
                    if (i25 == -1) {
                        z10 = false;
                    } else {
                        z10 = cursorL.getInt(i25) != 0;
                    }
                    iD17 = i25;
                    int i26 = iD18;
                    if (i26 == -1) {
                        z11 = false;
                    } else {
                        z11 = cursorL.getInt(i26) != 0;
                    }
                    iD18 = i26;
                    int i27 = iD19;
                    if (i27 == -1) {
                        z12 = false;
                    } else {
                        z12 = cursorL.getInt(i27) != 0;
                    }
                    iD19 = i27;
                    int i28 = iD20;
                    if (i28 != -1 && cursorL.getInt(i28) != 0) {
                        z13 = true;
                    }
                    iD20 = i28;
                    int i29 = iD21;
                    boolean z14 = z13;
                    long j16 = i29 == -1 ? 0L : cursorL.getLong(i29);
                    iD21 = i29;
                    int i30 = iD22;
                    long j17 = i30 != -1 ? cursorL.getLong(i30) : 0L;
                    iD22 = i30;
                    int i31 = iD23;
                    iD23 = i31;
                    arrayList.add(new x.c(string3, cVarG, gVarB, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z10, z11, z12, z14, j16, j17, i31 == -1 ? null : h0.b(cursorL.getBlob(i31))), i15, aVarD, j13, j14, i17, i19, j15, i22, (ArrayList) map.get(cursorL.getString(iD)), (ArrayList) map2.get(cursorL.getString(iD))));
                }
                cursorL.close();
                return arrayList;
            } catch (Throwable th) {
                cursorL.close();
                throw th;
            }
        }
    }

    public k(@o0 final u1 __db) {
        this.f65584a = __db;
    }

    public static /* synthetic */ Unit d(k kVar, HashMap map) {
        kVar.f(map);
        return Unit.f107790a;
    }

    public static /* synthetic */ Unit e(k kVar, HashMap map) {
        kVar.g(map);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(@o0 final HashMap<String, ArrayList<androidx.work.g>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            androidx.room.util.m.b(_map, true, new Function1() { // from class: androidx.work.impl.model.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.d(this.f65583a, (HashMap) obj);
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
        Cursor cursorL = androidx.room.util.c.l(this.f65584a, j2VarE, false, null);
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
    public void g(@o0 final HashMap<String, ArrayList<String>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            androidx.room.util.m.b(_map, true, new Function1() { // from class: androidx.work.impl.model.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.e(this.f65582a, (HashMap) obj);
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
        Cursor cursorL = androidx.room.util.c.l(this.f65584a, j2VarE, false, null);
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
    public static List<Class<?>> k() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.g
    public kotlinx.coroutines.flow.i<List<x.c>> a(final v3.g query) {
        b bVar = new b(query);
        return androidx.room.m.f62421a.b(this.f65584a, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, bVar);
    }

    @Override // androidx.work.impl.model.g
    public v0<List<x.c>> b(final v3.g query) {
        return this.f65584a.y().r(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new a(query));
    }

    @Override // androidx.work.impl.model.g
    public List<x.c> c(final v3.g query) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        this.f65584a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65584a, query, true, null);
        try {
            int iD = androidx.room.util.b.d(cursorL, "id");
            int iD2 = androidx.room.util.b.d(cursorL, "state");
            int iD3 = androidx.room.util.b.d(cursorL, "output");
            int iD4 = androidx.room.util.b.d(cursorL, "initial_delay");
            int iD5 = androidx.room.util.b.d(cursorL, "interval_duration");
            int iD6 = androidx.room.util.b.d(cursorL, "flex_duration");
            int iD7 = androidx.room.util.b.d(cursorL, "run_attempt_count");
            int iD8 = androidx.room.util.b.d(cursorL, "backoff_policy");
            int iD9 = androidx.room.util.b.d(cursorL, "backoff_delay_duration");
            int iD10 = androidx.room.util.b.d(cursorL, "last_enqueue_time");
            int iD11 = androidx.room.util.b.d(cursorL, "period_count");
            int iD12 = androidx.room.util.b.d(cursorL, "generation");
            int iD13 = androidx.room.util.b.d(cursorL, "next_schedule_time_override");
            int iD14 = androidx.room.util.b.d(cursorL, "stop_reason");
            int iD15 = androidx.room.util.b.d(cursorL, "required_network_type");
            int iD16 = androidx.room.util.b.d(cursorL, "required_network_request");
            int iD17 = androidx.room.util.b.d(cursorL, "requires_charging");
            int iD18 = androidx.room.util.b.d(cursorL, "requires_device_idle");
            int iD19 = androidx.room.util.b.d(cursorL, "requires_battery_not_low");
            int iD20 = androidx.room.util.b.d(cursorL, "requires_storage_not_low");
            int iD21 = androidx.room.util.b.d(cursorL, "trigger_content_update_delay");
            int iD22 = androidx.room.util.b.d(cursorL, "trigger_max_content_delay");
            int iD23 = androidx.room.util.b.d(cursorL, "content_uri_triggers");
            HashMap<String, ArrayList<String>> map = new HashMap<>();
            int i11 = iD13;
            HashMap<String, ArrayList<androidx.work.g>> map2 = new HashMap<>();
            while (cursorL.moveToNext()) {
                int i12 = iD12;
                String string = cursorL.getString(iD);
                if (map.containsKey(string)) {
                    i10 = iD11;
                } else {
                    i10 = iD11;
                    map.put(string, new ArrayList<>());
                }
                String string2 = cursorL.getString(iD);
                if (!map2.containsKey(string2)) {
                    map2.put(string2, new ArrayList<>());
                }
                iD12 = i12;
                iD11 = i10;
            }
            int i13 = iD11;
            int i14 = iD12;
            cursorL.moveToPosition(-1);
            g(map);
            f(map2);
            ArrayList arrayList = new ArrayList(cursorL.getCount());
            while (cursorL.moveToNext()) {
                String string3 = iD == -1 ? null : cursorL.getString(iD);
                z0.c cVarG = iD2 == -1 ? null : h0.g(cursorL.getInt(iD2));
                androidx.work.g gVarB = iD3 == -1 ? null : androidx.work.g.b(cursorL.getBlob(iD3));
                long j10 = iD4 == -1 ? 0L : cursorL.getLong(iD4);
                long j11 = iD5 == -1 ? 0L : cursorL.getLong(iD5);
                long j12 = iD6 == -1 ? 0L : cursorL.getLong(iD6);
                boolean z13 = false;
                int i15 = iD7 == -1 ? 0 : cursorL.getInt(iD7);
                androidx.work.a aVarD = iD8 == -1 ? null : h0.d(cursorL.getInt(iD8));
                long j13 = iD9 == -1 ? 0L : cursorL.getLong(iD9);
                long j14 = iD10 == -1 ? 0L : cursorL.getLong(iD10);
                int i16 = i13;
                int i17 = i16 == -1 ? 0 : cursorL.getInt(i16);
                i13 = i16;
                int i18 = i14;
                int i19 = i18 == -1 ? 0 : cursorL.getInt(i18);
                i14 = i18;
                int i20 = i11;
                long j15 = i20 == -1 ? 0L : cursorL.getLong(i20);
                i11 = i20;
                int i21 = iD14;
                int i22 = i21 == -1 ? 0 : cursorL.getInt(i21);
                iD14 = i21;
                int i23 = iD15;
                androidx.work.f0 f0VarE = i23 == -1 ? null : h0.e(cursorL.getInt(i23));
                iD15 = i23;
                int i24 = iD16;
                androidx.work.impl.utils.d0 d0VarL = i24 == -1 ? null : h0.l(cursorL.getBlob(i24));
                iD16 = i24;
                int i25 = iD17;
                if (i25 == -1) {
                    z10 = false;
                } else {
                    z10 = cursorL.getInt(i25) != 0;
                }
                iD17 = i25;
                int i26 = iD18;
                if (i26 == -1) {
                    z11 = false;
                } else {
                    z11 = cursorL.getInt(i26) != 0;
                }
                iD18 = i26;
                int i27 = iD19;
                if (i27 == -1) {
                    z12 = false;
                } else {
                    z12 = cursorL.getInt(i27) != 0;
                }
                iD19 = i27;
                int i28 = iD20;
                if (i28 != -1 && cursorL.getInt(i28) != 0) {
                    z13 = true;
                }
                iD20 = i28;
                int i29 = iD21;
                boolean z14 = z13;
                long j16 = i29 == -1 ? 0L : cursorL.getLong(i29);
                iD21 = i29;
                int i30 = iD22;
                long j17 = i30 != -1 ? cursorL.getLong(i30) : 0L;
                iD22 = i30;
                int i31 = iD23;
                iD23 = i31;
                arrayList.add(new x.c(string3, cVarG, gVarB, j10, j11, j12, new androidx.work.e(d0VarL, f0VarE, z10, z11, z12, z14, j16, j17, i31 == -1 ? null : h0.b(cursorL.getBlob(i31))), i15, aVarD, j13, j14, i17, i19, j15, i22, map.get(cursorL.getString(iD)), map2.get(cursorL.getString(iD))));
            }
            cursorL.close();
            return arrayList;
        } catch (Throwable th) {
            cursorL.close();
            throw th;
        }
    }
}