package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.lifecycle.v0;
import androidx.room.j2;
import androidx.room.u1;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: PreferenceDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<d> f65547b;

    /* JADX INFO: compiled from: PreferenceDao_Impl.java */
    class a extends androidx.room.a0<d> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final d entity) {
            statement.E1(1, entity.e());
            if (entity.f() == null) {
                statement.M(2);
            } else {
                statement.G(2, entity.f().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: PreferenceDao_Impl.java */
    class b implements Callable<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2 f65549a;

        b(final j2 val$_statement) {
            this.f65549a = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorL = androidx.room.util.c.l(f.this.f65546a, this.f65549a, false, null);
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
            this.f65549a.release();
        }
    }

    public f(@o0 final u1 __db) {
        this.f65546a = __db;
        this.f65547b = new a(__db);
    }

    @o0
    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.e
    public v0<Long> a(final String key) {
        j2 j2VarE = j2.e("SELECT long_value FROM Preference where `key`=?", 1);
        j2VarE.E1(1, key);
        return this.f65546a.y().r(new String[]{"Preference"}, false, new b(j2VarE));
    }

    @Override // androidx.work.impl.model.e
    public void b(final d preference) {
        this.f65546a.i();
        this.f65546a.j();
        try {
            this.f65547b.l(preference);
            this.f65546a.n0();
        } finally {
            this.f65546a.t();
        }
    }

    @Override // androidx.work.impl.model.e
    public Long c(final String key) {
        j2 j2VarE = j2.e("SELECT long_value FROM Preference where `key`=?", 1);
        j2VarE.E1(1, key);
        this.f65546a.i();
        Long lValueOf = null;
        Cursor cursorL = androidx.room.util.c.l(this.f65546a, j2VarE, false, null);
        try {
            if (cursorL.moveToFirst() && !cursorL.isNull(0)) {
                lValueOf = Long.valueOf(cursorL.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }
}