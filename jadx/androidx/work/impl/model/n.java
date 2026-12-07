package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.room.j2;
import androidx.room.o2;
import androidx.room.u1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<l> f65593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f65594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2 f65595d;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class a extends androidx.room.a0<l> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final l entity) {
            statement.E1(1, entity.f65589a);
            statement.G(2, entity.f());
            statement.G(3, entity.f65591c);
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class b extends o2 {
        b(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class c extends o2 {
        c(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public n(@o0 final u1 __db) {
        this.f65592a = __db;
        this.f65593b = new a(__db);
        this.f65594c = new b(__db);
        this.f65595d = new c(__db);
    }

    @o0
    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.m
    public l b(final String workSpecId, final int generation) {
        j2 j2VarE = j2.e("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        j2VarE.E1(1, workSpecId);
        j2VarE.G(2, generation);
        this.f65592a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65592a, j2VarE, false, null);
        try {
            return cursorL.moveToFirst() ? new l(cursorL.getString(androidx.room.util.b.e(cursorL, "work_spec_id")), cursorL.getInt(androidx.room.util.b.e(cursorL, "generation")), cursorL.getInt(androidx.room.util.b.e(cursorL, "system_id"))) : null;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.m
    public void d(final l systemIdInfo) {
        this.f65592a.i();
        this.f65592a.j();
        try {
            this.f65593b.l(systemIdInfo);
            this.f65592a.n0();
        } finally {
            this.f65592a.t();
        }
    }

    @Override // androidx.work.impl.model.m
    public List<String> f() {
        j2 j2VarE = j2.e("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f65592a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65592a, j2VarE, false, null);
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

    @Override // androidx.work.impl.model.m
    public void g(final String workSpecId, final int generation) {
        this.f65592a.i();
        v3.i iVarB = this.f65594c.b();
        iVarB.E1(1, workSpecId);
        iVarB.G(2, generation);
        try {
            this.f65592a.j();
            try {
                iVarB.D0();
                this.f65592a.n0();
            } finally {
                this.f65592a.t();
            }
        } finally {
            this.f65594c.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.m
    public void i(final String workSpecId) {
        this.f65592a.i();
        v3.i iVarB = this.f65595d.b();
        iVarB.E1(1, workSpecId);
        try {
            this.f65592a.j();
            try {
                iVarB.D0();
                this.f65592a.n0();
            } finally {
                this.f65592a.t();
            }
        } finally {
            this.f65595d.h(iVarB);
        }
    }
}