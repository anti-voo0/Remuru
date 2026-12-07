package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.o0;
import androidx.room.j2;
import androidx.room.o2;
import androidx.room.u1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f65608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.a0<t> f65609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f65610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2 f65611d;

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class a extends androidx.room.a0<t> {
        a(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        protected String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.a0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(@o0 final v3.i statement, @o0 final t entity) {
            statement.E1(1, entity.b());
            statement.J(2, androidx.work.g.y(entity.a()));
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class b extends o2 {
        b(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class c extends o2 {
        c(u1 database) {
            super(database);
        }

        @Override // androidx.room.o2
        @o0
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public v(@o0 final u1 __db) {
        this.f65608a = __db;
        this.f65609b = new a(__db);
        this.f65610c = new b(__db);
        this.f65611d = new c(__db);
    }

    @o0
    public static List<Class<?>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.u
    public void b(final String workSpecId) {
        this.f65608a.i();
        v3.i iVarB = this.f65610c.b();
        iVarB.E1(1, workSpecId);
        try {
            this.f65608a.j();
            try {
                iVarB.D0();
                this.f65608a.n0();
            } finally {
                this.f65608a.t();
            }
        } finally {
            this.f65610c.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.u
    public void j() {
        this.f65608a.i();
        v3.i iVarB = this.f65611d.b();
        try {
            this.f65608a.j();
            try {
                iVarB.D0();
                this.f65608a.n0();
            } finally {
                this.f65608a.t();
            }
        } finally {
            this.f65611d.h(iVarB);
        }
    }

    @Override // androidx.work.impl.model.u
    public androidx.work.g k(final String workSpecId) {
        j2 j2VarE = j2.e("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        j2VarE.E1(1, workSpecId);
        this.f65608a.i();
        androidx.work.g gVarB = null;
        Cursor cursorL = androidx.room.util.c.l(this.f65608a, j2VarE, false, null);
        try {
            if (cursorL.moveToFirst()) {
                byte[] blob = cursorL.isNull(0) ? null : cursorL.getBlob(0);
                if (blob != null) {
                    gVarB = androidx.work.g.b(blob);
                }
            }
            return gVarB;
        } finally {
            cursorL.close();
            j2VarE.release();
        }
    }

    @Override // androidx.work.impl.model.u
    public void l(final t progress) {
        this.f65608a.i();
        this.f65608a.j();
        try {
            this.f65609b.l(progress);
            this.f65608a.n0();
        } finally {
            this.f65608a.t();
        }
    }
}