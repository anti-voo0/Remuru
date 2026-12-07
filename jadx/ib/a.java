package ib;

import android.content.Context;
import com.sand.server.http.HttpException;
import com.sand.server.http.query.f;
import com.sand.server.http.query.h;
import com.sand.server.http.query.o;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultHandler.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements c {
    @Override // ib.c
    public void a(f fVar, h hVar, Context context) throws HttpException, IOException {
        o.d(hVar, fVar.g() + " is not exited.", "");
    }
}