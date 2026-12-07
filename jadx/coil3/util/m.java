package coil3.util;

import android.os.SystemClock;
import androidx.annotation.n1;
import coil3.util.w;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: hardwareBitmaps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcoil3/util/m;", "", "<init>", "()V", "", "a", "()Z", "Lcoil3/util/w;", "logger", "b", "(Lcoil3/util/w;)Z", "", "Ljava/lang/String;", "TAG", "", "c", "I", "FILE_DESCRIPTOR_LIMIT", "d", "FILE_DESCRIPTOR_CHECK_INTERVAL_DECODES", "e", "FILE_DESCRIPTOR_CHECK_INTERVAL_MILLIS", "Ljava/io/File;", "f", "Ljava/io/File;", "fileDescriptorList", "g", "decodesSinceLastFileDescriptorCheck", "", "h", "J", "lastFileDescriptorCheckTimestamp", "i", "Z", "hasAvailableFileDescriptors", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nhardwareBitmaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 hardwareBitmaps.kt\ncoil3/util/FileDescriptorCounter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n*L\n1#1,218:1\n18#2:219\n63#3,4:220\n*S KotlinDebug\n*F\n+ 1 hardwareBitmaps.kt\ncoil3/util/FileDescriptorCounter\n*L\n88#1:219\n91#1:220,4\n*E\n"})
final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f69650c = 800;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f69651d = 30;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f69652e = 30000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f69649b = "FileDescriptorCounter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m f69648a = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final File f69653f = new File("/proc/self/fd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f69654g = 30;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f69655h = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f69656i = true;

    private m() {
    }

    private final boolean a() {
        int i10 = f69654g;
        f69654g = i10 + 1;
        return i10 >= 30 || SystemClock.uptimeMillis() > f69655h + ((long) 30000);
    }

    @n1
    public final synchronized boolean b(@qd.m w wVar) {
        try {
            if (a()) {
                f69654g = 0;
                f69655h = SystemClock.uptimeMillis();
                String[] list = f69653f.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                boolean z10 = length < f69650c;
                f69656i = z10;
                if (!z10 && wVar != null) {
                    w.a aVar = w.a.Warn;
                    if (wVar.b().compareTo(aVar) <= 0) {
                        wVar.c("FileDescriptorCounter", aVar, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f69656i;
    }
}