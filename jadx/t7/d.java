package t7;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import s7.j;

/* JADX INFO: compiled from: SharedPreferenceSyncResponseCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\t\u0010\u0010R$\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Lt7/d;", "Ls7/j;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "clear", "()V", "a", "Landroid/content/SharedPreferences;", "", "value", "b", "()J", "f", "(J)V", "currentTime", "c", "elapsedTime", "e", "d", "currentOffset", "kronos-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final SharedPreferences f118780a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final String f118776c = "com.lyft.kronos.shared_preferences";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final String f118777d = "com.lyft.kronos.cached_current_time";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final String f118778e = "com.lyft.kronos.cached_elapsed_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final String f118779f = "com.lyft.kronos.cached_offset";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f118775b = new a();

    /* JADX INFO: compiled from: SharedPreferenceSyncResponseCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lt7/d$a;", "", "<init>", "()V", "", "SHARED_PREFERENCES_NAME", "Ljava/lang/String;", "KEY_CURRENT_TIME", "KEY_ELAPSED_TIME", "KEY_OFFSET", "kronos-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public d(@l SharedPreferences sharedPreferences) {
        Intrinsics.p(sharedPreferences, "sharedPreferences");
        this.f118780a = sharedPreferences;
    }

    @Override // s7.j
    public void a(long j10) {
        this.f118780a.edit().putLong("com.lyft.kronos.cached_elapsed_time", j10).apply();
    }

    @Override // s7.j
    public long b() {
        return this.f118780a.getLong("com.lyft.kronos.cached_current_time", 0L);
    }

    @Override // s7.j
    public long c() {
        return this.f118780a.getLong("com.lyft.kronos.cached_elapsed_time", 0L);
    }

    @Override // s7.j
    public void clear() {
        this.f118780a.edit().clear().apply();
    }

    @Override // s7.j
    public void d(long j10) {
        this.f118780a.edit().putLong("com.lyft.kronos.cached_offset", j10).apply();
    }

    @Override // s7.j
    public long e() {
        return this.f118780a.getLong("com.lyft.kronos.cached_offset", 0L);
    }

    @Override // s7.j
    public void f(long j10) {
        this.f118780a.edit().putLong("com.lyft.kronos.cached_current_time", j10).apply();
    }
}