package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: TrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f53913a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f53914b = 10000;

    /* JADX INFO: compiled from: TrackSelection.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    int d(int i10);

    int getType();

    int h(int i10);

    q4 i();

    int length();

    int p(m0 m0Var);

    m0 q(int i10);
}