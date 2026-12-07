package androidx.compose.ui.contentcapture;

import androidx.compose.ui.q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContentCaptureManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/contentcapture/n;", "", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@q
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31829a = a.f31830a;

    /* JADX INFO: compiled from: ContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/contentcapture/n$a;", "", "<init>", "()V", "", "b", "Z", "a", "()Z", "c", "(Z)V", "isEnabled", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f31830a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f31831b = true;

        private a() {
        }

        @q
        public static /* synthetic */ void b() {
        }

        public final boolean a() {
            return f31831b;
        }

        public final void c(boolean z10) {
            f31831b = z10;
        }
    }
}