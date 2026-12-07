package androidx.work.impl;

import androidx.room.e2;
import androidx.room.u1;
import androidx.room.util.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v3.e;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile androidx.work.impl.model.y f65044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile androidx.work.impl.model.b f65045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile androidx.work.impl.model.f0 f65046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile androidx.work.impl.model.m f65047v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile androidx.work.impl.model.r f65048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile androidx.work.impl.model.u f65049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile androidx.work.impl.model.e f65050y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile androidx.work.impl.model.g f65051z;

    class a extends e2.b {
        a(int version) {
            super(version);
        }

        @Override // androidx.room.e2.b
        public void a(@androidx.annotation.o0 final v3.d db2) {
            db2.J2("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            db2.J2("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            db2.J2("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            db2.J2("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            db2.J2("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            db2.J2("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            db2.J2("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            db2.J2("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            db2.J2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            db2.J2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
        }

        @Override // androidx.room.e2.b
        public void b(@androidx.annotation.o0 final v3.d db2) {
            db2.J2("DROP TABLE IF EXISTS `Dependency`");
            db2.J2("DROP TABLE IF EXISTS `WorkSpec`");
            db2.J2("DROP TABLE IF EXISTS `WorkTag`");
            db2.J2("DROP TABLE IF EXISTS `SystemIdInfo`");
            db2.J2("DROP TABLE IF EXISTS `WorkName`");
            db2.J2("DROP TABLE IF EXISTS `WorkProgress`");
            db2.J2("DROP TABLE IF EXISTS `Preference`");
            List list = ((u1) WorkDatabase_Impl.this).f62783k;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((u1.b) it.next()).d(db2);
                }
            }
        }

        @Override // androidx.room.e2.b
        public void c(@androidx.annotation.o0 final v3.d db2) {
            List list = ((u1) WorkDatabase_Impl.this).f62783k;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((u1.b) it.next()).b(db2);
                }
            }
        }

        @Override // androidx.room.e2.b
        public void d(@androidx.annotation.o0 final v3.d db2) throws Exception {
            ((u1) WorkDatabase_Impl.this).f62773a = db2;
            db2.J2("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.W(db2);
            List list = ((u1) WorkDatabase_Impl.this).f62783k;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((u1.b) it.next()).f(db2);
                }
            }
        }

        @Override // androidx.room.e2.b
        public void e(@androidx.annotation.o0 final v3.d db2) {
        }

        @Override // androidx.room.e2.b
        public void f(@androidx.annotation.o0 final v3.d db2) {
            androidx.room.util.c.c(db2);
        }

        @Override // androidx.room.e2.b
        @androidx.annotation.o0
        public e2.c g(@androidx.annotation.o0 final v3.d db2) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new w.a("work_spec_id", "TEXT", true, 1, null, 1));
            HashSet hashSetA = w0.a(map, "prerequisite_id", new w.a("prerequisite_id", "TEXT", true, 2, null, 1), 2);
            hashSetA.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSetA.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new w.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet.add(new w.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            androidx.room.util.w wVar = new androidx.room.util.w("Dependency", map, hashSetA, hashSet);
            w.b bVar = androidx.room.util.w.f62937e;
            androidx.room.util.w wVarB = bVar.b(db2, "Dependency");
            if (!androidx.room.util.x.f(wVar, wVarB)) {
                return new e2.c(false, v0.a("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n", wVar, "\n Found:\n", wVarB));
            }
            HashMap map2 = new HashMap(32);
            map2.put("id", new w.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new w.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new w.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new w.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            map2.put("input", new w.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new w.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new w.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new w.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new w.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new w.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new w.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new w.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new w.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            map2.put("minimum_retention_duration", new w.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new w.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new w.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new w.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new w.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new w.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("next_schedule_time_override", new w.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            map2.put("next_schedule_time_override_generation", new w.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            map2.put("stop_reason", new w.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            map2.put("trace_tag", new w.a("trace_tag", "TEXT", false, 0, null, 1));
            map2.put("required_network_type", new w.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("required_network_request", new w.a("required_network_request", "BLOB", true, 0, "x''", 1));
            map2.put("requires_charging", new w.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new w.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new w.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new w.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new w.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new w.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            HashSet hashSetA2 = w0.a(map2, "content_uri_triggers", new w.a("content_uri_triggers", "BLOB", true, 0, null, 1), 0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new w.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet2.add(new w.e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            androidx.room.util.w wVar2 = new androidx.room.util.w("WorkSpec", map2, hashSetA2, hashSet2);
            androidx.room.util.w wVarB2 = bVar.b(db2, "WorkSpec");
            if (!androidx.room.util.x.f(wVar2, wVarB2)) {
                return new e2.c(false, v0.a("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n", wVar2, "\n Found:\n", wVarB2));
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new w.a("tag", "TEXT", true, 1, null, 1));
            HashSet hashSetA3 = w0.a(map3, "work_spec_id", new w.a("work_spec_id", "TEXT", true, 2, null, 1), 1);
            hashSetA3.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet3 = new HashSet(1);
            hashSet3.add(new w.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            androidx.room.util.w wVar3 = new androidx.room.util.w("WorkTag", map3, hashSetA3, hashSet3);
            androidx.room.util.w wVarB3 = bVar.b(db2, "WorkTag");
            if (!androidx.room.util.x.f(wVar3, wVarB3)) {
                return new e2.c(false, v0.a("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n", wVar3, "\n Found:\n", wVarB3));
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new w.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new w.a("generation", "INTEGER", true, 2, "0", 1));
            HashSet hashSetA4 = w0.a(map4, "system_id", new w.a("system_id", "INTEGER", true, 0, null, 1), 1);
            hashSetA4.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            androidx.room.util.w wVar4 = new androidx.room.util.w("SystemIdInfo", map4, hashSetA4, new HashSet(0));
            androidx.room.util.w wVarB4 = bVar.b(db2, "SystemIdInfo");
            if (!androidx.room.util.x.f(wVar4, wVarB4)) {
                return new e2.c(false, v0.a("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n", wVar4, "\n Found:\n", wVarB4));
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new w.a("name", "TEXT", true, 1, null, 1));
            HashSet hashSetA5 = w0.a(map5, "work_spec_id", new w.a("work_spec_id", "TEXT", true, 2, null, 1), 1);
            hashSetA5.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new w.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            androidx.room.util.w wVar5 = new androidx.room.util.w("WorkName", map5, hashSetA5, hashSet4);
            androidx.room.util.w wVarB5 = bVar.b(db2, "WorkName");
            if (!androidx.room.util.x.f(wVar5, wVarB5)) {
                return new e2.c(false, v0.a("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n", wVar5, "\n Found:\n", wVarB5));
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new w.a("work_spec_id", "TEXT", true, 1, null, 1));
            HashSet hashSetA6 = w0.a(map6, "progress", new w.a("progress", "BLOB", true, 0, null, 1), 1);
            hashSetA6.add(new w.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            androidx.room.util.w wVar6 = new androidx.room.util.w("WorkProgress", map6, hashSetA6, new HashSet(0));
            androidx.room.util.w wVarB6 = bVar.b(db2, "WorkProgress");
            if (!androidx.room.util.x.f(wVar6, wVarB6)) {
                return new e2.c(false, v0.a("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n", wVar6, "\n Found:\n", wVarB6));
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new w.a("key", "TEXT", true, 1, null, 1));
            androidx.room.util.w wVar7 = new androidx.room.util.w("Preference", map7, w0.a(map7, "long_value", new w.a("long_value", "INTEGER", false, 0, null, 1), 0), new HashSet(0));
            androidx.room.util.w wVarB7 = bVar.b(db2, "Preference");
            return !androidx.room.util.x.f(wVar7, wVarB7) ? new e2.c(false, v0.a("Preference(androidx.work.impl.model.Preference).\n Expected:\n", wVar7, "\n Found:\n", wVarB7)) : new e2.c(true, null);
        }
    }

    @Override // androidx.room.u1
    @androidx.annotation.o0
    public Set<Class<? extends androidx.room.migration.a>> G() {
        return new HashSet();
    }

    @Override // androidx.room.u1
    @androidx.annotation.o0
    protected Map<Class<?>, List<Class<?>>> J() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(androidx.work.impl.model.y.class, list);
        map.put(androidx.work.impl.model.b.class, list);
        map.put(androidx.work.impl.model.f0.class, list);
        map.put(androidx.work.impl.model.m.class, list);
        map.put(androidx.work.impl.model.r.class, list);
        map.put(androidx.work.impl.model.u.class, list);
        map.put(androidx.work.impl.model.e.class, list);
        map.put(androidx.work.impl.model.g.class, list);
        return map;
    }

    @Override // androidx.room.u1
    public void k() {
        h();
        v3.d writableDatabase = B().getWritableDatabase();
        try {
            j();
            writableDatabase.J2("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.J2("DELETE FROM `Dependency`");
            writableDatabase.J2("DELETE FROM `WorkSpec`");
            writableDatabase.J2("DELETE FROM `WorkTag`");
            writableDatabase.J2("DELETE FROM `SystemIdInfo`");
            writableDatabase.J2("DELETE FROM `WorkName`");
            writableDatabase.J2("DELETE FROM `WorkProgress`");
            writableDatabase.J2("DELETE FROM `Preference`");
            n0();
        } finally {
            t();
            writableDatabase.n4("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.h0()) {
                writableDatabase.J2("VACUUM");
            }
        }
    }

    @Override // androidx.room.u1
    @androidx.annotation.o0
    protected androidx.room.s0 q() {
        return new androidx.room.s0(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.u1
    @androidx.annotation.o0
    protected v3.e s(@androidx.annotation.o0 final androidx.room.p config) {
        e2 e2Var = new e2(config, new a(23), "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0");
        e.b.a aVarA = e.b.f119220f.a(config.f62477a);
        aVarA.d(config.f62478b);
        aVarA.c(e2Var);
        return config.f62479c.a(aVarA.b());
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.b s0() {
        androidx.work.impl.model.b bVar;
        if (this.f65045t != null) {
            return this.f65045t;
        }
        synchronized (this) {
            try {
                if (this.f65045t == null) {
                    this.f65045t = new androidx.work.impl.model.c(this);
                }
                bVar = this.f65045t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.e t0() {
        androidx.work.impl.model.e eVar;
        if (this.f65050y != null) {
            return this.f65050y;
        }
        synchronized (this) {
            try {
                if (this.f65050y == null) {
                    this.f65050y = new androidx.work.impl.model.f(this);
                }
                eVar = this.f65050y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.room.u1
    @androidx.annotation.o0
    public List<androidx.room.migration.b> u(@androidx.annotation.o0 final Map<Class<? extends androidx.room.migration.a>, androidx.room.migration.a> autoMigrationSpecs) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n0());
        arrayList.add(new o0());
        arrayList.add(new p0());
        arrayList.add(new q0());
        arrayList.add(new r0());
        arrayList.add(new s0());
        arrayList.add(new t0());
        arrayList.add(new u0());
        return arrayList;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.g u0() {
        androidx.work.impl.model.g gVar;
        if (this.f65051z != null) {
            return this.f65051z;
        }
        synchronized (this) {
            try {
                if (this.f65051z == null) {
                    this.f65051z = new androidx.work.impl.model.k(this);
                }
                gVar = this.f65051z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.m v0() {
        androidx.work.impl.model.m mVar;
        if (this.f65047v != null) {
            return this.f65047v;
        }
        synchronized (this) {
            try {
                if (this.f65047v == null) {
                    this.f65047v = new androidx.work.impl.model.n(this);
                }
                mVar = this.f65047v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.r w0() {
        androidx.work.impl.model.r rVar;
        if (this.f65048w != null) {
            return this.f65048w;
        }
        synchronized (this) {
            try {
                if (this.f65048w == null) {
                    this.f65048w = new androidx.work.impl.model.s(this);
                }
                rVar = this.f65048w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.u x0() {
        androidx.work.impl.model.u uVar;
        if (this.f65049x != null) {
            return this.f65049x;
        }
        synchronized (this) {
            try {
                if (this.f65049x == null) {
                    this.f65049x = new androidx.work.impl.model.v(this);
                }
                uVar = this.f65049x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.y y0() {
        androidx.work.impl.model.y yVar;
        if (this.f65044s != null) {
            return this.f65044s;
        }
        synchronized (this) {
            try {
                if (this.f65044s == null) {
                    this.f65044s = new androidx.work.impl.model.c0(this);
                }
                yVar = this.f65044s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.f0 z0() {
        androidx.work.impl.model.f0 f0Var;
        if (this.f65046u != null) {
            return this.f65046u;
        }
        synchronized (this) {
            try {
                if (this.f65046u == null) {
                    this.f65046u = new androidx.work.impl.model.g0(this);
                }
                f0Var = this.f65046u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f0Var;
    }
}