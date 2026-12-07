package androidx.emoji2.viewsintegration;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.b0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.emoji2.text.r;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f45716a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("INSTANCE_LOCK")
    private static volatile Editable.Factory f45717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private static Class<?> f45718c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f45718c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f45717b == null) {
            synchronized (f45716a) {
                try {
                    if (f45717b == null) {
                        f45717b = new b();
                    }
                } finally {
                }
            }
        }
        return f45717b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@o0 CharSequence charSequence) {
        Class<?> cls = f45718c;
        return cls != null ? r.c(cls, charSequence) : super.newEditable(charSequence);
    }
}