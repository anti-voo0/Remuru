package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.n1;
import com.google.android.datatransport.runtime.firebase.transport.a;
import com.google.android.datatransport.runtime.firebase.transport.b;
import com.google.android.datatransport.runtime.firebase.transport.c;
import com.google.android.datatransport.runtime.firebase.transport.d;
import com.google.android.datatransport.runtime.firebase.transport.e;
import com.google.android.datatransport.runtime.firebase.transport.f;
import com.google.android.datatransport.runtime.k;
import com.google.android.datatransport.runtime.s;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import i5.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes3.dex */
@n1
@wb.f
public class n0 implements com.google.android.datatransport.runtime.scheduling.persistence.d, i5.a, com.google.android.datatransport.runtime.scheduling.persistence.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f77705g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f77706h = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f77708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f77711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.c<String> f77712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f77704f = "SQLiteEventStore";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.datatransport.e f77707i = com.google.android.datatransport.e.b("proto");

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteEventStore.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f77713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f77714b;

        private c(String str, String str2) {
            this.f77713a = str;
            this.f77714b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    @wb.a
    n0(@com.google.android.datatransport.runtime.time.h com.google.android.datatransport.runtime.time.a aVar, @com.google.android.datatransport.runtime.time.b com.google.android.datatransport.runtime.time.a aVar2, e eVar, w0 w0Var, @wb.b("PACKAGE_NAME") wb.c<String> cVar) {
        this.f77708a = w0Var;
        this.f77709b = aVar;
        this.f77710c = aVar2;
        this.f77711d = eVar;
        this.f77712e = cVar;
    }

    public static /* synthetic */ Object A(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long C(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static Object D(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    private static String E0(Iterable<k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().c());
            if (it.hasNext()) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static /* synthetic */ Object H(String str, c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) H0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new o())).booleanValue()) {
            sQLiteDatabase.execSQL(androidx.compose.ui.input.pointer.v.a("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", j10, " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(bVar.getNumber())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    @m1
    static <T> T H0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object K(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer L(final n0 n0Var, long j10, SQLiteDatabase sQLiteDatabase) {
        n0Var.getClass();
        String[] strArr = {String.valueOf(j10)};
        H0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.e0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.k(this.f77687a, (Cursor) obj);
                return null;
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static Object N(n0 n0Var, List list, com.google.android.datatransport.runtime.s sVar, Cursor cursor) {
        n0Var.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            k.a aVarA = com.google.android.datatransport.runtime.k.a();
            aVarA.n(cursor.getString(1));
            aVarA.i(cursor.getLong(2));
            aVarA.o(cursor.getLong(3));
            if (z10) {
                aVarA.h(new com.google.android.datatransport.runtime.j(w0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarA.h(new com.google.android.datatransport.runtime.j(w0(cursor.getString(4)), n0Var.t0(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarA.g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarA.l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarA.m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarA.j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarA.k(cursor.getBlob(11));
            }
            list.add(new com.google.android.datatransport.runtime.scheduling.persistence.b(j10, sVar, aVarA.d()));
        }
        return null;
    }

    public static /* synthetic */ Object P(n0 n0Var, SQLiteDatabase sQLiteDatabase) {
        n0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + n0Var.f77709b.a()).execute();
        return null;
    }

    public static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a Q(final n0 n0Var, String str, final Map map, final a.C0816a c0816a, SQLiteDatabase sQLiteDatabase) {
        n0Var.getClass();
        return (com.google.android.datatransport.runtime.firebase.transport.a) H0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.r
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.v(this.f77725a, map, c0816a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long R(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.f T(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (com.google.android.datatransport.runtime.firebase.transport.f) H0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.e(j10, (Cursor) obj);
            }
        });
    }

    private long U() {
        return c0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private c.b W(int i10) {
        c.b bVar = c.b.REASON_UNKNOWN;
        if (i10 == bVar.getNumber()) {
            return bVar;
        }
        c.b bVar2 = c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.getNumber()) {
            return bVar2;
        }
        c.b bVar3 = c.b.CACHE_FULL;
        if (i10 == bVar3.getNumber()) {
            return bVar3;
        }
        c.b bVar4 = c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.getNumber()) {
            return bVar4;
        }
        c.b bVar5 = c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.getNumber()) {
            return bVar5;
        }
        c.b bVar6 = c.b.INVALID_PAYLOD;
        if (i10 == bVar6.getNumber()) {
            return bVar6;
        }
        c.b bVar7 = c.b.SERVER_ERROR;
        if (i10 == bVar7.getNumber()) {
            return bVar7;
        }
        g5.a.c("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    private void Z(final SQLiteDatabase sQLiteDatabase) {
        v0(new d() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.f0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.d
            public final Object a() {
                n0.A(sQLiteDatabase);
                return null;
            }
        }, new g0());
    }

    private long a0(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.s sVar) {
        Long lG0 = g0(sQLiteDatabase, sVar);
        if (lG0 != null) {
            return lG0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", sVar.b());
        contentValues.put("priority", Integer.valueOf(j5.a.a(sVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (sVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(sVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private com.google.android.datatransport.runtime.firebase.transport.b d0() {
        b.a aVarD = com.google.android.datatransport.runtime.firebase.transport.b.d();
        e.a aVarD2 = com.google.android.datatransport.runtime.firebase.transport.e.d();
        aVarD2.b(b0());
        aVarD2.c(e.f77686f.f());
        aVarD.b(aVarD2.a());
        return aVarD.a();
    }

    public static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.f e(long j10, Cursor cursor) {
        cursor.moveToNext();
        long j11 = cursor.getLong(0);
        f.a aVarD = com.google.android.datatransport.runtime.firebase.transport.f.d();
        aVarD.c(j11);
        aVarD.b(j10);
        return aVarD.a();
    }

    private long e0() {
        return c0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ List f(n0 n0Var, com.google.android.datatransport.runtime.s sVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listN0 = n0Var.n0(sQLiteDatabase, sVar, n0Var.f77711d.d());
        for (com.google.android.datatransport.h hVar : com.google.android.datatransport.h.values()) {
            if (hVar != sVar.d()) {
                ArrayList arrayList = (ArrayList) listN0;
                int iD = n0Var.f77711d.d() - arrayList.size();
                if (iD <= 0) {
                    break;
                }
                arrayList.addAll(n0Var.n0(sQLiteDatabase, sVar.f(hVar), iD));
            }
        }
        n0Var.m0(listN0, n0Var.o0(sQLiteDatabase, listN0));
        return listN0;
    }

    private com.google.android.datatransport.runtime.firebase.transport.f f0() {
        final long jA = this.f77709b.a();
        return (com.google.android.datatransport.runtime.firebase.transport.f) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.b0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.T(jA, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ List g(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            s.a aVarA = com.google.android.datatransport.runtime.s.a();
            aVarA.b(cursor.getString(1));
            aVarA.d(j5.a.b(cursor.getInt(2)));
            aVarA.c(p0(cursor.getString(3)));
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    @androidx.annotation.q0
    private Long g0(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.s sVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(sVar.b(), String.valueOf(j5.a.a(sVar.d()))));
        if (sVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(sVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) H0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new n());
    }

    public static /* synthetic */ Object h(n0 n0Var, Cursor cursor) {
        n0Var.getClass();
        while (cursor.moveToNext()) {
            n0Var.c(cursor.getInt(0), c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static SQLiteDatabase i(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object k(n0 n0Var, Cursor cursor) {
        n0Var.getClass();
        while (cursor.moveToNext()) {
            n0Var.c(cursor.getInt(0), c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    private boolean l0() {
        return e0() * U() >= this.f77711d.f();
    }

    private List<k> m0(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                k.a aVarR = next.b().r();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarR.c(cVar.f77713a, cVar.f77714b);
                }
                listIterator.set(new com.google.android.datatransport.runtime.scheduling.persistence.b(next.c(), next.d(), aVarR.d()));
            }
        }
        return list;
    }

    private List<k> n0(SQLiteDatabase sQLiteDatabase, final com.google.android.datatransport.runtime.s sVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lG0 = g0(sQLiteDatabase, sVar);
        if (lG0 == null) {
            return arrayList;
        }
        H0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lG0.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.m
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.N(this.f77700a, arrayList, sVar, (Cursor) obj);
                return null;
            }
        });
        return arrayList;
    }

    public static /* synthetic */ Object o(final n0 n0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        n0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        H0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.m0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.h(this.f77703a, (Cursor) obj);
                return null;
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private Map<Long, Set<c>> o0(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        H0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.u
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.K(map, (Cursor) obj);
                return null;
            }
        });
        return map;
    }

    public static /* synthetic */ Boolean p(n0 n0Var, com.google.android.datatransport.runtime.s sVar, SQLiteDatabase sQLiteDatabase) {
        Long lG0 = n0Var.g0(sQLiteDatabase, sVar);
        return lG0 == null ? Boolean.FALSE : (Boolean) H0(n0Var.c0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lG0.toString()}), new h0());
    }

    private static byte[] p0(@androidx.annotation.q0 String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void q0(a.C0816a c0816a, Map<String, List<com.google.android.datatransport.runtime.firebase.transport.c>> map) {
        for (Map.Entry<String, List<com.google.android.datatransport.runtime.firebase.transport.c>> entry : map.entrySet()) {
            d.a aVarD = com.google.android.datatransport.runtime.firebase.transport.d.d();
            aVarD.d(entry.getKey());
            aVarD.c(entry.getValue());
            c0816a.a(aVarD.b());
        }
    }

    public static /* synthetic */ Object r(long j10, com.google.android.datatransport.runtime.s sVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{sVar.b(), String.valueOf(j5.a.a(sVar.d()))}) < 1) {
            contentValues.put("backend_name", sVar.b());
            contentValues.put("priority", Integer.valueOf(j5.a.a(sVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] t(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private byte[] t0(long j10) {
        return (byte[]) H0(c0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new z());
    }

    public static /* synthetic */ List u(SQLiteDatabase sQLiteDatabase) {
        return (List) H0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new y());
    }

    public static /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a v(n0 n0Var, Map map, a.C0816a c0816a, Cursor cursor) {
        n0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            c.b bVarW = n0Var.W(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            List list = (List) map.get(string);
            c.a aVarD = com.google.android.datatransport.runtime.firebase.transport.c.d();
            aVarD.c(bVarW);
            aVarD.b(j10);
            list.add(aVarD.a());
        }
        n0Var.q0(c0816a, map);
        c0816a.f(n0Var.f0());
        c0816a.d(n0Var.d0());
        c0816a.c(n0Var.f77712e.get());
        return c0816a.b();
    }

    private <T> T v0(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.f77710c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f77710c.a() >= ((long) this.f77711d.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static com.google.android.datatransport.e w0(@androidx.annotation.q0 String str) {
        return str == null ? f77707i : com.google.android.datatransport.e.b(str);
    }

    public static /* synthetic */ Object y(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("events", null, new String[0]);
        sQLiteDatabase.delete("transport_contexts", null, new String[0]);
        return null;
    }

    public static /* synthetic */ Long z(n0 n0Var, com.google.android.datatransport.runtime.k kVar, com.google.android.datatransport.runtime.s sVar, SQLiteDatabase sQLiteDatabase) {
        if (n0Var.l0()) {
            n0Var.c(1L, c.b.CACHE_FULL, kVar.p());
            return -1L;
        }
        long jA0 = n0Var.a0(sQLiteDatabase, sVar);
        int iE = n0Var.f77711d.e();
        byte[] bArrA = kVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jA0));
        contentValues.put("transport_name", kVar.p());
        contentValues.put("timestamp_ms", Long.valueOf(kVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(kVar.q()));
        contentValues.put("payload_encoding", kVar.e().b().a());
        contentValues.put("code", kVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        contentValues.put("product_id", kVar.n());
        contentValues.put("pseudonymous_id", kVar.o());
        contentValues.put("experiment_ids_clear_blob", kVar.g());
        contentValues.put("experiment_ids_encrypted_blob", kVar.h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : kVar.k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    @androidx.annotation.q0
    public k B4(final com.google.android.datatransport.runtime.s sVar, final com.google.android.datatransport.runtime.k kVar) {
        g5.a.e("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", sVar.d(), kVar.p(), sVar.b());
        long jLongValue = ((Long) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.p
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.z(this.f77720a, kVar, sVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new com.google.android.datatransport.runtime.scheduling.persistence.b(jLongValue, sVar, kVar);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public long C3(com.google.android.datatransport.runtime.s sVar) {
        return ((Long) H0(c0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{sVar.b(), String.valueOf(j5.a.a(sVar.d()))}), new c0())).longValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public boolean E3(final com.google.android.datatransport.runtime.s sVar) {
        return ((Boolean) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.q
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.p(this.f77723a, sVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public void H2(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            c0().compileStatement("DELETE FROM events WHERE _id in " + E0(iterable)).execute();
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public void H3(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + E0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.w
                @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
                public final Object apply(Object obj) {
                    n0.o(this.f77734a, str, "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", (SQLiteDatabase) obj);
                    return null;
                }
            });
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public void I0(final com.google.android.datatransport.runtime.s sVar, final long j10) {
        k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.s
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.r(j10, sVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public Iterable<com.google.android.datatransport.runtime.s> R2() {
        return (Iterable) k0(new a0());
    }

    @c1({c1.a.TESTS})
    public void V() {
        k0(new i0());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public Iterable<k> Y3(final com.google.android.datatransport.runtime.s sVar) {
        return (Iterable) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.j0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.f(this.f77693a, sVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    public void a() {
        k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.t
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.P(this.f77730a, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    public com.google.android.datatransport.runtime.firebase.transport.a b() {
        final a.C0816a c0816aH = com.google.android.datatransport.runtime.firebase.transport.a.h();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (com.google.android.datatransport.runtime.firebase.transport.a) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.l
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.Q(this.f77696a, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped", map, c0816aH, (SQLiteDatabase) obj);
            }
        });
    }

    @m1
    long b0() {
        return e0() * U();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    public void c(final long j10, final c.b bVar, final String str) {
        k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.x
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                n0.H(str, bVar, j10, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @m1
    SQLiteDatabase c0() {
        final w0 w0Var = this.f77708a;
        Objects.requireNonNull(w0Var);
        return (SQLiteDatabase) v0(new d() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.k0
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.d
            public final Object a() {
                return w0Var.getWritableDatabase();
            }
        }, new l0());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f77708a.close();
    }

    @Override // i5.a
    public <T> T d(a.InterfaceC1063a<T> interfaceC1063a) {
        SQLiteDatabase sQLiteDatabaseC0 = c0();
        Z(sQLiteDatabaseC0);
        try {
            T tF = interfaceC1063a.F();
            sQLiteDatabaseC0.setTransactionSuccessful();
            return tF;
        } finally {
            sQLiteDatabaseC0.endTransaction();
        }
    }

    @m1
    <T> T k0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseC0 = c0();
        sQLiteDatabaseC0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseC0);
            sQLiteDatabaseC0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseC0.endTransaction();
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    public int w() {
        final long jA = this.f77709b.a() - this.f77711d.c();
        return ((Integer) k0(new b() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.v
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.n0.b
            public final Object apply(Object obj) {
                return n0.L(this.f77732a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }
}