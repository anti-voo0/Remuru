package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.util.Objects;

/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3304a;

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    @x0(31)
    private static final class b extends a {
        b(@o0 Object obj) {
            super(obj);
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.a, androidx.camera.camera2.internal.compat.params.j.d
        public boolean b() {
            return ((InputConfiguration) a()).isMultiResolution();
        }

        b(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    @m1
    static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3308c;

        c(int i10, int i11, int i12) {
            this.f3306a = i10;
            this.f3307b = i11;
            this.f3308c = i12;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public Object a() {
            return null;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public boolean b() {
            return false;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f3306a == this.f3306a && cVar.f3307b == this.f3307b && cVar.f3308c == this.f3308c;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getFormat() {
            return this.f3308c;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getHeight() {
            return this.f3307b;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getWidth() {
            return this.f3306a;
        }

        public int hashCode() {
            int i10 = 31 ^ this.f3306a;
            int i11 = this.f3307b ^ ((i10 << 5) - i10);
            return this.f3308c ^ ((i11 << 5) - i11);
        }

        @o0
        @SuppressLint({"DefaultLocale"})
        public String toString() {
            return String.format("InputConfiguration(w:%d, h:%d, format:%d)", Integer.valueOf(this.f3306a), Integer.valueOf(this.f3307b), Integer.valueOf(this.f3308c));
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private interface d {
        @q0
        Object a();

        boolean b();

        int getFormat();

        int getHeight();

        int getWidth();
    }

    public j(int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f3304a = new b(i10, i11, i12);
        } else {
            this.f3304a = new a(i10, i11, i12);
        }
    }

    @q0
    public static j f(@q0 Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new j(new b(obj)) : new j(new a(obj));
    }

    public int a() {
        return this.f3304a.getFormat();
    }

    public int b() {
        return this.f3304a.getHeight();
    }

    public int c() {
        return this.f3304a.getWidth();
    }

    public boolean d() {
        return this.f3304a.b();
    }

    @q0
    public Object e() {
        return this.f3304a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f3304a.equals(((j) obj).f3304a);
        }
        return false;
    }

    public int hashCode() {
        return this.f3304a.hashCode();
    }

    @o0
    public String toString() {
        return this.f3304a.toString();
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    @x0(23)
    private static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f3305a;

        a(@o0 Object obj) {
            this.f3305a = (InputConfiguration) obj;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        @q0
        public Object a() {
            return this.f3305a;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public boolean b() {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Objects.equals(this.f3305a, ((d) obj).a());
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getFormat() {
            return this.f3305a.getFormat();
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getHeight() {
            return this.f3305a.getHeight();
        }

        @Override // androidx.camera.camera2.internal.compat.params.j.d
        public int getWidth() {
            return this.f3305a.getWidth();
        }

        public int hashCode() {
            return this.f3305a.hashCode();
        }

        @o0
        public String toString() {
            return this.f3305a.toString();
        }

        a(int i10, int i11, int i12) {
            this(new InputConfiguration(i10, i11, i12));
        }
    }

    private j(@o0 d dVar) {
        this.f3304a = dVar;
    }
}