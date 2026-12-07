package o;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.v;
import androidx.camera.core.x;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: compiled from: CameraCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f114470a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f114471b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f114472c = 2;

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraCoordinator.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1246a {
    }

    /* JADX INFO: compiled from: CameraCoordinator.java */
    public interface b {
        void a(int i10, int i11);
    }

    @o0
    List<List<x>> a();

    void b(@o0 List<v> list);

    void c(@o0 b bVar);

    @q0
    String d(@o0 String str);

    int e();

    void f(@o0 b bVar);

    @o0
    List<v> g();

    void h(int i10);

    void shutdown();
}