package l8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.sand.airdroid.d;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: BroadcastReceiverWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ll8/a;", "", "<init>", "()V", "", "tag", "Landroid/content/Context;", "context", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "broadcastFilter", "", "isExport", "", "c", "(Ljava/lang/String;Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V", "e", "(Ljava/lang/String;Landroid/content/Context;Landroid/content/BroadcastReceiver;)V", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "b", "Lorg/apache/log4j/Logger;", "logger", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f111202a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f111203b = Logger.getLogger("BroadcastReceiverWrapper");

    private a() {
    }

    @JvmStatic
    @JvmOverloads
    public static final void a(@l String tag, @l Context context, @l BroadcastReceiver receiver) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(context, "context");
        Intrinsics.p(receiver, "receiver");
        d(tag, context, receiver, null, false, 24, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void b(@l String tag, @l Context context, @l BroadcastReceiver receiver, @m IntentFilter intentFilter) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(context, "context");
        Intrinsics.p(receiver, "receiver");
        d(tag, context, receiver, intentFilter, false, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(@l String tag, @l Context context, @l BroadcastReceiver receiver, @m IntentFilter intentFilter, boolean z10) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(context, "context");
        Intrinsics.p(receiver, "receiver");
        f111203b.info("register: tag: ".concat(tag));
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, intentFilter, z10 ? 2 : 4);
        } else {
            context.registerReceiver(receiver, intentFilter);
        }
    }

    public static /* synthetic */ void d(String str, Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            intentFilter = null;
        }
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        c(str, context, broadcastReceiver, intentFilter, z10);
    }

    @JvmStatic
    public static final void e(@l String tag, @l Context context, @l BroadcastReceiver receiver) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(context, "context");
        Intrinsics.p(receiver, "receiver");
        f111203b.info("unregister: tag: ".concat(tag));
        try {
            context.unregisterReceiver(receiver);
        } catch (Exception e10) {
            d.a("unregister: error: ", e10.getMessage(), f111203b);
        }
    }
}