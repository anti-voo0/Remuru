package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.room.j2;
import androidx.room.u1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<androidx.work.impl.model.a> f65486b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    class a extends androidx.room.a0<androidx.work.impl.model.a> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final androidx.work.impl.model.a entity) {
            statement.E1(1, entity.b());
            statement.E1(2, entity.a());
        }
    }

    public c(@o0 final u1 __db) {
        this.f65485a = __db;
        this.f65486b = new a(__db);
    }

    @o0
    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.b
    public void a(final androidx.work.impl.model.a dependency) {
        this.f65485a.i();
        this.f65485a.j();
        try {
            this.f65486b.l(dependency);
            this.f65485a.n0();
        } finally {
            this.f65485a.t();
        }
    }

    @Override // androidx.work.impl.model.b
    public List<String> b(final String id2) {
        j2 j2VarE = j2.e("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        j2VarE.E1(1, id2);
        this.f65485a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65485a, j2VarE, false, null);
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

    @Override // androidx.work.impl.model.b
    public boolean c(final String id2) {
        j2 j2VarE = j2.e("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        j2VarE.E1(1, id2);
        this.f65485a.i();
        boolean z10 = false;
        Cursor cursorL = androidx.room.util.c.l(this.f65485a, j2VarE, false, null);
        try {
            if (cursorL.moveToFirst()) {
                z10 = cursorL.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.b
    public List<String> d(final String id2) {
        j2 j2VarE = j2.e("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        j2VarE.E1(1, id2);
        this.f65485a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65485a, j2VarE, false, null);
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

    @Override // androidx.work.impl.model.b
    public boolean e(final String id2) {
        j2 j2VarE = j2.e("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        j2VarE.E1(1, id2);
        this.f65485a.i();
        boolean z10 = false;
        Cursor cursorL = androidx.room.util.c.l(this.f65485a, j2VarE, false, null);
        try {
            if (cursorL.moveToFirst()) {
                z10 = cursorL.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }
}