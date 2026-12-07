package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.camera.camera2.internal.i1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: SchemaManager.java */
/* JADX INFO: loaded from: classes3.dex */
final class w0 extends SQLiteOpenHelper {
    private static final List<a> A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f77754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f77755u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final a f77756v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final a f77757w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final a f77758x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final a f77759y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final a f77760z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f77762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f77737c = "com.google.android.datatransport.events";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f77738d = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f77739e = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f77740f = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f77741g = "CREATE INDEX events_backend_id on events(context_id)";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f77742h = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f77743i = "DROP TABLE events";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f77744j = "DROP TABLE event_metadata";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f77745k = "DROP TABLE transport_contexts";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f77746l = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f77747m = "DROP TABLE IF EXISTS event_payloads";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f77748n = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f77749o = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f77751q = "DROP TABLE IF EXISTS log_event_dropped";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f77752r = "DROP TABLE IF EXISTS global_log_event_state";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f77750p = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static int f77753s = 7;

    /* JADX INFO: compiled from: SchemaManager.java */
    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        p0 p0Var = new p0();
        f77754t = p0Var;
        q0 q0Var = new q0();
        f77755u = q0Var;
        r0 r0Var = new r0();
        f77756v = r0Var;
        s0 s0Var = new s0();
        f77757w = s0Var;
        t0 t0Var = new t0();
        f77758x = t0Var;
        u0 u0Var = new u0();
        f77759y = u0Var;
        v0 v0Var = new v0();
        f77760z = v0Var;
        A = Arrays.asList(p0Var, q0Var, r0Var, s0Var, t0Var, u0Var, v0Var);
    }

    @wb.a
    w0(Context context, @wb.b("SQLITE_DB_NAME") String str, @wb.b("SCHEMA_VERSION") int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f77762b = false;
        this.f77761a = i10;
    }

    public static /* synthetic */ void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f77750p);
    }

    public static /* synthetic */ void f(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void g(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    private void h(SQLiteDatabase sQLiteDatabase) {
        if (this.f77762b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    private void i(SQLiteDatabase sQLiteDatabase, int i10) {
        h(sQLiteDatabase);
        k(sQLiteDatabase, 0, i10);
    }

    private void k(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        List<a> list = A;
        if (i11 <= list.size()) {
            while (i10 < i11) {
                A.get(i10).a(sQLiteDatabase);
                i10++;
            }
        } else {
            StringBuilder sbA = i1.a("Migration from ", i10, " to ", i11, " was requested, but cannot be performed. Only ");
            sbA.append(list.size());
            sbA.append(" migrations are provided");
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f77762b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        i(sQLiteDatabase, this.f77761a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        i(sQLiteDatabase, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        h(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        h(sQLiteDatabase);
        k(sQLiteDatabase, i10, i11);
    }
}