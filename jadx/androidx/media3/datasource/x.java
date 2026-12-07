package androidx.media3.datasource;

import android.content.Context;
import androidx.media3.datasource.o;
import androidx.media3.datasource.z;

/* JADX INFO: compiled from: DefaultDataSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class x implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f50172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final m1 f50173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.a f50174c;

    public x(Context context) {
        this(context, (String) null, (m1) null);
    }

    @Override // androidx.media3.datasource.o.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w a() {
        w wVar = new w(this.f50172a, this.f50174c.a());
        m1 m1Var = this.f50173b;
        if (m1Var != null) {
            wVar.k(m1Var);
        }
        return wVar;
    }

    public x(Context context, @androidx.annotation.q0 String str) {
        this(context, str, (m1) null);
    }

    public x(Context context, @androidx.annotation.q0 String str, @androidx.annotation.q0 m1 m1Var) {
        z.b bVar = new z.b();
        bVar.l(str);
        this(context, m1Var, bVar);
    }

    public x(Context context, o.a aVar) {
        this(context, (m1) null, aVar);
    }

    public x(Context context, @androidx.annotation.q0 m1 m1Var, o.a aVar) {
        this.f50172a = context.getApplicationContext();
        this.f50173b = m1Var;
        this.f50174c = aVar;
    }
}