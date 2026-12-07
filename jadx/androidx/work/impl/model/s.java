package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.room.j2;
import androidx.room.u1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<q> f65604b;

    /* JADX INFO: compiled from: WorkNameDao_Impl.java */
    class a extends androidx.room.a0<q> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final q entity) {
            statement.E1(1, entity.a());
            statement.E1(2, entity.b());
        }
    }

    public s(@o0 final u1 __db) {
        this.f65603a = __db;
        this.f65604b = new a(__db);
    }

    @o0
    public static List<Class<?>> d() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.r
    public void a(final q workName) {
        this.f65603a.i();
        this.f65603a.j();
        try {
            this.f65604b.l(workName);
            this.f65603a.n0();
        } finally {
            this.f65603a.t();
        }
    }

    @Override // androidx.work.impl.model.r
    public List<String> b(final String workSpecId) {
        j2 j2VarE = j2.e("SELECT name FROM workname WHERE work_spec_id=?", 1);
        j2VarE.E1(1, workSpecId);
        this.f65603a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65603a, j2VarE, false, null);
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

    @Override // androidx.work.impl.model.r
    public List<String> c(final String name) {
        j2 j2VarE = j2.e("SELECT work_spec_id FROM workname WHERE name=?", 1);
        j2VarE.E1(1, name);
        this.f65603a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65603a, j2VarE, false, null);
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
}