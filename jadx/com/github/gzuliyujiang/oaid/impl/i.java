package com.github.gzuliyujiang.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.github.gzuliyujiang.oaid.OAIDException;
import java.util.Objects;

/* JADX INFO: compiled from: MeizuImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class i implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77185a;

    public i(Context context) {
        this.f77185a = context;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public boolean a() {
        Context context = this.f77185a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            return false;
        }
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77185a == null || getter == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f77185a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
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