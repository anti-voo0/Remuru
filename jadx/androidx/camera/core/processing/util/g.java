package androidx.camera.core.processing.util;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.core.processing.util.a;
import r5.c;

/* JADX INFO: compiled from: GraphicDeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
@r5.c
public abstract class g {

    /* JADX INFO: compiled from: GraphicDeviceInfo.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract g a();

        @o0
        public abstract a b(@o0 String str);

        @o0
        public abstract a c(@o0 String str);

        @o0
        public abstract a d(@o0 String str);

        @o0
        public abstract a e(@o0 String str);
    }

    g() {
    }

    @o0
    public static a a() {
        a.b bVar = new a.b();
        bVar.e("0.0");
        bVar.c("0.0");
        bVar.d("");
        bVar.b("");
        return bVar;
    }

    @o0
    public abstract String b();

    @o0
    public abstract String c();

    @o0
    public abstract String d();

    @o0
    public abstract String e();
}