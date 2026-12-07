package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J \u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\u0011R\u0011\u0010#\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011¨\u0006$"}, d2 = {"Lokhttp3/internal/http2/l;", "", "<init>", "()V", "", "a", "", "id", "value", "k", "(II)Lokhttp3/internal/http2/l;", "", "i", "(I)Z", "b", "(I)I", "l", "()I", "defaultValue", "c", "(Z)Z", "f", "g", "h", "other", "j", "(Lokhttp3/internal/http2/l;)V", "I", "set", "", "[I", "values", "d", "headerTableSize", "e", "initialWindowSize", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f115358c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f115359d = 65535;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f115360e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f115361f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f115362g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f115363h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f115364i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f115365j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f115366k = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f115367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f115368b = new int[10];

    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http2/l$a;", "", "<init>", "()V", "", "COUNT", "I", "DEFAULT_INITIAL_WINDOW_SIZE", "ENABLE_PUSH", "HEADER_TABLE_SIZE", "INITIAL_WINDOW_SIZE", "MAX_CONCURRENT_STREAMS", "MAX_FRAME_SIZE", "MAX_HEADER_LIST_SIZE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public final void a() {
        this.f115367a = 0;
        ArraysKt.T1(this.f115368b, 0, 0, 0, 6, null);
    }

    public final int b(int i10) {
        return this.f115368b[i10];
    }

    public final boolean c(boolean z10) {
        return (this.f115367a & 4) != 0 ? this.f115368b[2] == 1 : z10;
    }

    public final int d() {
        if ((this.f115367a & 2) != 0) {
            return this.f115368b[1];
        }
        return -1;
    }

    public final int e() {
        if ((this.f115367a & 128) != 0) {
            return this.f115368b[7];
        }
        return 65535;
    }

    public final int f() {
        if ((this.f115367a & 16) != 0) {
            return this.f115368b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int g(int i10) {
        return (this.f115367a & 32) != 0 ? this.f115368b[5] : i10;
    }

    public final int h(int i10) {
        return (this.f115367a & 64) != 0 ? this.f115368b[6] : i10;
    }

    public final boolean i(int i10) {
        return ((1 << i10) & this.f115367a) != 0;
    }

    public final void j(@qd.l l other) {
        Intrinsics.p(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (other.i(i10)) {
                k(i10, other.f115368b[i10]);
            }
        }
    }

    @qd.l
    public final l k(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f115368b;
            if (i10 < iArr.length) {
                this.f115367a = (1 << i10) | this.f115367a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int l() {
        return Integer.bitCount(this.f115367a);
    }
}