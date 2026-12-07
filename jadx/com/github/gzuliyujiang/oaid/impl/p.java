package com.github.gzuliyujiang.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.github.gzuliyujiang.oaid.OAIDException;
import java.util.Objects;

/* JADX INFO: compiled from: VivoImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class p implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77198a;

    public p(Context context) {
        this.f77198a = context;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public boolean a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return com.github.gzuliyujiang.oaid.h.t("persist.sys.identifierid.supported", "0").equals("1");
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77198a == null || getter == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f77198a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string == null || string.length() == 0) {
                    throw new OAIDException("OAID query failed");
                }
                com.github.gzuliyujiang.oaid.g.b("OAID query success: ".concat(string));
                getter.a(string);
                cursorQuery.close();
            } finally {
            }
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            getter.b(e10);
        }
    }
}