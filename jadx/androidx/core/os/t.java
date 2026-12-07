package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Message;
import androidx.annotation.x0;

/* JADX INFO: compiled from: MessageCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f43273a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f43274b = true;

    /* JADX INFO: compiled from: MessageCompat.java */
    @x0(22)
    static class a {
        private a() {
        }

        static boolean a(Message message) {
            return message.isAsynchronous();
        }

        static void b(Message message, boolean z10) {
            message.setAsynchronous(z10);
        }
    }

    private t() {
    }

    @SuppressLint({"NewApi"})
    public static boolean a(Message message) {
        return message.isAsynchronous();
    }

    @SuppressLint({"NewApi"})
    public static void b(Message message, boolean z10) {
        message.setAsynchronous(z10);
    }
}