package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.room.j2;
import androidx.room.o2;
import androidx.room.u1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<e0> f65552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f65553c;

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class a extends androidx.room.a0<e0> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final e0 entity) {
            statement.E1(1, entity.a());
            statement.E1(2, entity.b());
        }
    }

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class b extends o2 {
        b(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public g0(@o0 final u1 __db) {
        this.f65551a = __db;
        this.f65552b = new a(__db);
        this.f65553c = new b(__db);
    }

    @o0
    public static List<Class<?>> g() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.f0
    public void a(final String id2) {
        this.f65551a.i();
        v3.i iVarB = this.f65553c.b();
        iVarB.E1(1, id2);
        try {
            this.f65551a.j();
            try {
                iVarB.D0();
                this.f65551a.n0();
            } finally {
                this.f65551a.t();
            }
        } finally {
            this.f65553c.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.f0
    public List<String> d(final String id2) {
        j2 j2VarE = j2.e("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        j2VarE.E1(1, id2);
        this.f65551a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65551a, j2VarE, false, null);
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

    @Override // androidx.work.impl.model.f0
    public void e(final e0 workTag) {
        this.f65551a.i();
        this.f65551a.j();
        try {
            this.f65552b.l(workTag);
            this.f65551a.n0();
        } finally {
            this.f65551a.t();
        }
    }

    @Override // androidx.work.impl.model.f0
    public List<String> f(final String tag) {
        j2 j2VarE = j2.e("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        j2VarE.E1(1, tag);
        this.f65551a.i();
        Cursor cursorL = androidx.room.util.c.l(this.f65551a, j2VarE, false, null);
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