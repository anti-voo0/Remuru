package coil3.decode;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ExifOrientationStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcoil3/decode/q;", "", "", "mimeType", "Lokio/n;", "source", "", "e", "(Ljava/lang/String;Lokio/n;)Z", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f68927a = a.f68931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final q f68928b = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final q f68929c = new o();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final q f68930d = new p();

    /* JADX INFO: compiled from: ExifOrientationStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001R\u0017\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Lcoil3/decode/q$a;", "", "<init>", "()V", "Lcoil3/decode/q;", "IGNORE", "Lcoil3/decode/q;", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f68931a = new a();

        private a() {
        }
    }

    static /* synthetic */ boolean a(String str, okio.n nVar) {
        return true;
    }

    static /* synthetic */ boolean b(String str, okio.n nVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean c(String str, okio.n nVar) {
        if (str != null) {
            return str.equals("image/jpeg") || str.equals("image/webp") || str.equals("image/heic") || str.equals("image/heif");
        }
        return false;
    }

    private static boolean f(String str, okio.n nVar) {
        return true;
    }

    private static boolean g(String str, okio.n nVar) {
        return false;
    }

    boolean e(@qd.m String str, @qd.l okio.n nVar);
}