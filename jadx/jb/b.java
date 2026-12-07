package jb;

import com.sand.server.http.HttpException;
import com.sand.server.http.query.f;
import com.sand.server.http.query.h;
import com.sand.server.http.query.o;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultAuthorizer.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements a {
    @Override // jb.a
    public boolean a(f fVar, h hVar) throws HttpException, IOException {
        return true;
    }

    public boolean b(f fVar) {
        return true;
    }

    public void c(h hVar) throws HttpException, IOException {
        o.d(hVar, "{\"err\": \"Request Denied.\"}", "text/javascript; charset=UTF-8");
    }
}